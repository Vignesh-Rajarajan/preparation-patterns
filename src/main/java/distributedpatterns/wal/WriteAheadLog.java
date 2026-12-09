package distributedpatterns.wal;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.LongSupplier;
import java.util.function.Predicate;
import java.util.stream.Stream;

/**
 * PATTERN   : Write-Ahead Log. Append every change to a durable, sequential log BEFORE applying
 *             it to in-memory state. After a crash, replay the log to rebuild the state.
 *             (Postgres WAL, MySQL redo log, Kafka, etcd/Raft, RocksDB.)
 * WHY FAST  : appends are sequential I/O, and one fsync can cover many writes (group commit).
 * STRUCTURE : SEGMENTED LOG. The log is a list of files, each named by its first index. Only the
 *             last one is open. A full segment is rolled over and becomes immutable, so old data
 *             can be dropped one file at a time (see LogCleaner).
 * INDEX     : monotonically increasing, starting at 1. Indexes are never reused, even after old
 *             segments are deleted, because the next index is recovered from the newest entry.
 * RECOVERY  : list the segments in name order, scan each one, and check the CRC of every
 *             record. A torn tail (crash in the middle of a write) is truncated.
 * PITFALL   : the old version always reopened segment 0 and recovered nextIndex from file NAMES
 *             rather than contents, so after a restart new entries reused old indexes.
 */
public final class WriteAheadLog implements AutoCloseable {

    /** What a retention policy is allowed to see about a closed segment. */
    public record SegmentInfo(long baseIndex, long lastIndex, long lastTimestamp) { }

    private final WalConfig config;
    private final LongSupplier clock;
    private final List<WalSegment> closed = new ArrayList<>();
    private WalSegment open;
    private long nextIndex = 1;

    private WriteAheadLog(WalConfig config, LongSupplier clock) {
        this.config = config;
        this.clock = clock;
    }

    public static WriteAheadLog open(WalConfig config) {
        return open(config, System::currentTimeMillis);
    }

    public static WriteAheadLog open(WalConfig config, LongSupplier clock) {
        WriteAheadLog wal = new WriteAheadLog(config, clock);
        wal.recover();
        return wal;
    }

    private void recover() {
        try {
            Files.createDirectories(config.dir());
            List<Path> files;
            try (Stream<Path> s = Files.list(config.dir())) {
                files = s.filter(WalSegment::isSegmentFile).sorted().toList();
            }
            for (Path f : files) {
                WalSegment seg = WalSegment.recover(f, new ArrayList<>());
                closed.add(seg);
                if (seg.lastIndex() >= seg.baseIndex()) nextIndex = seg.lastIndex() + 1;
                else nextIndex = Math.max(nextIndex, seg.baseIndex());
            }
            // reopen the newest segment for appends, or start a fresh one
            open = closed.isEmpty() ? WalSegment.create(config.dir(), nextIndex) : closed.removeLast();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /** Appends a record durably (subject to config.fsyncEveryWrite) and returns its index. */
    public synchronized long append(byte[] payload) {
        if (open.size() >= config.maxSegmentBytes()) roll();
        long index = nextIndex++;
        open.append(new WalEntry(index, clock.getAsLong(), payload), config.fsyncEveryWrite());
        return index;
    }

    /** All entries with index >= fromIndex, in order. */
    public synchronized List<WalEntry> readFrom(long fromIndex) {
        List<WalEntry> out = new ArrayList<>();
        for (WalSegment s : allSegments()) {
            if (s.lastIndex() < fromIndex) continue; // skip whole segments: a cheap seek
            for (WalEntry e : s.readAll()) if (e.index() >= fromIndex) out.add(e);
        }
        return out;
    }

    /** The index of the newest entry, or 0 if nothing was ever written. */
    public synchronized long lastIndex() {
        return nextIndex - 1;
    }

    /** Deletes CLOSED segments that match. The open segment is never deleted. Returns how many were removed. */
    public synchronized int deleteSegmentsWhere(Predicate<SegmentInfo> shouldDelete) {
        int removed = 0;
        var it = closed.iterator();
        while (it.hasNext()) {
            WalSegment s = it.next();
            if (shouldDelete.test(new SegmentInfo(s.baseIndex(), s.lastIndex(), s.lastTimestamp()))) {
                s.delete();
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public synchronized int segmentCount() {
        return closed.size() + 1;
    }

    public synchronized void flush() {
        open.flush();
    }

    private void roll() {
        open.flush();
        closed.add(open);
        open = WalSegment.create(config.dir(), nextIndex);
    }

    private List<WalSegment> allSegments() {
        List<WalSegment> all = new ArrayList<>(closed);
        all.add(open);
        return all;
    }

    @Override
    public synchronized void close() {
        closed.forEach(WalSegment::close);
        open.flush();
        open.close();
    }
}
