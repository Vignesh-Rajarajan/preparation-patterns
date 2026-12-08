package multithreading.design;

import java.util.function.LongSupplier;

/**
 * PROBLEM   : LeetCode 362 (thread-safe). Count the hits in the last {@code windowSeconds} seconds.
 *             (Replaces the old RealTimeCounter, whose Timer moved the bucket only once.)
 * PATTERN   : RING BUFFER OF TIME BUCKETS. Each bucket stores (second, count). A bucket whose
 *             stored second is old is stale, so reset it when that slot is reused.
 * STATE     : long[] bucketSecond, long[] bucketCount
 * GUARD     : none (no waiting). Only atomicity of "check stale -> reset -> increment".
 * PITFALL   : Using an AtomicLongArray for the counts alone does not make the reset + increment
 *             atomic: two threads can both reset, or an increment can land in a stale bucket.
 * FOLLOW-UP : For high contention, use lock STRIPING (one lock per bucket) or a LongAdder per bucket
 *             with an epoch tag. Memory is O(window), not O(hits).
 *             For distributed counting, use Redis INCR on per-second keys with a TTL.
 */
public class HitCounter {

    private final int windowSeconds;
    private final LongSupplier secondsClock;
    private final long[] bucketSecond;
    private final long[] bucketCount;

    public HitCounter(int windowSeconds) {
        this(windowSeconds, () -> System.nanoTime() / 1_000_000_000L);
    }

    public HitCounter(int windowSeconds, LongSupplier secondsClock) {
        this.windowSeconds = windowSeconds;
        this.secondsClock = secondsClock;
        this.bucketSecond = new long[windowSeconds];
        this.bucketCount = new long[windowSeconds];
        java.util.Arrays.fill(bucketSecond, Long.MIN_VALUE);
    }

    public synchronized void hit() {
        long now = secondsClock.getAsLong();
        int i = (int) Math.floorMod(now, (long) windowSeconds);
        if (bucketSecond[i] != now) {       // stale slot from an older window: reuse it
            bucketSecond[i] = now;
            bucketCount[i] = 0;
        }
        bucketCount[i]++;
    }

    public synchronized long getHits() {
        long now = secondsClock.getAsLong();
        long total = 0;
        for (int i = 0; i < windowSeconds; i++) {
            if (now - bucketSecond[i] < windowSeconds) {
                total += bucketCount[i];
            }
        }
        return total;
    }
}
