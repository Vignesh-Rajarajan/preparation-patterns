package multithreading.basics;

import org.junit.After;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class FuturesAndExecutorsTest {

    private final ExecutorService pool = Executors.newFixedThreadPool(4);

    @After
    public void shutdown() {
        pool.shutdownNow();
    }

    @Test(timeout = 5_000)
    public void sumAsync_returnsResultThroughFuture() throws Exception {
        assertEquals(Long.valueOf(5050), FuturesAndExecutors.sumAsync(pool, 100).get());
    }

    @Test(timeout = 5_000)
    public void failingTask_exceptionSurfacesWrappedInExecutionException() throws Exception {
        Future<Integer> f = FuturesAndExecutors.failingTask(pool, "boom");
        try {
            f.get();
            fail("expected ExecutionException");
        } catch (ExecutionException e) {
            assertTrue(e.getCause() instanceof IllegalStateException);
            assertEquals("boom", e.getCause().getMessage());
        }
    }

    @Test(timeout = 5_000)
    public void cancel_runningTask_interruptsIt() throws Exception {
        CountDownLatch started = new CountDownLatch(1);
        CountDownLatch interrupted = new CountDownLatch(1);
        Future<?> f = pool.submit(() -> {
            started.countDown();
            try {
                Thread.sleep(60_000);
            } catch (InterruptedException e) {
                interrupted.countDown();
            }
        });
        started.await();
        assertTrue(f.cancel(true));
        assertTrue(f.isCancelled());
        assertTrue(interrupted.await(2, TimeUnit.SECONDS));
    }

    @Test(timeout = 5_000)
    public void completionOrder_returnsFastestFirst() throws Exception {
        List<Integer> order = FuturesAndExecutors.completionOrder(pool, Arrays.asList(300L, 10L, 150L));
        assertEquals(Arrays.asList(1, 2, 0), order);
    }

    @Test(timeout = 5_000)
    public void combine_mergesTwoAsyncResults() {
        assertEquals("6-x", FuturesAndExecutors.combine(pool, () -> 6, () -> "x", (a, b) -> a + "-" + b).join());
    }

    @Test(timeout = 5_000)
    public void threadPerTaskExecutor_runsTaskOnAnotherThread() throws Exception {
        CountDownLatch done = new CountDownLatch(1);
        String[] ranOn = new String[1];
        new FuturesAndExecutors.ThreadPerTaskExecutor().execute(() -> {
            ranOn[0] = Thread.currentThread().getName();
            done.countDown();
        });
        assertTrue(done.await(2, TimeUnit.SECONDS));
        assertNotEquals(Thread.currentThread().getName(), ranOn[0]);
    }
}
