package multithreading.design;

import org.junit.Test;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

public class AsyncToSyncTest {

    @Test(timeout = 5_000)
    public void executeAndWait_returnsOnlyAfterCallbackRan() throws Exception {
        AtomicBoolean ran = new AtomicBoolean();
        AsyncToSync.executeAndWait(AsyncToSync.delayed(100), () -> ran.set(true));
        assertTrue(ran.get());
    }

    @Test(timeout = 5_000)
    public void executeAndWait_callbackRunsOnExecutorThread() throws Exception {
        AtomicReference<Thread> ranOn = new AtomicReference<>();
        AsyncToSync.executeAndWait(AsyncToSync.delayed(10), () -> ranOn.set(Thread.currentThread()));
        assertNotEquals(Thread.currentThread(), ranOn.get());
    }

    @Test(timeout = 5_000)
    public void executeAndWait_callbackFinishesBeforeWeWait_doesNotHang() throws Exception {
        // An executor that runs the callback synchronously: the "lost notify" trap for wait/notify.
        AtomicBoolean ran = new AtomicBoolean();
        AsyncToSync.executeAndWait(Runnable::run, () -> ran.set(true));
        assertTrue(ran.get());
    }

    @Test(timeout = 5_000)
    public void delayed_isActuallyAsync_returnsBeforeCallback() throws Exception {
        AtomicBoolean ran = new AtomicBoolean();
        AsyncToSync.delayed(200).execute(() -> ran.set(true));
        assertTrue("async executor should return immediately", !ran.get());
    }
}
