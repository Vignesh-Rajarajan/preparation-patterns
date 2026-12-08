package multithreading.primitives;

/**
 * PROBLEM   : Build a mutex from wait/notify.
 * PATTERN   : Monitor recipe. STATE = owner; GUARD = owner != null; SIGNAL = notify on unlock.
 * PITFALL   : The same thread calling lock() twice DEADLOCKS ITSELF (that is what non-reentrant
 *             means). Not tracking the owner lets any thread unlock.
 * FOLLOW-UP : notify() is fine here because every waiter waits for the same thing ("lock free").
 *             It is not fair (barging). For fairness, use a FIFO queue of waiters (like AQS).
 */
public class NonReentrantLock {

    private Thread owner;

    public synchronized void lock() throws InterruptedException {
        while (owner != null) {
            wait();
        }
        owner = Thread.currentThread();
    }

    public synchronized void unlock() {
        if (owner != Thread.currentThread()) {
            throw new IllegalMonitorStateException("unlock by non-owner");
        }
        owner = null;
        notify();
    }

    public synchronized boolean isLocked() {
        return owner != null;
    }
}
