package internals.concurrent;

import org.junit.Test;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

import static multithreading.ConcurrencyTestKit.*;
import static org.junit.Assert.*;

public class ArrayBlockingQueueImplTest {

    @Test(timeout = 5_000)
    public void fifo_andWrapsAround() throws Exception {
        ArrayBlockingQueueImpl<Integer> q = new ArrayBlockingQueueImpl<>(2);
        for (int i = 0; i < 10; i++) {
            q.put(i);
            assertEquals(Integer.valueOf(i), q.take());
        }
    }

    @Test(timeout = 5_000)
    public void put_whenFull_blocksUntilTake() throws Exception {
        ArrayBlockingQueueImpl<Integer> q = new ArrayBlockingQueueImpl<>(1);
        q.put(1);
        Thread producer = startThread(() -> q.put(2));
        awaitBlocked(producer);
        assertEquals(Integer.valueOf(1), q.take());
        joinOrFail(producer);
        assertEquals(1, q.size());
    }

    @Test(timeout = 5_000)
    public void timedOps_giveUp() throws Exception {
        ArrayBlockingQueueImpl<Integer> q = new ArrayBlockingQueueImpl<>(1);
        assertNull(q.poll(10, TimeUnit.MILLISECONDS));
        q.put(1);
        assertFalse(q.offer(2, 10, TimeUnit.MILLISECONDS));
    }

    @Test(timeout = 10_000)
    public void manyProducersConsumers_conserveItems() throws Exception {
        ArrayBlockingQueueImpl<Integer> q = new ArrayBlockingQueueImpl<>(4);
        AtomicLong sum = new AtomicLong();
        int n = 2_000;
        runConcurrently(
                () -> { for (int i = 1; i <= n; i++) q.put(i); },
                () -> { for (int i = 1; i <= n; i++) q.put(i); },
                () -> { for (int i = 0; i < n; i++) sum.addAndGet(q.take()); },
                () -> { for (int i = 0; i < n; i++) sum.addAndGet(q.take()); });
        assertEquals(2L * n * (n + 1) / 2, sum.get());
    }
}
