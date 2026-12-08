package multithreading.primitives;

import org.junit.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static multithreading.ConcurrencyTestKit.awaitBlocked;
import static multithreading.ConcurrencyTestKit.joinOrFail;
import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.startThread;
import static multithreading.ConcurrencyTestKit.times;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class CountingSemaphoreTest {

    @Test(timeout = 5_000)
    public void acquire_withPermits_decrementsAvailable() throws Exception {
        CountingSemaphore s = new CountingSemaphore(2);
        s.acquire();
        assertEquals(1, s.availablePermits());
    }

    @Test(timeout = 5_000)
    public void acquire_whenExhausted_blocksUntilRelease() throws Exception {
        CountingSemaphore s = new CountingSemaphore(1);
        s.acquire();
        Thread waiter = startThread(s::acquire);
        awaitBlocked(waiter);
        s.release();
        joinOrFail(waiter);
        assertEquals(0, s.availablePermits());
    }

    @Test
    public void tryAcquire_whenExhausted_returnsFalseImmediately() {
        CountingSemaphore s = new CountingSemaphore(1);
        assertTrue(s.tryAcquire());
        assertFalse(s.tryAcquire());
    }

    @Test(expected = IllegalStateException.class)
    public void release_beyondMax_throws() {
        new CountingSemaphore(1).release();
    }

    @Test(timeout = 10_000)
    public void acquire_underContention_neverExceedsMaxConcurrent() throws Exception {
        CountingSemaphore s = new CountingSemaphore(3);
        AtomicInteger inside = new AtomicInteger();
        AtomicInteger maxSeen = new AtomicInteger();
        runConcurrently(times(10, () -> {
            for (int i = 0; i < 200; i++) {
                s.acquire();
                try {
                    maxSeen.accumulateAndGet(inside.incrementAndGet(), Math::max);
                    Thread.yield();
                    inside.decrementAndGet();
                } finally {
                    s.release();
                }
            }
        }));
        assertTrue("max concurrent was " + maxSeen.get(), maxSeen.get() <= 3);
        assertEquals(3, s.availablePermits());
    }
}
