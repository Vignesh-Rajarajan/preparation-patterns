package multithreading.producerconsumer;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * PROBLEM   : Same as BoundedBlockingQueue, built with explicit Lock + Conditions.
 * PATTERN   : Lock recipe: lock(); try { while (!guard) cond.await(); act; otherCond.signal(); } finally { unlock(); }
 * STATE     : deque, capacity
 * GUARD     : notFull / notEmpty, a SEPARATE wait-set for each kind of waiter
 * SIGNAL    : signal() (not signalAll) is safe here: everyone waiting on a condition waits for
 *             the same thing, so waking one is enough.
 * WHY LOCK  : multiple conditions, timed offer/poll, tryLock, fairness, lockInterruptibly.
 * FOLLOW-UP : ArrayBlockingQueue uses exactly this design. LinkedBlockingQueue uses TWO locks
 *             (putLock and takeLock) so producers and consumers do not contend.
 */
public class BoundedBlockingQueueWithConditions<T> {

    private final int capacity;
    private final Deque<T> items = new ArrayDeque<>();
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public BoundedBlockingQueueWithConditions(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        }
        this.capacity = capacity;
    }

    public void put(T item) throws InterruptedException {
        lock.lockInterruptibly();
        try {
            while (items.size() == capacity) {
                notFull.await();
            }
            items.addLast(item);
            notEmpty.signal();
        } finally {
            lock.unlock();
        }
    }

    public T take() throws InterruptedException {
        lock.lockInterruptibly();
        try {
            while (items.isEmpty()) {
                notEmpty.await();
            }
            T item = items.removeFirst();
            notFull.signal();
            return item;
        } finally {
            lock.unlock();
        }
    }

    /** Timed variant: returns false if no space appeared within the timeout. */
    public boolean offer(T item, long timeout, TimeUnit unit) throws InterruptedException {
        long nanos = unit.toNanos(timeout);
        lock.lockInterruptibly();
        try {
            while (items.size() == capacity) {
                if (nanos <= 0) {
                    return false;
                }
                nanos = notFull.awaitNanos(nanos); // returns the time left
            }
            items.addLast(item);
            notEmpty.signal();
            return true;
        } finally {
            lock.unlock();
        }
    }

    /** Timed variant: returns null if nothing arrived within the timeout. */
    public T poll(long timeout, TimeUnit unit) throws InterruptedException {
        long nanos = unit.toNanos(timeout);
        lock.lockInterruptibly();
        try {
            while (items.isEmpty()) {
                if (nanos <= 0) {
                    return null;
                }
                nanos = notEmpty.awaitNanos(nanos);
            }
            T item = items.removeFirst();
            notFull.signal();
            return item;
        } finally {
            lock.unlock();
        }
    }

    public int size() {
        lock.lock();
        try {
            return items.size();
        } finally {
            lock.unlock();
        }
    }
}
