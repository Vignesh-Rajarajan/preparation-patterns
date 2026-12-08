package multithreading.design;

import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * PROBLEM   : Register callbacks to run after a delay. One executor thread runs them on time.
 * PATTERN   : MIN-HEAP + TIMED WAIT that is INTERRUPTED BY NEW WORK.
 *             The executor sleeps until the earliest deadline. Registering a callback signals it,
 *             so it wakes up and recomputes how long to sleep (the new callback may be earlier).
 * STATE     : PriorityQueue ordered by runAtNanos, running flag
 * GUARD     : queue empty -> await(); head not due -> awaitNanos(head - now)
 * SIGNAL    : register() and shutdown() signal the condition
 * PITFALL   : 1. Running the callback WHILE HOLDING THE LOCK blocks every register() call.
 *             2. A comparator written as (int)(a - b) overflows. Use Long.compare.
 *             3. Sleeping with Thread.sleep instead of awaitNanos means new callbacks cannot wake you.
 * FOLLOW-UP : This is how ScheduledThreadPoolExecutor's DelayedWorkQueue works (plus a "leader"
 *             thread so only one waiter sleeps on a timer).
 */
public class DeferredCallbackExecutor {

    private record Scheduled(long runAtNanos, long seq, Runnable task) {
    }

    private final PriorityQueue<Scheduled> queue = new PriorityQueue<>(
            (a, b) -> a.runAtNanos != b.runAtNanos ? Long.compare(a.runAtNanos, b.runAtNanos)
                                                   : Long.compare(a.seq, b.seq));
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition changed = lock.newCondition();
    private final Thread worker;
    private long seq;
    private boolean running = true;

    public DeferredCallbackExecutor() {
        worker = new Thread(this::loop, "deferred-callback-executor");
        worker.setDaemon(true);
        worker.start();
    }

    public void register(long delay, TimeUnit unit, Runnable task) {
        lock.lock();
        try {
            if (!running) {
                throw new IllegalStateException("executor is shut down");
            }
            queue.add(new Scheduled(System.nanoTime() + unit.toNanos(delay), seq++, task));
            changed.signal(); // wake the worker: this callback may be the new earliest one
        } finally {
            lock.unlock();
        }
    }

    public void shutdown() throws InterruptedException {
        lock.lock();
        try {
            running = false;
            changed.signal();
        } finally {
            lock.unlock();
        }
        worker.join();
    }

    private void loop() {
        while (true) {
            Runnable due;
            lock.lock();
            try {
                while (true) {
                    if (!running) {
                        return;
                    }
                    if (queue.isEmpty()) {
                        changed.await();
                        continue;
                    }
                    long waitNanos = queue.peek().runAtNanos - System.nanoTime();
                    if (waitNanos <= 0) {
                        due = queue.poll().task;
                        break;
                    }
                    changed.awaitNanos(waitNanos);
                }
            } catch (InterruptedException e) {
                return;
            } finally {
                lock.unlock();
            }
            try {
                due.run(); // OUTSIDE the lock
            } catch (RuntimeException e) {
                // one bad callback must not kill the executor thread
            }
        }
    }
}
