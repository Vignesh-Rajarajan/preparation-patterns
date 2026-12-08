package multithreading.ordering;

import java.util.concurrent.Semaphore;

/**
 * PROBLEM   : LeetCode 1114. Three threads call first(), second() and third() in any order.
 *             Output must be "first second third".
 * PATTERN   : Semaphore baton. "Acquire MY gate, do work, release the NEXT gate."
 * STATE     : one gate per step after the first, each starting with 0 permits
 * GUARD     : second waits on secondGate; third waits on thirdGate
 * SIGNAL    : first releases secondGate; second releases thirdGate
 * PITFALL   : Starting a gate with 1 permit, or releasing the wrong gate. A semaphore has no owner,
 *             so ANY thread may release it. That is exactly what makes the baton pass work.
 * FOLLOW-UP : CountDownLatch(1) per step also works (one-shot). Use a Semaphore when the pattern repeats.
 */
public class PrintInOrder {

    private final Semaphore secondGate = new Semaphore(0);
    private final Semaphore thirdGate = new Semaphore(0);

    public void first(Runnable printFirst) {
        printFirst.run();
        secondGate.release();
    }

    public void second(Runnable printSecond) throws InterruptedException {
        secondGate.acquire();
        printSecond.run();
        thirdGate.release();
    }

    public void third(Runnable printThird) throws InterruptedException {
        thirdGate.acquire();
        printThird.run();
    }
}
