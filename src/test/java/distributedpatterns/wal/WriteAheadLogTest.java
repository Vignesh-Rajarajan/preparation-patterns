package distributedpatterns.wal;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;

import static org.junit.Assert.*;

public class WriteAheadLogTest {

    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    private static byte[] b(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    private static String s(WalEntry e) {
        return new String(e.payload(), StandardCharsets.UTF_8);
    }

    @Test
    public void append_assignsMonotonicIndexesStartingAtOne() {
        try (WriteAheadLog wal = WriteAheadLog.open(WalConfig.of(tmp.getRoot().toPath()))) {
            assertEquals(1, wal.append(b("a")));
            assertEquals(2, wal.append(b("b")));
            assertEquals(List.of("a", "b"), wal.readFrom(1).stream().map(WriteAheadLogTest::s).toList());
            assertEquals(List.of("b"), wal.readFrom(2).stream().map(WriteAheadLogTest::s).toList());
        }
    }

    @Test
    public void reopen_continuesIndexesAcrossSegments() {
        WalConfig cfg = WalConfig.of(tmp.getRoot().toPath()).withMaxSegmentBytes(64);
        try (WriteAheadLog wal = WriteAheadLog.open(cfg)) {
            for (int i = 0; i < 20; i++) wal.append(b("entry-" + i));
            assertTrue(wal.segmentCount() > 1);
        }
        try (WriteAheadLog wal = WriteAheadLog.open(cfg)) {
            assertEquals(20, wal.lastIndex());
            assertEquals(21, wal.append(b("after-restart")));
            List<WalEntry> all = wal.readFrom(1);
            assertEquals(21, all.size());
            for (int i = 0; i < all.size(); i++) assertEquals(i + 1, all.get(i).index());
        }
    }

    @Test
    public void tornTail_isTruncatedOnRecovery() throws Exception {
        Path dir = tmp.getRoot().toPath();
        try (WriteAheadLog wal = WriteAheadLog.open(WalConfig.of(dir))) {
            wal.append(b("good-1"));
            wal.append(b("good-2"));
        }
        Path seg;
        try (Stream<Path> files = Files.list(dir)) {
            seg = files.filter(p -> p.toString().endsWith(".log")).findFirst().orElseThrow();
        }
        try (RandomAccessFile f = new RandomAccessFile(seg.toFile(), "rw")) {
            f.setLength(f.length() - 3); // simulate a crash in the middle of the last write
        }
        try (WriteAheadLog wal = WriteAheadLog.open(WalConfig.of(dir))) {
            assertEquals(List.of("good-1"), wal.readFrom(1).stream().map(WriteAheadLogTest::s).toList());
            assertEquals(2, wal.append(b("good-2-again")));
        }
    }

    @Test
    public void corruptedRecord_stopsReplayThere() throws Exception {
        Path dir = tmp.getRoot().toPath();
        try (WriteAheadLog wal = WriteAheadLog.open(WalConfig.of(dir))) {
            wal.append(b("aaaa"));
            wal.append(b("bbbb"));
        }
        Path seg;
        try (Stream<Path> files = Files.list(dir)) {
            seg = files.filter(p -> p.toString().endsWith(".log")).findFirst().orElseThrow();
        }
        try (RandomAccessFile f = new RandomAccessFile(seg.toFile(), "rw")) {
            f.seek(f.length() - 1);
            f.write('X'); // flip a payload byte, so the CRC no longer matches
        }
        try (WriteAheadLog wal = WriteAheadLog.open(WalConfig.of(dir))) {
            assertEquals(1, wal.readFrom(1).size());
        }
    }

    @Test
    public void cleaners_deleteOnlyClosedSegmentsMatchingPolicy() {
        AtomicLong now = new AtomicLong(1_000);
        WalConfig cfg = WalConfig.of(tmp.getRoot().toPath()).withMaxSegmentBytes(40);
        try (WriteAheadLog wal = WriteAheadLog.open(cfg, now::get)) {
            for (int i = 0; i < 10; i++) {
                wal.append(b("x" + i));
                now.addAndGet(100);
            }
            int before = wal.segmentCount();

            LogCleaner bySnapshot = new LogCleaner(wal, LogCleaner.snapshotBased(() -> 4));
            int removed = bySnapshot.runOnce();
            assertTrue(removed > 0);
            assertTrue(wal.readFrom(1).getFirst().index() <= 5); // nothing after the snapshot is lost

            now.addAndGet(10_000);
            new LogCleaner(wal, LogCleaner.timeBased(Duration.ofSeconds(5), now::get)).runOnce();
            assertEquals("the open segment is never deleted", 1, wal.segmentCount());
            assertTrue(before > 1);
            assertEquals(11, wal.append(b("still-going")));
        }
    }
}
