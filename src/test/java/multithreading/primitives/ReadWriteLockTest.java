package multithreading.primitives;

import org.junit.Test;

import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

import static multithreading.ConcurrencyTestKit.awaitBlocked;
import static multithreading.ConcurrencyTestKit.joinOrFail;
import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.startThread;
import static multithreading.ConcurrencyTestKit.ThrowingRunnable;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ReadWriteLockTest {

    @Test(timeout = 5_000)
    public void lockRead_manyReaders_holdLockSimultaneously() throws Exception {
        ReadWriteLock rw = new ReadWriteLock();
        CyclicBarrier allInside = new CyclicBarrier(3); // only passes if all 3 hold the read lock at once
        ThrowingRunnable reader = () -> {
            rw.lockRead();
            try {
                allInside.await();
            } finally {
                rw.unlockRead();
            }
        };
        runConcurrently(reader, reader, reader);
        assertEquals(0, rw.activeReaders());
    }

    @Test(timeout = 5_000)
    public void lockWrite_whileReaderActive_blocksUntilReaderLeaves() throws Exception {
        ReadWriteLock rw = new ReadWriteLock();
        rw.lockRead();
        AtomicBoolean wrote = new AtomicBoolean();
        Thread writer = startThread(() -> { rw.lockWrite(); wrote.set(true); rw.unlockWrite(); });
        awaitBlocked(writer);
        assertFalse(wrote.get());
        rw.unlockRead();
        joinOrFail(writer);
        assertTrue(wrote.get());
    }

    @Test(timeout = 5_000)
    public void lockRead_whileWriterActive_blocks() throws Exception {
        ReadWriteLock rw = new ReadWriteLock();
        rw.lockWrite();
        Thread reader = startThread(() -> { rw.lockRead(); rw.unlockRead(); });
        awaitBlocked(reader);
        rw.unlockWrite();
        joinOrFail(reader);
    }

    @Test(timeout = 5_000)
    public void lockRead_whileWriterWaiting_blocksNewReaders_writerPreference() throws Exception {
        ReadWriteLock rw = new ReadWriteLock();
        rw.lockRead();                                                // existing reader
        Thread writer = startThread(() -> { rw.lockWrite(); rw.unlockWrite(); });
        awaitBlocked(writer);                                         // writer is now waiting
        Thread lateReader = startThread(() -> { rw.lockRead(); rw.unlockRead(); });
        awaitBlocked(lateReader);                                     // new reader must queue behind writer
        assertEquals(1, rw.activeReaders());

        rw.unlockRead();
        joinOrFail(writer);
        joinOrFail(lateReader);
    }

    @Test(timeout = 10_000)
    public void lockWrite_underContention_isExclusive() throws Exception {
        ReadWriteLock rw = new ReadWriteLock();
        AtomicInteger readers = new AtomicInteger();
        AtomicInteger writers = new AtomicInteger();
        AtomicBoolean violated = new AtomicBoolean();
        ThrowingRunnable reader = () -> {
            for (int i = 0; i < 500; i++) {
                rw.lockRead();
                readers.incrementAndGet();
                if (writers.get() != 0) violated.set(true);
                readers.decrementAndGet();
                rw.unlockRead();
            }
        };
        ThrowingRunnable writer = () -> {
            for (int i = 0; i < 500; i++) {
                rw.lockWrite();
                if (writers.incrementAndGet() != 1 || readers.get() != 0) violated.set(true);
                writers.decrementAndGet();
                rw.unlockWrite();
            }
        };
        runConcurrently(reader, reader, reader, writer, writer);
        assertFalse(violated.get());
    }

    @Test(expected = IllegalMonitorStateException.class)
    public void unlockWrite_withoutLock_throws() {
        new ReadWriteLock().unlockWrite();
    }

    @Test(expected = IllegalMonitorStateException.class)
    public void unlockRead_withoutLock_throws() {
        new ReadWriteLock().unlockRead();
    }
}
