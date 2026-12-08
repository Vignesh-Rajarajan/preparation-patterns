package multithreading.design;

import org.junit.After;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class DeferredCallbackExecutorTest {

    private final DeferredCallbackExecutor executor = new DeferredCallbackExecutor();

    @After
    public void tearDown() throws InterruptedException {
        executor.shutdown();
    }

    @Test(timeout = 5_000)
    public void register_outOfOrder_runsInDeadlineOrder() throws Exception {
        List<String> ran = Collections.synchronizedList(new ArrayList<>());
        CountDownLatch done = new CountDownLatch(3);
        executor.register(300, TimeUnit.MILLISECONDS, () -> { ran.add("300"); done.countDown(); });
        executor.register(100, TimeUnit.MILLISECONDS, () -> { ran.add("100"); done.countDown(); });
        executor.register(200, TimeUnit.MILLISECONDS, () -> { ran.add("200"); done.countDown(); });
        assertTrue(done.await(3, TimeUnit.SECONDS));
        assertEquals(List.of("100", "200", "300"), ran);
    }

    @Test(timeout = 5_000)
    public void register_neverRunsBeforeDeadline() throws Exception {
        long start = System.nanoTime();
        long[] ranAfterMs = new long[1];
        CountDownLatch done = new CountDownLatch(1);
        executor.register(150, TimeUnit.MILLISECONDS, () -> {
            ranAfterMs[0] = (System.nanoTime() - start) / 1_000_000;
            done.countDown();
        });
        assertTrue(done.await(3, TimeUnit.SECONDS));
        assertTrue("ran after " + ranAfterMs[0] + "ms", ranAfterMs[0] >= 150);
    }

    @Test(timeout = 5_000)
    public void register_earlierCallbackWhileSleeping_wakesExecutorEarly() throws Exception {
        CountDownLatch early = new CountDownLatch(1);
        executor.register(10, TimeUnit.SECONDS, () -> { });
        Thread.sleep(50);                                  // executor is now sleeping ~10s
        long start = System.nanoTime();
        executor.register(50, TimeUnit.MILLISECONDS, early::countDown);
        assertTrue("early callback was stuck behind the late one", early.await(2, TimeUnit.SECONDS));
        assertTrue((System.nanoTime() - start) / 1_000_000 < 2_000);
    }

    @Test(timeout = 5_000)
    public void register_throwingCallback_doesNotKillExecutor() throws Exception {
        CountDownLatch after = new CountDownLatch(1);
        executor.register(10, TimeUnit.MILLISECONDS, () -> { throw new RuntimeException("boom"); });
        executor.register(30, TimeUnit.MILLISECONDS, after::countDown);
        assertTrue(after.await(2, TimeUnit.SECONDS));
    }

    @Test(timeout = 5_000, expected = IllegalStateException.class)
    public void register_afterShutdown_throws() throws Exception {
        executor.shutdown();
        executor.register(1, TimeUnit.MILLISECONDS, () -> { });
    }
}
