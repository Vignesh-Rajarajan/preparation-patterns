package multithreading.producerconsumer;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.function.Consumer;

/**
 * PROBLEM   : P producers and C consumers share a bounded queue. How do consumers know when to stop?
 * PATTERN   : POISON PILL. After ALL producers finish, put C sentinel objects in the queue. Each
 *             consumer exits when it takes one.
 * STATE     : BlockingQueue<Object> (the JDK does the guarding and signalling)
 * PITFALL   : 1. Sending pills before every producer is done (a consumer quits too early).
 *             2. Sending fewer pills than consumers (some consumers hang forever).
 *             3. Using null as the pill: BlockingQueue rejects nulls.
 * FOLLOW-UP : Alternatives are an interrupt + shutdownNow, or a "closed" flag with poll(timeout).
 *             Backpressure comes free from the bounded capacity.
 */
public final class PoisonPillPipeline {

    private static final Object POISON = new Object();

    private PoisonPillPipeline() {
    }

    /**
     * Each element of {@code producerSources} is fed by its own producer thread. {@code handler}
     * is called (possibly concurrently) once per item. Returns after every item has been handled.
     */
    @SuppressWarnings("unchecked")
    public static <T> void run(List<? extends Iterable<? extends T>> producerSources, int consumerCount,
                               int capacity, Consumer<? super T> handler) throws InterruptedException {
        BlockingQueue<Object> queue = new ArrayBlockingQueue<>(capacity);
        List<Thread> producers = new ArrayList<>();
        List<Thread> consumers = new ArrayList<>();
        List<Throwable> failures = java.util.Collections.synchronizedList(new ArrayList<>());

        for (Iterable<? extends T> source : producerSources) {
            producers.add(start(() -> {
                for (T item : source) {
                    queue.put(item);
                }
            }, failures));
        }
        for (int i = 0; i < consumerCount; i++) {
            consumers.add(start(() -> {
                while (true) {
                    Object next = queue.take();
                    if (next == POISON) {
                        return;
                    }
                    handler.accept((T) next);
                }
            }, failures));
        }

        for (Thread p : producers) {
            p.join();                       // 1. wait for ALL producers
        }
        for (int i = 0; i < consumerCount; i++) {
            queue.put(POISON);              // 2. then send one pill per consumer
        }
        for (Thread c : consumers) {
            c.join();
        }
        if (!failures.isEmpty()) {
            throw new IllegalStateException("worker failed", failures.get(0));
        }
    }

    private interface Body {
        void run() throws InterruptedException;
    }

    private static Thread start(Body body, List<Throwable> failures) {
        Thread t = new Thread(() -> {
            try {
                body.run();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } catch (RuntimeException e) {
                failures.add(e);
            }
        });
        t.start();
        return t;
    }
}
