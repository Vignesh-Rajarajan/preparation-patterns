package internals.concurrent;

import org.junit.Test;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.Assert.*;

public class SimpleThreadPoolTest {

    @Test(timeout = 5_000)
    public void shutdown_runsAllSubmittedTasks() throws Exception {
        SimpleThreadPool pool = new SimpleThreadPool(3, 4);
        AtomicInteger done = new AtomicInteger();
        for (int i = 0; i < 100; i++) pool.execute(done::incrementAndGet);
        pool.shutdown();
        assertTrue(pool.awaitTermination(2, TimeUnit.SECONDS));
        assertEquals(100, done.get());
    }

    @Test(timeout = 5_000)
    public void throwingTask_doesNotKillWorker() throws Exception {
        SimpleThreadPool pool = new SimpleThreadPool(1);
        AtomicInteger done = new AtomicInteger();
        Thread.setDefaultUncaughtExceptionHandler((t, e) -> { });
        try {
            pool.execute(() -> { throw new RuntimeException("boom"); });
            pool.execute(done::incrementAndGet);
            pool.shutdown();
            assertTrue(pool.awaitTermination(2, TimeUnit.SECONDS));
            assertEquals(1, done.get());
        } finally {
            Thread.setDefaultUncaughtExceptionHandler(null);
        }
    }

    @Test(expected = RejectedExecutionException.class)
    public void execute_afterShutdown_rejects() throws Exception {
        SimpleThreadPool pool = new SimpleThreadPool(1);
        pool.shutdown();
        pool.execute(() -> { });
    }
}
