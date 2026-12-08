package multithreading.producerconsumer;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

import static multithreading.ConcurrencyTestKit.ThrowingRunnable;
import static multithreading.ConcurrencyTestKit.awaitBlocked;
import static multithreading.ConcurrencyTestKit.joinOrFail;
import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.startThread;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class BoundedBlockingQueueWithConditionsTest {

    @Test(timeout = 5_000)
    public void putThenTake_isFifo() throws Exception {
        BoundedBlockingQueueWithConditions<Integer> q = new BoundedBlockingQueueWithConditions<>(3);
        q.put(1);
        q.put(2);
        q.put(3);
        assertEquals(Integer.valueOf(1), q.take());
        assertEquals(Integer.valueOf(2), q.take());
        assertEquals(1, q.size());
    }

    @Test(timeout = 5_000)
    public void put_whenFull_blocksUntilTake() throws Exception {
        BoundedBlockingQueueWithConditions<Integer> q = new BoundedBlockingQueueWithConditions<>(1);
        q.put(1);
        Thread producer = startThread(() -> q.put(2));
        awaitBlocked(producer);
        q.take();
        joinOrFail(producer);
        assertEquals(Integer.valueOf(2), q.take());
    }

    @Test(timeout = 5_000)
    public void take_whenEmpty_blocksUntilPut() throws Exception {
        BoundedBlockingQueueWithConditions<Integer> q = new BoundedBlockingQueueWithConditions<>(1);
        Thread consumer = startThread(q::take);
        awaitBlocked(consumer);
        q.put(7);
        joinOrFail(consumer);
        assertEquals(0, q.size());
    }

    @Test(timeout = 5_000)
    public void offer_whenFullPastTimeout_returnsFalse() throws Exception {
        BoundedBlockingQueueWithConditions<Integer> q = new BoundedBlockingQueueWithConditions<>(1);
        assertTrue(q.offer(1, 10, TimeUnit.MILLISECONDS));
        assertFalse(q.offer(2, 30, TimeUnit.MILLISECONDS));
    }

    @Test(timeout = 5_000)
    public void poll_whenEmptyPastTimeout_returnsNull() throws Exception {
        assertNull(new BoundedBlockingQueueWithConditions<Integer>(1).poll(30, TimeUnit.MILLISECONDS));
    }

    @Test(timeout = 5_000)
    public void take_waitingThread_isInterruptible() throws Exception {
        BoundedBlockingQueueWithConditions<Integer> q = new BoundedBlockingQueueWithConditions<>(1);
        Thread consumer = startThread(q::take);
        awaitBlocked(consumer);
        consumer.interrupt();
        joinOrFail(consumer);
    }

    @Test(timeout = 10_000)
    public void manyProducersAndConsumers_everyItemDeliveredExactlyOnce() throws Exception {
        BoundedBlockingQueueWithConditions<Integer> q = new BoundedBlockingQueueWithConditions<>(2);
        AtomicLong sum = new AtomicLong();
        List<ThrowingRunnable> tasks = new ArrayList<>();
        for (int p = 0; p < 4; p++) {
            tasks.add(() -> { for (int i = 1; i <= 1_000; i++) q.put(i); });
            tasks.add(() -> { for (int i = 0; i < 1_000; i++) sum.addAndGet(q.take()); });
        }
        runConcurrently(tasks);
        assertEquals(4L * 1_000 * 1_001 / 2, sum.get());
    }
}
