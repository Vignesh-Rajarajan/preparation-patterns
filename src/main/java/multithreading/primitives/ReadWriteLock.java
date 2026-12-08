package multithreading.primitives;

/**
 * PROBLEM   : Many readers may hold the lock at the same time; a writer needs it alone.
 * PATTERN   : Monitor recipe with TWO guards, and WRITER PREFERENCE.
 * STATE     : activeReaders, writerActive, waitingWriters
 * GUARD     : reader waits while a writer is active OR a writer is waiting (stops writer starvation)
 *             writer waits while a writer is active OR any reader is active
 * SIGNAL    : notifyAll on every release (readers and writers wait for different things)
 * PITFALL   : The reader-preferring version (readers ignore waiting writers) starves writers.
 *             notify() can wake a reader when only a writer could proceed, so the signal is lost.
 * FOLLOW-UP : JDK ReentrantReadWriteLock (supports downgrading write -> read, NOT upgrading),
 *             and StampedLock for optimistic reads.
 */
public class ReadWriteLock {

    private int activeReaders;
    private boolean writerActive;
    private int waitingWriters;

    public synchronized void lockRead() throws InterruptedException {
        while (writerActive || waitingWriters > 0) {
            wait();
        }
        activeReaders++;
    }

    public synchronized void unlockRead() {
        if (activeReaders == 0) {
            throw new IllegalMonitorStateException("no active reader");
        }
        activeReaders--;
        notifyAll();
    }

    public synchronized void lockWrite() throws InterruptedException {
        waitingWriters++;
        try {
            while (writerActive || activeReaders > 0) {
                wait();
            }
        } finally {
            waitingWriters--; // also runs when interrupted, so readers are not blocked forever
        }
        writerActive = true;
    }

    public synchronized void unlockWrite() {
        if (!writerActive) {
            throw new IllegalMonitorStateException("no active writer");
        }
        writerActive = false;
        notifyAll();
    }

    public synchronized int activeReaders() {
        return activeReaders;
    }

    public synchronized boolean isWriteLocked() {
        return writerActive;
    }
}
