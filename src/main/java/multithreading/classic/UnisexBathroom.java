package multithreading.classic;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * PROBLEM   : One bathroom. Men and women may not be inside at the same time, and at most
 *             {@code capacity} people may be inside at once.
 * PATTERN   : Monitor recipe with a COMPOUND guard. Do NOT hold the lock while using the resource.
 * STATE     : inUseBy (null, MALE or FEMALE), occupants
 * GUARD     : wait while (someone of the other gender is inside) or (occupants == capacity)
 * SIGNAL    : signalAll on exit (both genders may be waiting, for different reasons)
 * PITFALL   : Holding the lock during use() serializes everyone. Blocking on a separate semaphore
 *             while holding the lock stalls exits. One compound guard avoids both.
 * FOLLOW-UP : Starvation. A steady stream of men starves the women. Fix: once someone of the other
 *             gender is waiting, stop admitting your own gender (turn-taking, like writer preference).
 */
public class UnisexBathroom {

    public enum Gender { MALE, FEMALE }

    private final int capacity;
    private final ReentrantLock lock = new ReentrantLock(true);
    private final Condition changed = lock.newCondition();
    private Gender inUseBy;
    private int occupants;

    public UnisexBathroom(int capacity) {
        this.capacity = capacity;
    }

    public void useBathroom(Gender gender, Runnable use) throws InterruptedException {
        enter(gender);
        try {
            use.run();               // runs WITHOUT the lock
        } finally {
            exit();
        }
    }

    private void enter(Gender gender) throws InterruptedException {
        lock.lock();
        try {
            while ((inUseBy != null && inUseBy != gender) || occupants == capacity) {
                changed.await();
            }
            inUseBy = gender;
            occupants++;
        } finally {
            lock.unlock();
        }
    }

    private void exit() {
        lock.lock();
        try {
            if (--occupants == 0) {
                inUseBy = null;
            }
            changed.signalAll();
        } finally {
            lock.unlock();
        }
    }
}
