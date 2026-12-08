package multithreading.basics;

import java.lang.management.ManagementFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/**
 * PROBLEM   : Transfer money between two accounts, each guarded by its own lock.
 * PATTERN   : Avoid deadlock when you must hold more than one lock.
 * STATE     : each account's balance, guarded by that account's lock
 * GUARD     : hold both locks before moving money
 * SIGNAL    : none
 * PITFALL   : Thread 1 runs transfer(A,B) and thread 2 runs transfer(B,A). Each takes its first
 *             lock and waits forever for the second. All 4 Coffman conditions hold: mutual
 *             exclusion, hold-and-wait, no preemption, circular wait.
 * FIX       : Break circular wait with a GLOBAL LOCK ORDER (lock the lower id first), or break
 *             hold-and-wait with tryLock + timeout + back off and retry.
 * FOLLOW-UP : Detect deadlocks in production with ThreadMXBean.findDeadlockedThreads() or a
 *             thread dump (jstack). tryLock can livelock, so add random jitter to the backoff.
 */
public final class Deadlock {

    private Deadlock() {
    }

    public static final class Account {
        final int id;
        final ReentrantLock lock = new ReentrantLock();
        private long balance;

        public Account(int id, long balance) {
            this.id = id;
            this.balance = balance;
        }

        public long balance() {
            lock.lock();
            try {
                return balance;
            } finally {
                lock.unlock();
            }
        }
    }

    /**
     * BROKEN: locks in argument order. {@code betweenLocks} runs while only the first lock is held;
     * tests use it to force the deadly interleaving. lockInterruptibly lets us recover in tests.
     */
    public static void transferNaive(Account from, Account to, long amount, Runnable betweenLocks)
            throws InterruptedException {
        from.lock.lockInterruptibly();
        try {
            betweenLocks.run();
            to.lock.lockInterruptibly();
            try {
                move(from, to, amount);
            } finally {
                to.lock.unlock();
            }
        } finally {
            from.lock.unlock();
        }
    }

    /** FIX 1: everyone takes locks in the same global order (by id), so a cycle cannot form. */
    public static void transferOrdered(Account from, Account to, long amount) {
        Account first = from.id < to.id ? from : to;
        Account second = first == from ? to : from;
        first.lock.lock();
        try {
            second.lock.lock();
            try {
                move(from, to, amount);
            } finally {
                second.lock.unlock();
            }
        } finally {
            first.lock.unlock();
        }
    }

    /** FIX 2: never wait forever while holding a lock. Returns false if both locks were not taken in time. */
    public static boolean transferTryLock(Account from, Account to, long amount, long timeoutMs)
            throws InterruptedException {
        long deadline = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(timeoutMs);
        while (System.nanoTime() < deadline) {
            if (from.lock.tryLock()) {
                try {
                    if (to.lock.tryLock()) {
                        try {
                            move(from, to, amount);
                            return true;
                        } finally {
                            to.lock.unlock();
                        }
                    }
                } finally {
                    from.lock.unlock();
                }
            }
            Thread.sleep(0, (int) (Math.random() * 1000)); // jitter: avoids livelock
        }
        return false;
    }

    /** Ids of threads that are deadlocked on monitors or java.util.concurrent locks. */
    public static long[] findDeadlockedThreadIds() {
        long[] ids = ManagementFactory.getThreadMXBean().findDeadlockedThreads();
        return ids == null ? new long[0] : ids;
    }

    private static void move(Account from, Account to, long amount) {
        from.balance -= amount;
        to.balance += amount;
    }
}
