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

public class SimpleReentrantLockTest {

    @Test(timeout = 5_000)
    public void lock_twiceBySameThread_incrementsHoldCount() throws Exception {
        SimpleReentrantLock lock = new SimpleReentrantLock();
        lock.lock();
        lock.lock();
        assertEquals(2, lock.getHoldCount());
        lock.unlock();
        assertEquals(1, lock.getHoldCount());
        lock.unlock();
        assertEquals(0, lock.getHoldCount());
    }

    @Test(timeout = 5_000)
    public void unlock_onlyAfterAllHoldsReleased_letsOtherThreadIn() throws Exception {
        SimpleReentrantLock lock = new SimpleReentrantLock();
        lock.lock();
        lock.lock();
        AtomicBoolean acquired = new AtomicBoolean();
        Thread other = startThread(() -> { lock.lock(); acquired.set(true); lock.unlock(); });
        awaitBlocked(other);

        lock.unlock();               // still held once
        awaitBlocked(other);
        assertFalse(acquired.get());

        lock.unlock();               // fully released
        joinOrFail(other);
        assertTrue(acquired.get());
    }

    @Test(expected = IllegalMonitorStateException.class)
    public void unlock_byNonOwner_throws() {
        new SimpleReentrantLock().unlock();
    }

    @Test(timeout = 10_000)
    public void lock_underContention_providesMutualExclusion() throws Exception {
        SimpleReentrantLock lock = new SimpleReentrantLock();
        int[] counter = {0};
        runConcurrently(times(8, () -> {
            for (int i = 0; i < 2_000; i++) {
                lock.lock();
                lock.lock();
                try {
                    counter[0]++;
                } finally {
                    lock.unlock();
                    lock.unlock();
                }
            }
        }));
        assertEquals(16_000, counter[0]);
    }
}
