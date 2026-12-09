package internals.concurrent;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * PROBLEM   : How does java.util.concurrent.ArrayBlockingQueue work?
 * IDEA      : A fixed circular buffer (putIndex/takeIndex wrap around), guarded by one lock
 *             with two conditions.
 * STATE     : items[], putIndex, takeIndex, count
 * GUARD     : put waits while count == items.length. take waits while count == 0.
 * SIGNAL    : put signals notEmpty, take signals notFull. signal() is enough because every
 *             waiter on a condition waits for the same thing.
 * PITFALL   : the old version marked the methods `synchronized` AND took a ReentrantLock. A
 *             thread waiting in await() released the lock but kept the monitor, so nobody
 *             else could get in: a deadlock.
 * FOLLOW-UP : LinkedBlockingQueue uses two locks (put and take) so producers and consumers do
 *             not contend. See multithreading/producerconsumer for the S-G-S walkthrough.
 */
public class ArrayBlockingQueueImpl<E> {

    private final Object[] items;
    private int putIndex, takeIndex, count;

    private final ReentrantLock lock;
    private final Condition notEmpty;
    private final Condition notFull;

    public ArrayBlockingQueueImpl(int capacity) {
        this(capacity, false);
    }

    public ArrayBlockingQueueImpl(int capacity, boolean fair) {
        if (capacity < 1) throw new IllegalArgumentException("capacity must be >= 1");
        items = new Object[capacity];
        lock = new ReentrantLock(fair);
        notEmpty = lock.newCondition();
        notFull = lock.newCondition();
    }

    public void put(E e) throws InterruptedException {
        if (e == null) throw new NullPointerException();
        lock.lockInterruptibly();
        try {
            while (count == items.length) notFull.await();
            enqueue(e);
        } finally {
            lock.unlock();
        }
    }

    /** Returns false if the queue stayed full for the whole timeout. */
    public boolean offer(E e, long timeout, TimeUnit unit) throws InterruptedException {
        if (e == null) throw new NullPointerException();
        long nanos = unit.toNanos(timeout);
        lock.lockInterruptibly();
        try {
            while (count == items.length) {
                if (nanos <= 0) return false;
                nanos = notFull.awaitNanos(nanos);
            }
            enqueue(e);
            return true;
        } finally {
            lock.unlock();
        }
    }

    public E take() throws InterruptedException {
        lock.lockInterruptibly();
        try {
            while (count == 0) notEmpty.await();
            return dequeue();
        } finally {
            lock.unlock();
        }
    }

    /** Returns null if the queue stayed empty for the whole timeout. */
    public E poll(long timeout, TimeUnit unit) throws InterruptedException {
        long nanos = unit.toNanos(timeout);
        lock.lockInterruptibly();
        try {
            while (count == 0) {
                if (nanos <= 0) return null;
                nanos = notEmpty.awaitNanos(nanos);
            }
            return dequeue();
        } finally {
            lock.unlock();
        }
    }

    public int size() {
        lock.lock();
        try {
            return count;
        } finally {
            lock.unlock();
        }
    }

    private void enqueue(E e) {
        items[putIndex] = e;
        putIndex = (putIndex + 1) % items.length;
        count++;
        notEmpty.signal();
    }

    @SuppressWarnings("unchecked")
    private E dequeue() {
        E e = (E) items[takeIndex];
        items[takeIndex] = null;
        takeIndex = (takeIndex + 1) % items.length;
        count--;
        notFull.signal();
        return e;
    }
}
