package multithreading.parallel;

import java.util.stream.LongStream;

/**
 * PROBLEM   : Sum the range [from, to] faster by splitting it across threads.
 * PATTERN   : PARTITION -> compute independently -> JOIN -> combine. Each thread writes ONLY its
 *             own slot, so no locking is needed. join() makes the results visible.
 * PITFALL   : All threads adding to one shared total (needs a lock or atomic, and is slow from
 *             contention). Results written to adjacent array slots also cause FALSE SHARING
 *             (same cache line) in hot loops.
 * FOLLOW-UP : Amdahl's law: speedup <= 1 / (serial + parallel/N). Thread start-up cost hurts small
 *             inputs. LongStream.rangeClosed(...).parallel().sum() runs on the common ForkJoinPool.
 */
public final class ParallelSum {

    private ParallelSum() {
    }

    public static long sum(long from, long to, int threads) throws InterruptedException {
        if (from > to) {
            return 0;
        }
        long length = to - from + 1;
        int parts = (int) Math.min(threads, length);
        long[] partial = new long[parts];
        Thread[] workers = new Thread[parts];
        long chunk = length / parts;
        for (int p = 0; p < parts; p++) {
            final int idx = p;
            final long lo = from + p * chunk;
            final long hi = (p == parts - 1) ? to : lo + chunk - 1;
            workers[p] = new Thread(() -> {
                long s = 0;
                for (long v = lo; v <= hi; v++) {
                    s += v;
                }
                partial[idx] = s;           // each thread writes its own slot
            });
            workers[p].start();
        }
        long total = 0;
        for (int p = 0; p < parts; p++) {
            workers[p].join();
            total += partial[p];
        }
        return total;
    }

    public static long sumWithParallelStream(long from, long to) {
        return LongStream.rangeClosed(from, to).parallel().sum();
    }
}
