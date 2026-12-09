package internals.concurrent;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/**
 * PROBLEM   : Implement a fixed-size thread pool: execute(), shutdown(), awaitTermination().
 * IDEA      : N worker threads loop on queue.take() and run each task.
 * STATE     : task queue, the workers, a shutdown flag
 * SHUTDOWN  : graceful. Stop accepting tasks, then offer one POISON PILL per worker. Each worker
 *             drains the real tasks queued ahead of its pill, then exits. Because the queue is
 *             FIFO, every task submitted before shutdown() still runs.
 * ROBUST    : a task that throws must not kill its worker, so catch, report and keep looping.
 *             (ThreadPoolExecutor replaces the dead worker instead.)
 * PITFALL   : the old version created each worker twice, polled queue.isEmpty() with sleep(1)
 *             (an empty queue does not mean the tasks have FINISHED), and offer() silently
 *             dropped tasks when the queue was full.
 * FOLLOW-UP : ThreadPoolExecutor: core vs max threads, a bounded queue with a rejection policy
 *             (Abort / CallerRuns / Discard), keepAlive, shutdownNow() (interrupt + drain).
 *             Size the pool at about #cores for CPU-bound work, more for I/O-bound work. Use virtual threads for blocking I/O.
 */
public class SimpleThreadPool {

    private static final Runnable POISON = () -> { };

    private final BlockingQueue<Runnable> queue;
    private final List<Thread> workers = new ArrayList<>();
    private volatile boolean shutdown;

    public SimpleThreadPool(int threads) {
        this(threads, Integer.MAX_VALUE);
    }

    public SimpleThreadPool(int threads, int queueCapacity) {
        if (threads < 1) throw new IllegalArgumentException("threads must be >= 1");
        queue = new LinkedBlockingQueue<>(queueCapacity);
        for (int i = 0; i < threads; i++) {
            Thread t = new Thread(this::workLoop, "pool-worker-" + i);
            workers.add(t);
            t.start();
        }
    }

    /**
     * Blocks while the queue is full (back-pressure). Throws once the pool is shut down.
     * The check and the put happen under the same monitor as shutdown(), so no task can slip
     * in behind the poison pills and get stranded.
     */
    public synchronized void execute(Runnable task) throws InterruptedException {
        if (task == null) throw new NullPointerException();
        if (shutdown) throw new RejectedExecutionException("pool is shut down");
        queue.put(task);
    }

    public synchronized void shutdown() {
        if (shutdown) return;
        shutdown = true;
        for (int i = 0; i < workers.size(); i++) {
            // put() rather than offer(): the pill must be enqueued even if the queue is full
            try {
                queue.put(POISON);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
        long deadline = System.nanoTime() + unit.toNanos(timeout);
        for (Thread t : workers) {
            long remainingMs = TimeUnit.NANOSECONDS.toMillis(deadline - System.nanoTime());
            if (remainingMs <= 0) return false;
            t.join(remainingMs);
            if (t.isAlive()) return false;
        }
        return true;
    }

    public boolean isShutdown() {
        return shutdown;
    }

    private void workLoop() {
        while (true) {
            Runnable task;
            try {
                task = queue.take();
            } catch (InterruptedException e) {
                return;
            }
            if (task == POISON) return;
            try {
                task.run();
            } catch (RuntimeException e) {
                Thread t = Thread.currentThread();
                t.getUncaughtExceptionHandler().uncaughtException(t, e);
            }
        }
    }
}
