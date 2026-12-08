package multithreading.producerconsumer;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import static multithreading.ConcurrencyTestKit.ThrowingRunnable;
import static multithreading.ConcurrencyTestKit.awaitBlocked;
import static multithreading.ConcurrencyTestKit.joinOrFail;
import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.startThread;
import static org.junit.Assert.assertEquals;

public class BoundedBlockingQueueTest {

    @Test(timeout = 5_000)
    public void enqueueThenDequeue_preservesFifoOrderAcrossWrapAround() throws Exception {
        BoundedBlockingQueue<Integer> q = new BoundedBlockingQueue<>(2);
        List<Integer> out = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            q.enqueue(i);
            out.add(q.dequeue());
        }
        assertEquals(List.of(0, 1, 2, 3, 4), out);
        assertEquals(0, q.size());
    }

    @Test(timeout = 5_000)
    public void enqueue_whenFull_blocksUntilDequeue() throws Exception {
        BoundedBlockingQueue<Integer> q = new BoundedBlockingQueue<>(1);
        q.enqueue(1);
        Thread producer = startThread(() -> q.enqueue(2));
        awaitBlocked(producer);
        assertEquals(Integer.valueOf(1), q.dequeue());
        joinOrFail(producer);
        assertEquals(1, q.size());
    }

    @Test(timeout = 5_000)
    public void dequeue_whenEmpty_blocksUntilEnqueue() throws Exception {
        BoundedBlockingQueue<String> q = new BoundedBlockingQueue<>(1);
        String[] got = new String[1];
        Thread consumer = startThread(() -> got[0] = q.dequeue());
        awaitBlocked(consumer);
        q.enqueue("x");
        joinOrFail(consumer);
        assertEquals("x", got[0]);
    }

    @Test(timeout = 10_000)
    public void manyProducersAndConsumers_everyItemDeliveredExactlyOnce() throws Exception {
        BoundedBlockingQueue<Integer> q = new BoundedBlockingQueue<>(3);
        int producers = 4;
        int perProducer = 2_000;
        AtomicLong sum = new AtomicLong();
        List<ThrowingRunnable> tasks = new ArrayList<>();
        for (int p = 0; p < producers; p++) {
            tasks.add(() -> { for (int i = 1; i <= perProducer; i++) q.enqueue(i); });
            tasks.add(() -> { for (int i = 0; i < perProducer; i++) sum.addAndGet(q.dequeue()); });
        }
        Collections.shuffle(tasks);
        runConcurrently(tasks);
        assertEquals((long) producers * perProducer * (perProducer + 1) / 2, sum.get());
    }

    @Test(expected = IllegalArgumentException.class)
    public void constructor_zeroCapacity_throws() {
        new BoundedBlockingQueue<>(0);
    }
}
