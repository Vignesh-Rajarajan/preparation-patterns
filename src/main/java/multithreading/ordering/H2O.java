package multithreading.ordering;

import java.util.concurrent.Semaphore;

/**
 * PROBLEM   : LeetCode 1117. Hydrogen and oxygen threads arrive in any order. Release them so
 *             every group of 3 printed is exactly 2 H + 1 O.
 * PATTERN   : Counting semaphores as QUOTAS. "H permits" cap H per molecule at 2; oxygen waits
 *             for 2 "H done" permits, then refills the H quota.
 * STATE     : hSlots(2), hDone(0)
 * GUARD     : H waits for an hSlot; O waits for 2 hDone
 * SIGNAL    : H releases hDone; O releases 2 hSlots
 * FOLLOW-UP : A CyclicBarrier(3) + Semaphore(2) for H + Semaphore(1) for O is the textbook version
 *             and handles "bond() must run with all three present".
 */
public class H2O {

    private final Semaphore hSlots = new Semaphore(2);
    private final Semaphore hDone = new Semaphore(0);

    public void hydrogen(Runnable releaseHydrogen) throws InterruptedException {
        hSlots.acquire();
        releaseHydrogen.run();
        hDone.release();
    }

    public void oxygen(Runnable releaseOxygen) throws InterruptedException {
        hDone.acquire(2);
        releaseOxygen.run();
        hSlots.release(2);
    }
}
