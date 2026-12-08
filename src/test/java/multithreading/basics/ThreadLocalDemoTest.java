package multithreading.basics;

import org.junit.Test;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static multithreading.ConcurrencyTestKit.runConcurrently;
import static org.junit.Assert.assertEquals;

public class ThreadLocalDemoTest {

    @Test(timeout = 5_000)
    public void increment_eachThreadSeesOnlyItsOwnCount() throws Exception {
        ThreadLocalDemo demo = new ThreadLocalDemo();
        runConcurrently(
                () -> { for (int i = 0; i < 100; i++) demo.increment(); assertEquals(100, demo.current()); },
                () -> { for (int i = 0; i < 7; i++) demo.increment(); assertEquals(7, demo.current()); });
        assertEquals(0, demo.current()); // the test thread never incremented
    }

    @Test(timeout = 5_000)
    public void pooledThread_withoutClear_leaksValueToNextTask() throws Exception {
        ThreadLocalDemo demo = new ThreadLocalDemo();
        ExecutorService single = Executors.newSingleThreadExecutor();
        try {
            single.submit(demo::increment).get();
            assertEquals(Integer.valueOf(1), single.submit(demo::current).get()); // LEAK: same pooled thread
        } finally {
            single.shutdownNow();
        }
    }

    @Test(timeout = 5_000)
    public void clear_resetsValueForReusedThread() throws Exception {
        ThreadLocalDemo demo = new ThreadLocalDemo();
        ExecutorService single = Executors.newSingleThreadExecutor();
        try {
            single.submit(() -> {
                try {
                    demo.increment();
                } finally {
                    demo.clear(); // the fix
                }
            }).get();
            assertEquals(Integer.valueOf(0), single.submit(demo::current).get());
        } finally {
            single.shutdownNow();
        }
    }
}
