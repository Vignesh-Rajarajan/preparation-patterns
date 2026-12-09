package internals.maps;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.junit.Assert.*;

public class StripedConcurrentHashMapTest {

    @Test(timeout = 10_000)
    public void concurrentCompute_losesNoIncrements() throws Exception {
        StripedConcurrentHashMap<Integer, Integer> m = new StripedConcurrentHashMap<>(8);
        int threads = 8, perThread = 5_000, keys = 50;
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        CountDownLatch go = new CountDownLatch(1);
        List<Future<?>> fs = new ArrayList<>();
        for (int t = 0; t < threads; t++) {
            fs.add(pool.submit(() -> {
                go.await();
                for (int i = 0; i < perThread; i++) m.compute(i % keys, (k, v) -> v == null ? 1 : v + 1);
                return null;
            }));
        }
        go.countDown();
        for (Future<?> f : fs) f.get();
        pool.shutdown();

        int total = 0;
        for (int k = 0; k < keys; k++) total += m.get(k);
        assertEquals(threads * perThread, total);
        assertEquals(keys, m.size());
    }

    @Test(timeout = 10_000)
    public void concurrentPutsOfDistinctKeys_allVisible() throws Exception {
        StripedConcurrentHashMap<Integer, Integer> m = new StripedConcurrentHashMap<>();
        Thread[] ts = new Thread[4];
        for (int t = 0; t < ts.length; t++) {
            int base = t * 10_000;
            ts[t] = new Thread(() -> { for (int i = 0; i < 10_000; i++) m.put(base + i, i); });
            ts[t].start();
        }
        for (Thread t : ts) t.join();
        assertEquals(40_000, m.size());
        assertEquals(Integer.valueOf(123), m.get(30_123));
    }

    @Test
    public void putIfAbsent_keepsFirstValue() {
        StripedConcurrentHashMap<String, String> m = new StripedConcurrentHashMap<>();
        assertNull(m.putIfAbsent("k", "first"));
        assertEquals("first", m.putIfAbsent("k", "second"));
        assertEquals("first", m.get("k"));
    }

    @Test(expected = NullPointerException.class)
    public void nullKey_isRejected() {
        new StripedConcurrentHashMap<String, String>().put(null, "x");
    }
}
