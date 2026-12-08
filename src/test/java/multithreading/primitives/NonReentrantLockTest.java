package multithreading.primitives;

import org.junit.Test;

import java.util.concurrent.atomic.AtomicBoolean;

import static multithreading.ConcurrencyTestKit.awaitBlocked;
import static multithreading.ConcurrencyTestKit.joinOrFail;
import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.startThread;
import static multithreading.ConcurrencyTestKit.times;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class NonReentrantLockTest {

    @Test(timeout = 5_000)
    public void lock_thenUnlock_releases() throws Exception {
        NonReentrantLock lock = new NonReentrantLock();
        lock.lock();
        assertTrue(lock.isLocked());
        lock.unlock();
        assertFalse(lock.isLocked());
    }

    @Test(timeout = 5_000)
    public void lock_heldByOther_blocksUntilUnlocked() throws Exception {
        NonReentrantLock lock = new NonReentrantLock();
        lock.lock();
        AtomicBoolean acquired = new AtomicBoolean();
        Thread other = startThread(() -> { lock.lock(); acquired.set(true); });
        awaitBlocked(other);
        assertFalse(acquired.get());
        lock.unlock();
        joinOrFail(other);
        assertTrue(acquired.get());
    }

    @Test(timeout = 5_000)
    public void lock_twiceBySameThread_selfDeadlocks() throws Exception {
        NonReentrantLock lock = new NonReentrantLock();
        Thread t = startThread(() -> { lock.lock(); lock.lock(); });
        awaitBlocked(t);          // stuck on its own lock: the defining non-reentrant behaviour
        t.interrupt();
        joinOrFail(t);
    }

    @Test(expected = IllegalMonitorStateException.class)
    public void unlock_byNonOwner_throws() {
        new NonReentrantLock().unlock();
    }

    @Test(timeout = 10_000)
    public void lock_underContention_providesMutualExclusion() throws Exception {
        NonReentrantLock lock = new NonReentrantLock();
        int[] counter = {0};
        runConcurrently(times(8, () -> {
            for (int i = 0; i < 2_000; i++) {
                lock.lock();
                try {
                    counter[0]++;
                } finally {
                    lock.unlock();
                }
            }
        }));
        assertEquals(16_000, counter[0]);
    }
}
