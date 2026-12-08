package multithreading.basics;

import multithreading.basics.Deadlock.Account;
import org.junit.Test;

import java.util.concurrent.CyclicBarrier;

import static multithreading.ConcurrencyTestKit.awaitTrue;
import static multithreading.ConcurrencyTestKit.joinOrFail;
import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.startThread;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class DeadlockTest {

    @Test(timeout = 10_000)
    public void transferNaive_opposingTransfersForcedToInterleave_deadlocks() throws Exception {
        Account a = new Account(1, 100);
        Account b = new Account(2, 100);
        CyclicBarrier bothHoldFirstLock = new CyclicBarrier(2);
        Runnable rendezvous = () -> {
            try {
                bothHoldFirstLock.await();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        };

        Thread t1 = startThread(() -> Deadlock.transferNaive(a, b, 10, rendezvous));
        Thread t2 = startThread(() -> Deadlock.transferNaive(b, a, 10, rendezvous));

        awaitTrue("JVM never reported a deadlock", () -> Deadlock.findDeadlockedThreadIds().length >= 2);

        t1.interrupt(); // recover: lockInterruptibly lets us break the cycle
        t2.interrupt();
        joinOrFail(t1);
        joinOrFail(t2);
    }

    @Test(timeout = 10_000)
    public void transferOrdered_manyOpposingTransfers_completesAndConservesMoney() throws Exception {
        Account a = new Account(1, 1_000);
        Account b = new Account(2, 1_000);
        runConcurrently(
                () -> { for (int i = 0; i < 10_000; i++) Deadlock.transferOrdered(a, b, 1); },
                () -> { for (int i = 0; i < 10_000; i++) Deadlock.transferOrdered(b, a, 1); });
        assertEquals(2_000, a.balance() + b.balance());
        assertEquals(1_000, a.balance());
    }

    @Test(timeout = 10_000)
    public void transferTryLock_manyOpposingTransfers_completesAndConservesMoney() throws Exception {
        Account a = new Account(1, 1_000);
        Account b = new Account(2, 1_000);
        runConcurrently(
                () -> { for (int i = 0; i < 2_000; i++) assertTrue(Deadlock.transferTryLock(a, b, 1, 1_000)); },
                () -> { for (int i = 0; i < 2_000; i++) assertTrue(Deadlock.transferTryLock(b, a, 1, 1_000)); });
        assertEquals(2_000, a.balance() + b.balance());
    }

    @Test(timeout = 5_000)
    public void transferTryLock_otherLockHeldPastTimeout_returnsFalse() throws Exception {
        Account a = new Account(1, 100);
        Account b = new Account(2, 100);
        b.lock.lock();
        try {
            boolean moved = runOnOtherThread(() -> Deadlock.transferTryLock(a, b, 10, 50));
            assertEquals(false, moved);
            assertEquals(100, a.balance());
        } finally {
            b.lock.unlock();
        }
    }

    private static boolean runOnOtherThread(java.util.concurrent.Callable<Boolean> c) throws Exception {
        java.util.concurrent.FutureTask<Boolean> f = new java.util.concurrent.FutureTask<>(c);
        new Thread(f).start();
        return f.get();
    }
}
