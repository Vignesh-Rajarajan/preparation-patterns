package multithreading.basics;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/**
 * PROBLEM   : Know the thread API cold: start vs run, join, interrupt, daemon, and the states.
 * PATTERN   : Lifecycle. NEW -> RUNNABLE -> (BLOCKED | WAITING | TIMED_WAITING) -> TERMINATED
 * PITFALL   : 1. Calling run() does NOT start a thread; it is a plain method call on your thread.
 *             2. Swallowing InterruptedException loses the cancel request. Restore it with
 *                Thread.currentThread().interrupt() or rethrow it.
 *             3. The JVM exits without waiting for daemon threads, and their finally blocks may not run.
 * FOLLOW-UP : BLOCKED means waiting to ENTER a synchronized block. WAITING means wait(), join(),
 *             park() or LockSupport. Threads waiting on a j.u.c Lock show as WAITING, not BLOCKED.
 */
public final class ThreadLifecycle {

    private ThreadLifecycle() {
    }

    /** Returns the name of the thread that actually executed the body. */
    public static String nameOfThreadThatRan(boolean useStart) throws InterruptedException {
        AtomicReference<String> ranOn = new AtomicReference<>();
        Thread t = new Thread(() -> ranOn.set(Thread.currentThread().getName()), "worker");
        if (useStart) {
            t.start();
            t.join();
        } else {
            t.run(); // just a method call
        }
        return ranOn.get();
    }

    /** Starts a worker that sleeps "forever" until it is interrupted. Cooperative cancellation. */
    public static final class InterruptibleSleeper implements Runnable {
        private final CountDownLatch started = new CountDownLatch(1);
        private volatile boolean sawInterrupt;
        private volatile boolean flagRestored;

        @Override
        public void run() {
            started.countDown();
            try {
                Thread.sleep(Long.MAX_VALUE);
            } catch (InterruptedException e) {
                sawInterrupt = true;
                Thread.currentThread().interrupt(); // restore the flag: the golden rule
                flagRestored = Thread.currentThread().isInterrupted();
            }
        }

        public void awaitStarted() throws InterruptedException {
            started.await();
        }

        public boolean sawInterrupt() {
            return sawInterrupt;
        }

        public boolean flagRestored() {
            return flagRestored;
        }
    }

    public static Thread newDaemon(Runnable body) {
        Thread t = new Thread(body);
        t.setDaemon(true); // must be set before start()
        return t;
    }
}
