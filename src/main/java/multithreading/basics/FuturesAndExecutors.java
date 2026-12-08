package multithreading.basics;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionService;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.function.Supplier;

/**
 * PROBLEM   : Run work on a pool and get results, errors and cancellation back.
 * PATTERN   : Separate task submission from execution (Executor). A Future is a handle to the result.
 * PITFALL   : 1. Exceptions thrown in a task reach the caller ONLY through future.get(), wrapped
 *                in ExecutionException. With execute() they go to the uncaught exception handler.
 *             2. Forgetting shutdown() keeps non-daemon pool threads alive, so the JVM never exits.
 *             3. Busy-waiting on isDone(). Block on get() or use a CompletionService instead.
 *             4. java.util.Timer has one thread: a slow task delays all others, and an exception
 *                kills the timer. Prefer ScheduledExecutorService.
 * FOLLOW-UP : Size pools: CPU-bound work ~ #cores; IO-bound ~ cores * (1 + wait/compute).
 *             Use a bounded queue and a rejection policy (CallerRunsPolicy = backpressure).
 *             Virtual threads (Java 21+) suit blocking IO; do not pool them.
 */
public final class FuturesAndExecutors {

    private FuturesAndExecutors() {
    }

    /** The simplest possible Executor: one new thread per task. Useful to explain what a pool saves. */
    public static final class ThreadPerTaskExecutor implements Executor {
        @Override
        public void execute(Runnable task) {
            new Thread(task).start();
        }
    }

    public static Future<Long> sumAsync(ExecutorService pool, int n) {
        return pool.submit(() -> {
            long sum = 0;
            for (int i = 1; i <= n; i++) {
                sum += i;
            }
            return sum;
        });
    }

    public static Future<Integer> failingTask(ExecutorService pool, String message) {
        return pool.submit(() -> {
            throw new IllegalStateException(message);
        });
    }

    /**
     * Submits tasks that sleep for the given delays and returns their indexes in COMPLETION order
     * (not submission order). This is what ExecutorCompletionService is for.
     */
    public static List<Integer> completionOrder(ExecutorService pool, List<Long> delaysMs)
            throws InterruptedException, ExecutionException {
        CompletionService<Integer> cs = new ExecutorCompletionService<>(pool);
        for (int i = 0; i < delaysMs.size(); i++) {
            final int index = i;
            final long delay = delaysMs.get(i);
            cs.submit(() -> {
                Thread.sleep(delay);
                return index;
            });
        }
        List<Integer> order = new ArrayList<>();
        for (int i = 0; i < delaysMs.size(); i++) {
            order.add(cs.take().get()); // take() blocks until the NEXT task finishes
        }
        return order;
    }

    /** Fan out two independent calls, then combine them without blocking a thread in between. */
    public static <A, B, R> CompletableFuture<R> combine(Executor pool, Supplier<A> left, Supplier<B> right,
                                                         java.util.function.BiFunction<A, B, R> merge) {
        return CompletableFuture.supplyAsync(left, pool)
                .thenCombine(CompletableFuture.supplyAsync(right, pool), merge);
    }
}
