package multithreading.primitives;

import org.junit.Test;

import static multithreading.ConcurrencyTestKit.awaitBlocked;
import static multithreading.ConcurrencyTestKit.joinOrFail;
import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.startThread;
import static multithreading.ConcurrencyTestKit.times;
import static org.junit.Assert.assertEquals;

public class SimpleCountDownLatchTest {

    @Test(timeout = 5_000)
    public void await_beforeCountReachesZero_blocks() throws Exception {
        SimpleCountDownLatch latch = new SimpleCountDownLatch(2);
        Thread waiter = startThread(latch::await);
        latch.countDown();
        awaitBlocked(waiter);
        latch.countDown();
        joinOrFail(waiter);
    }

    @Test(timeout = 5_000)
    public void await_atZero_returnsImmediately() throws Exception {
        new SimpleCountDownLatch(0).await();
    }

    @Test
    public void countDown_belowZero_staysAtZero() {
        SimpleCountDownLatch latch = new SimpleCountDownLatch(1);
        latch.countDown();
        latch.countDown();
        assertEquals(0, latch.getCount());
    }

    @Test(timeout = 5_000)
    public void countDown_fromManyThreads_releasesAllWaiters() throws Exception {
        SimpleCountDownLatch latch = new SimpleCountDownLatch(10);
        Thread w1 = startThread(latch::await);
        Thread w2 = startThread(latch::await);
        runConcurrently(times(10, latch::countDown));
        joinOrFail(w1);
        joinOrFail(w2);
        assertEquals(0, latch.getCount());
    }
}
