package multithreading.primitives;

/**
 * PROBLEM   : Build a semaphore with at most maxPermits permits.
 * PATTERN   : Monitor recipe. STATE = available; GUARD = available == 0; SIGNAL = notifyAll on release.
 * PITFALL   : Calling wait() without holding the monitor. Forgetting to cap release() (the JDK
 *             Semaphore does NOT cap; it lets permits grow without limit).
 * FOLLOW-UP : A semaphore with 1 permit is a mutex WITHOUT ownership, so any thread can release it.
 *             Used for rate/concurrency limits (connection pools, bulkheads).
 */
public class CountingSemaphore {

    private final int maxPermits;
    private int available;

    public CountingSemaphore(int maxPermits) {
        if (maxPermits < 1) {
            throw new IllegalArgumentException("maxPermits must be >= 1");
        }
        this.maxPermits = maxPermits;
        this.available = maxPermits;
    }

    public synchronized void acquire() throws InterruptedException {
        while (available == 0) {
            wait();
        }
        available--;
    }

    public synchronized boolean tryAcquire() {
        if (available == 0) {
            return false;
        }
        available--;
        return true;
    }

    public synchronized void release() {
        if (available == maxPermits) {
            throw new IllegalStateException("release without matching acquire");
        }
        available++;
        notifyAll();
    }

    public synchronized int availablePermits() {
        return available;
    }
}
