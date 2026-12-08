package multithreading.producerconsumer;

/**
 * PROBLEM   : LeetCode 1188. A fixed-capacity queue where enqueue blocks when full and dequeue
 *             blocks when empty.
 * PATTERN   : Monitor recipe, TWO guards on ONE monitor, with a circular buffer.
 * STATE     : items[], head, tail, size
 * GUARD     : enqueue waits while size == capacity; dequeue waits while size == 0
 * SIGNAL    : notifyAll after every change
 * PITFALL   : notify() with producers AND consumers waiting on the same monitor. A producer can
 *             wake another producer, the signal is lost, and everyone can end up waiting.
 *             Use notifyAll, or use two Conditions (see BoundedBlockingQueueWithConditions).
 */
public class BoundedBlockingQueue<T> {

    private final Object[] items;
    private int head;
    private int tail;
    private int size;

    public BoundedBlockingQueue(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        }
        items = new Object[capacity];
    }

    public synchronized void enqueue(T item) throws InterruptedException {
        while (size == items.length) {
            wait();
        }
        items[tail] = item;
        tail = (tail + 1) % items.length;
        size++;
        notifyAll();
    }

    @SuppressWarnings("unchecked")
    public synchronized T dequeue() throws InterruptedException {
        while (size == 0) {
            wait();
        }
        T item = (T) items[head];
        items[head] = null; // let GC reclaim it
        head = (head + 1) % items.length;
        size--;
        notifyAll();
        return item;
    }

    public synchronized int size() {
        return size;
    }
}
