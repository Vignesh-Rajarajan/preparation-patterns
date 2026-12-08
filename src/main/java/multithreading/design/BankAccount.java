package multithreading.design;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * PROBLEM   : A thread-safe account where withdraw() BLOCKS until the balance is high enough.
 * PATTERN   : Lock recipe with one Condition ("funds changed").
 * STATE     : balance
 * GUARD     : withdraw waits while balance < amount
 * SIGNAL    : deposit calls signalAll. Waiters want different amounts, so signal() could wake one
 *             that still cannot proceed while another that could stays asleep.
 * PITFALL   : Checking the balance outside the lock (check-then-act race).
 * FOLLOW-UP : Transfers between accounts bring back the multi-lock deadlock. See basics.Deadlock.
 */
public class BankAccount {

    private final ReentrantLock lock = new ReentrantLock();
    private final Condition fundsChanged = lock.newCondition();
    private long balance;

    public BankAccount(long openingBalance) {
        this.balance = openingBalance;
    }

    public void deposit(long amount) {
        requirePositive(amount);
        lock.lock();
        try {
            balance += amount;
            fundsChanged.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public void withdraw(long amount) throws InterruptedException {
        requirePositive(amount);
        lock.lockInterruptibly();
        try {
            while (balance < amount) {
                fundsChanged.await();
            }
            balance -= amount;
        } finally {
            lock.unlock();
        }
    }

    public boolean tryWithdraw(long amount, long timeout, TimeUnit unit) throws InterruptedException {
        requirePositive(amount);
        long nanos = unit.toNanos(timeout);
        lock.lockInterruptibly();
        try {
            while (balance < amount) {
                if (nanos <= 0) {
                    return false;
                }
                nanos = fundsChanged.awaitNanos(nanos);
            }
            balance -= amount;
            return true;
        } finally {
            lock.unlock();
        }
    }

    public long balance() {
        lock.lock();
        try {
            return balance;
        } finally {
            lock.unlock();
        }
    }

    private static void requirePositive(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("amount must be > 0");
        }
    }
}
