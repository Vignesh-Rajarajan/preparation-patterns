package multithreading;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.BooleanSupplier;

import static org.junit.Assert.fail;

/**
 * Every concurrency test in this package follows the same 3 steps: ARRANGE -> RACE -> ASSERT.
 *
 *   ARRANGE : build the object under test and a thread-safe recorder (a synchronized list or an atomic).
 *   RACE    : runConcurrently(...) starts all tasks at the SAME instant (start gate) for maximum
 *             contention, and fails with a clear message if they do not finish (deadlock or missed signal).
 *   ASSERT  : check the INVARIANT (order, exclusivity, totals), not timing.
 *
 * To prove that something BLOCKS, use startThread(...) + awaitBlocked(...): never sleep and hope.
 */
public final class ConcurrencyTestKit {

    public static final long DEFAULT_TIMEOUT_MS = 5_000;

    private ConcurrencyTestKit() {
    }

    @FunctionalInterface
    public interface ThrowingRunnable {
        void run() throws Exception;
    }

    public static void runConcurrently(ThrowingRunnable... tasks) throws Exception {
        runConcurrently(DEFAULT_TIMEOUT_MS, Arrays.asList(tasks));
    }

    public static void runConcurrently(List<ThrowingRunnable> tasks) throws Exception {
        runConcurrently(DEFAULT_TIMEOUT_MS, tasks);
    }

    public static void runConcurrently(long timeoutMs, List<ThrowingRunnable> tasks) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(tasks.size());
        CountDownLatch startGate = new CountDownLatch(1);
        try {
            List<Future<?>> futures = new ArrayList<>();
            for (ThrowingRunnable task : tasks) {
                futures.add(pool.submit(() -> {
                    startGate.await();
                    task.run();
                    return null;
                }));
            }
            startGate.countDown();
            long deadline = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(timeoutMs);
            for (Future<?> f : futures) {
                try {
                    f.get(Math.max(0, deadline - System.nanoTime()), TimeUnit.NANOSECONDS);
                } catch (TimeoutException e) {
                    fail("tasks did not finish within " + timeoutMs + "ms: deadlock or missed signal?");
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    if (cause instanceof Exception ex) {
                        throw ex;
                    }
                    if (cause instanceof Error err) {
                        throw err;
                    }
                    throw e;
                }
            }
        } finally {
            pool.shutdownNow();
        }
    }

    /** n copies of the same task. */
    public static List<ThrowingRunnable> times(int n, ThrowingRunnable task) {
        List<ThrowingRunnable> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(task);
        }
        return list;
    }

    /** Runs the body repeatedly to shake out rare interleavings. */
    public static void repeat(int times, ThrowingRunnable body) throws Exception {
        for (int i = 0; i < times; i++) {
            body.run();
        }
    }

    /** Starts a daemon thread; exceptions (including InterruptedException) are swallowed. */
    public static Thread startThread(ThrowingRunnable body) {
        Thread t = new Thread(() -> {
            try {
                body.run();
            } catch (Exception ignored) {
                // the test asserts on observable state instead
            }
        });
        t.setDaemon(true);
        t.start();
        return t;
    }

    /** Waits until the thread is parked (WAITING, TIMED_WAITING or BLOCKED). Fails otherwise. */
    public static void awaitBlocked(Thread t) throws InterruptedException {
        awaitTrue("thread " + t.getName() + " never blocked", () -> {
            Thread.State s = t.getState();
            return s == Thread.State.WAITING || s == Thread.State.TIMED_WAITING || s == Thread.State.BLOCKED;
        });
    }

    /** Polls a condition until it is true or the default timeout passes. */
    public static void awaitTrue(String message, BooleanSupplier condition) throws InterruptedException {
        long deadline = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(DEFAULT_TIMEOUT_MS);
        while (!condition.getAsBoolean()) {
            if (System.nanoTime() > deadline) {
                fail(message);
            }
            Thread.sleep(5);
        }
    }

    public static void joinOrFail(Thread t) throws InterruptedException {
        t.join(DEFAULT_TIMEOUT_MS);
        if (t.isAlive()) {
            fail("thread " + t.getName() + " did not finish");
        }
    }
}
