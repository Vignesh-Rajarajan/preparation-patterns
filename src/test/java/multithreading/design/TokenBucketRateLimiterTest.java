package multithreading.design;

import org.junit.Test;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.times;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class TokenBucketRateLimiterTest {

    private static final long SECOND = 1_000_000_000L;
    private final AtomicLong fakeNanos = new AtomicLong();

    @Test
    public void tryAcquire_startsFull_allowsBurstUpToCapacity() {
        TokenBucketRateLimiter limiter = new TokenBucketRateLimiter(3, 1, fakeNanos::get);
        assertTrue(limiter.tryAcquire());
        assertTrue(limiter.tryAcquire());
        assertTrue(limiter.tryAcquire());
        assertFalse(limiter.tryAcquire());
    }

    @Test
    public void tryAcquire_afterTimePasses_refillsAtRate() {
        TokenBucketRateLimiter limiter = new TokenBucketRateLimiter(2, 2, fakeNanos::get);
        limiter.tryAcquire();
        limiter.tryAcquire();
        assertFalse(limiter.tryAcquire());

        fakeNanos.addAndGet(SECOND / 2);              // 0.5s * 2/s = 1 token
        assertTrue(limiter.tryAcquire());
        assertFalse(limiter.tryAcquire());
    }

    @Test
    public void availableTokens_longIdle_cappedAtCapacity() {
        TokenBucketRateLimiter limiter = new TokenBucketRateLimiter(5, 10, fakeNanos::get);
        fakeNanos.addAndGet(3_600 * SECOND);
        assertEquals(5.0, limiter.availableTokens(), 1e-9);
    }

    @Test(timeout = 5_000)
    public void tryAcquire_concurrentCallers_neverGrantsMoreThanAvailable() throws Exception {
        TokenBucketRateLimiter limiter = new TokenBucketRateLimiter(100, 1, fakeNanos::get);
        AtomicInteger granted = new AtomicInteger();
        runConcurrently(times(16, () -> {
            for (int i = 0; i < 50; i++) {
                if (limiter.tryAcquire()) granted.incrementAndGet();
            }
        }));
        assertEquals(100, granted.get());
    }

    @Test(timeout = 5_000)
    public void acquire_emptyBucket_blocksAboutOneRefillInterval() throws Exception {
        TokenBucketRateLimiter limiter = new TokenBucketRateLimiter(1, 20); // real clock, 1 token per 50ms
        limiter.acquire();                                                  // takes the initial token
        long start = System.nanoTime();
        limiter.acquire();
        limiter.acquire();
        long elapsedMs = (System.nanoTime() - start) / 1_000_000;
        assertTrue("elapsed " + elapsedMs + "ms", elapsedMs >= 90);
    }

    @Test(expected = IllegalArgumentException.class)
    public void constructor_zeroRate_throws() {
        new TokenBucketRateLimiter(1, 0);
    }
}
