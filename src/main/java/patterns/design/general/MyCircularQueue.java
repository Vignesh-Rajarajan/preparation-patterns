package patterns.design.general;

/**
 * Problem: Design a circular queue with a fixed capacity k.
 *
 * Approach 1: Brute Force - Shift-Based Array Queue (not implemented here)
 * Algorithm:
 *  - Keep a plain array of capacity k and a size counter.
 *  - enQueue: fail if full, else write at arr[size++].
 *  - deQueue: fail if empty, else shift every element left by one and size--.
 *  - Front/Rear read arr[0] / arr[size - 1].
 * Time: deQueue O(k), others O(1), Space: O(k)
 * Why not enough: shifting on every dequeue is O(k).
 *
 * Approach 2: Fixed Array with Head Index and Count
 * Algorithm:
 *  - Use array arr of size length with headIndex and count of stored elements.
 *  - enQueue(value): fail if count == length; write at (headIndex + count) % length and count++.
 *  - deQueue(): fail if empty; headIndex = (headIndex + 1) % length and count--.
 *  - Front() returns arr[headIndex]; Rear() returns arr[(headIndex + count - 1) % length] (or -1 when empty).
 *  - isEmpty() checks count <= 0 and isFull() checks count == length.
 * Time: O(1) per operation, Space: O(k)
 *
 * Follow-ups / Watch out:
 *  - Distinguish full from empty - keep a count (or waste one slot) since head == tail is ambiguous.
 *  - Rear when head wraps: (head + count - 1) % length.
 *  - Return -1 for Front/Rear on an empty queue.
 *  - Thread-safe version: ring buffer with lock or lock-free CAS for producer/consumer.
 */
public class MyCircularQueue {

    int[] arr;
    int headIndex = 0;

    int length;
    int count;

    public MyCircularQueue(int k) {

        this.arr = new int[k];
        this.length = k;
        this.count = 0;
    }

    public boolean enQueue(int value) {
        if (count == length) return false;

        int index = (headIndex + count) % length;
        arr[index] = value;

        count++;
        return true;
    }

    public boolean deQueue() {
        if (count == 0) return false;

        headIndex = (headIndex + 1) % length;
        count -= 1;
        return true;
    }

    public int Front() {
        if (count == 0) return -1;
        return arr[headIndex];
    }

    public int Rear() {
        if (count == 0) return -1;

        int tailIndex = (headIndex + count - 1) % length;
        return arr[tailIndex];

    }

    public boolean isEmpty() {
        return count <= 0;
    }

    public boolean isFull() {
        return count == length;
    }


}