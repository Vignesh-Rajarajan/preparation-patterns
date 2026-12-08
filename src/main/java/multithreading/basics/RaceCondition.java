package multithreading.basics;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.LongAdder;

/**
 * PROBLEM   : N threads each increment a shared counter K times. We expect N*K at the end.
 * PATTERN   : Mutual exclusion. Make the read-modify-write step atomic.
 * STATE     : one long count
 * GUARD     : none. Nobody waits for a condition; we only need atomicity.
 * SIGNAL    : none
 * PITFALL   : count++ is three steps (read, add, write), so two threads can lose an update.
 *             volatile gives visibility but NOT atomicity.
 * FOLLOW-UP : synchronized (simple) vs AtomicLong (CAS, lock-free) vs LongAdder
 *             (striped cells, best for write-heavy, high-contention counters such as metrics).
 */
public final class RaceCondition {

    private RaceCondition() {
    }

    public interface Counter {
        void increment();

        long get();
    }

    /** BROKEN on purpose: shows lost updates. */
    public static final class UnsafeCounter implements Counter {
        private long count;

        @Override
        public void increment() {
            count++;
        }

        @Override
        public long get() {
            return count;
        }
    }

    /** Fix 1: intrinsic lock (monitor). */
    public static final class SynchronizedCounter implements Counter {
        private long count;

        @Override
        public synchronized void increment() {
            count++;
        }

        @Override
        public synchronized long get() {
            return count;
        }
    }

    /** Fix 2: compare-and-swap. */
    public static final class AtomicCounter implements Counter {
        private final AtomicLong count = new AtomicLong();

        @Override
        public void increment() {
            count.incrementAndGet();
        }

        @Override
        public long get() {
            return count.get();
        }
    }

    /** Fix 3: striped counter. Very fast writes; get() is a sum, not an atomic snapshot. */
    public static final class LongAdderCounter implements Counter {
        private final LongAdder count = new LongAdder();

        @Override
        public void increment() {
            count.increment();
        }

        @Override
        public long get() {
            return count.sum();
        }
    }

    /** Runs {@code threads} threads that each call increment() {@code perThread} times, then returns get(). */
    public static long incrementConcurrently(Counter counter, int threads, int perThread) throws InterruptedException {
        Thread[] workers = new Thread[threads];
        for (int i = 0; i < threads; i++) {
            workers[i] = new Thread(() -> {
                for (int j = 0; j < perThread; j++) {
                    counter.increment();
                }
            });
            workers[i].start();
        }
        for (Thread worker : workers) {
            worker.join(); // join() also gives a happens-before edge, so we see the workers' writes
        }
        return counter.get();
    }
}
