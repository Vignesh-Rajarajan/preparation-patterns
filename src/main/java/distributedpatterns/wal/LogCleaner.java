package distributedpatterns.wal;

import java.time.Duration;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;
import java.util.function.Predicate;

/**
 * PATTERN   : Low-Water Mark / log retention. A log cannot grow forever, so a background task
 *             deletes whole closed segments that are no longer needed.
 * POLICIES  : - snapshotBased: a segment is safe to delete once EVERY entry in it is covered by a
 *               durable snapshot (lastIndex <= snapshotIndex). Used by Raft/etcd, ZooKeeper.
 *             - timeBased: delete a segment whose newest entry is older than the retention
 *               period, whether or not anyone has consumed it (Kafka's retention.ms).
 * WHY WHOLE SEGMENTS : deleting a file is O(1) and needs no rewriting. Trimming inside a file
 *             would mean copying it.
 * FOLLOW-UP : Kafka's log COMPACTION keeps the latest value per key instead of deleting by age.
 */
public final class LogCleaner implements AutoCloseable {

    private final WriteAheadLog wal;
    private final Predicate<WriteAheadLog.SegmentInfo> policy;
    private ScheduledExecutorService scheduler;

    public LogCleaner(WriteAheadLog wal, Predicate<WriteAheadLog.SegmentInfo> policy) {
        this.wal = wal;
        this.policy = policy;
    }

    public static Predicate<WriteAheadLog.SegmentInfo> snapshotBased(LongSupplier snapshotIndex) {
        return seg -> seg.lastIndex() <= snapshotIndex.getAsLong();
    }

    public static Predicate<WriteAheadLog.SegmentInfo> timeBased(Duration retention, LongSupplier clock) {
        return seg -> clock.getAsLong() - seg.lastTimestamp() > retention.toMillis();
    }

    /** One cleaning pass. Returns the number of segments deleted. */
    public int runOnce() {
        return wal.deleteSegmentsWhere(policy);
    }

    public synchronized void start(Duration interval) {
        if (scheduler != null) return;
        scheduler = Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, "wal-log-cleaner");
            t.setDaemon(true);
            return t;
        });
        scheduler.scheduleWithFixedDelay(this::runOnce, interval.toMillis(), interval.toMillis(),
                TimeUnit.MILLISECONDS);
    }

    @Override
    public synchronized void close() {
        if (scheduler != null) scheduler.shutdownNow();
    }
}
