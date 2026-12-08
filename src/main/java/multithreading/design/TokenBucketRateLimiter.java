package multithreading.design;

import java.util.function.LongSupplier;

/**
 * PROBLEM   : Allow at most {@code refillPerSecond} requests per second on average, with bursts of
 *             up to {@code capacity}.
 * PATTERN   : LAZY REFILL. There is no background thread adding tokens. On every call, add
 *             elapsed * rate tokens (capped at capacity), then try to take one.
 * STATE     : tokens (double), lastRefillNanos
 * GUARD     : tokens >= 1
 * SIGNAL    : none needed. Waiters compute how long until the next token and sleep that long.
 * PITFALL   : A background refill thread per bucket does not scale to millions of users.
 *             Use System.nanoTime() (monotonic), NOT currentTimeMillis() (wall clock can jump).
 * FOLLOW-UP : Distributed limiter: keep the bucket in Redis with an atomic Lua script.
 *             Alternatives: leaky bucket (smooth output), fixed window (bursty at edges),
 *             sliding-window log or counter.
 *             The clock is injected so tests are deterministic.
 */
public class TokenBucketRateLimiter {

    private final long capacity;
    private final double tokensPerNano;
    private final LongSupplier nanoClock;
    private double tokens;
    private long lastRefillNanos;

    public TokenBucketRateLimiter(long capacity, double refillPerSecond) {
        this(capacity, refillPerSecond, System::nanoTime);
    }

    public TokenBucketRateLimiter(long capacity, double refillPerSecond, LongSupplier nanoClock) {
        if (capacity < 1 || refillPerSecond <= 0) {
            throw new IllegalArgumentException("capacity >= 1 and refillPerSecond > 0 required");
        }
        this.capacity = capacity;
        this.tokensPerNano = refillPerSecond / 1_000_000_000d;
        this.nanoClock = nanoClock;
        this.tokens = capacity;                 // start full: allow an initial burst
        this.lastRefillNanos = nanoClock.getAsLong();
    }

    /** Non-blocking: take a token if one is available. */
    public synchronized boolean tryAcquire() {
        refill();
        if (tokens >= 1) {
            tokens -= 1;
            return true;
        }
        return false;
    }

    /** Blocking: waits until a token is available. Use only with a real clock. */
    public synchronized void acquire() throws InterruptedException {
        while (true) {
            refill();
            if (tokens >= 1) {
                tokens -= 1;
                return;
            }
            long waitNanos = (long) Math.ceil((1 - tokens) / tokensPerNano);
            long ms = Math.max(1, waitNanos / 1_000_000);
            wait(ms); // releases the monitor while waiting, so other callers can use tryAcquire
        }
    }

    public synchronized double availableTokens() {
        refill();
        return tokens;
    }

    private void refill() {
        long now = nanoClock.getAsLong();
        tokens = Math.min(capacity, tokens + (now - lastRefillNanos) * tokensPerNano);
        lastRefillNanos = now;
    }
}
