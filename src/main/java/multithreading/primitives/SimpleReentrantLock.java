package multithreading.primitives;

/**
 * PROBLEM   : Like NonReentrantLock, but the owner may lock again without deadlocking.
 * PATTERN   : Monitor recipe plus a hold count.
 * STATE     : owner, holdCount
 * GUARD     : wait while owner != null and owner != me
 * SIGNAL    : notify when holdCount drops to 0
 * FOLLOW-UP : This is why `synchronized` is reentrant. A synchronized method can call another
 *             synchronized method on the same object.
 */
public class SimpleReentrantLock {

    private Thread owner;
    private int holdCount;

    public synchronized void lock() throws InterruptedException {
        Thread me = Thread.currentThread();
        while (owner != null && owner != me) {
            wait();
        }
        owner = me;
        holdCount++;
    }

    public synchronized void unlock() {
        if (owner != Thread.currentThread()) {
            throw new IllegalMonitorStateException("unlock by non-owner");
        }
        if (--holdCount == 0) {
            owner = null;
            notify();
        }
    }

    public synchronized int getHoldCount() {
        return owner == Thread.currentThread() ? holdCount : 0;
    }
}
