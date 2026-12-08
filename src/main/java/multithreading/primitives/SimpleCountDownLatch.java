package multithreading.primitives;

/**
 * PROBLEM   : Let one or more threads wait until N events have happened. Used once.
 * PATTERN   : Monitor recipe. STATE = count; GUARD = count > 0; SIGNAL = notifyAll when it hits 0.
 * FOLLOW-UP : Latch vs barrier. A latch is ONE-SHOT, and the threads that count down do not wait.
 *             A CyclicBarrier is REUSABLE, and every party waits for the others.
 */
public class SimpleCountDownLatch {

    private int count;

    public SimpleCountDownLatch(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("count < 0");
        }
        this.count = count;
    }

    public synchronized void await() throws InterruptedException {
        while (count > 0) {
            wait();
        }
    }

    public synchronized void countDown() {
        if (count > 0 && --count == 0) {
            notifyAll();
        }
    }

    public synchronized int getCount() {
        return count;
    }
}
