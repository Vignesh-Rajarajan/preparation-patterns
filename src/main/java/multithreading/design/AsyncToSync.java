package multithreading.design;

import java.util.concurrent.CountDownLatch;

/**
 * PROBLEM   : (Asked at Netflix) A library offers only asynchronous execution with a callback.
 *             Write a synchronous version that returns only after the callback has run.
 * PATTERN   : ONE-SHOT SIGNAL. Wrap the callback: run the original, then count down a latch.
 *             The caller awaits the latch.
 * PITFALL   : With wait/notify (the Educative solution) you need a "done" flag checked in a while
 *             loop. Otherwise, if the callback finishes BEFORE the caller calls wait(), the notify
 *             is lost and the caller hangs. A latch remembers that it was signalled, so it does not
 *             have this problem.
 * FOLLOW-UP : CompletableFuture is the modern answer: complete it in the callback and join() it.
 *             Also discuss timeouts and propagating exceptions from the callback.
 */
public final class AsyncToSync {

    private AsyncToSync() {
    }

    /** The asynchronous API we were given. */
    public interface AsyncExecutor {
        void execute(Runnable callback);
    }

    /** A sample async executor: does "work" on a new thread, then runs the callback. */
    public static AsyncExecutor delayed(long workMs) {
        return callback -> new Thread(() -> {
            try {
                Thread.sleep(workMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            callback.run();
        }).start();
    }

    /** Synchronous wrapper: returns only after {@code callback} has finished. */
    public static void executeAndWait(AsyncExecutor executor, Runnable callback) throws InterruptedException {
        CountDownLatch done = new CountDownLatch(1);
        executor.execute(() -> {
            try {
                callback.run();
            } finally {
                done.countDown();
            }
        });
        done.await();
    }
}
