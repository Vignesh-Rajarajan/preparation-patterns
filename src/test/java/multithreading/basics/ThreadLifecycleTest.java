package multithreading.basics;

import org.junit.Test;

import java.util.concurrent.CountDownLatch;

import static multithreading.ConcurrencyTestKit.awaitBlocked;
import static multithreading.ConcurrencyTestKit.joinOrFail;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

public class ThreadLifecycleTest {

    @Test(timeout = 5_000)
    public void start_runsBodyOnNewThread() throws Exception {
        assertEquals("worker", ThreadLifecycle.nameOfThreadThatRan(true));
    }

    @Test(timeout = 5_000)
    public void run_runsBodyOnCallerThread() throws Exception {
        String caller = Thread.currentThread().getName();
        assertEquals(caller, ThreadLifecycle.nameOfThreadThatRan(false));
        assertNotEquals("worker", caller);
    }

    @Test(timeout = 5_000)
    public void interrupt_sleepingThread_wakesAndRestoresFlag() throws Exception {
        ThreadLifecycle.InterruptibleSleeper sleeper = new ThreadLifecycle.InterruptibleSleeper();
        Thread t = new Thread(sleeper);
        t.start();
        sleeper.awaitStarted();
        awaitBlocked(t);

        t.interrupt();
        joinOrFail(t);

        assertTrue(sleeper.sawInterrupt());
        assertTrue(sleeper.flagRestored());
    }

    @Test(timeout = 5_000)
    public void states_followLifecycle_newWaitingTerminated() throws Exception {
        CountDownLatch release = new CountDownLatch(1);
        Thread t = new Thread(() -> {
            try {
                release.await();
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
        });
        assertEquals(Thread.State.NEW, t.getState());
        t.start();
        awaitBlocked(t);
        assertEquals(Thread.State.WAITING, t.getState());
        release.countDown();
        joinOrFail(t);
        assertEquals(Thread.State.TERMINATED, t.getState());
    }

    @Test(timeout = 5_000)
    public void blockedState_meansWaitingToEnterSynchronized() throws Exception {
        Object monitor = new Object();
        Thread t;
        synchronized (monitor) {
            t = new Thread(() -> {
                synchronized (monitor) {
                    // entered after the main thread let go
                }
            });
            t.start();
            awaitBlocked(t);
            assertEquals(Thread.State.BLOCKED, t.getState());
        }
        joinOrFail(t);
    }

    @Test
    public void newDaemon_isDaemonAndNotStarted() {
        Thread t = ThreadLifecycle.newDaemon(() -> { });
        assertTrue(t.isDaemon());
        assertEquals(Thread.State.NEW, t.getState());
    }
}
