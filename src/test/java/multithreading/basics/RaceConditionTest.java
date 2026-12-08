package multithreading.basics;

import multithreading.basics.RaceCondition.AtomicCounter;
import multithreading.basics.RaceCondition.Counter;
import multithreading.basics.RaceCondition.LongAdderCounter;
import multithreading.basics.RaceCondition.SynchronizedCounter;
import multithreading.basics.RaceCondition.UnsafeCounter;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class RaceConditionTest {

    private static final int THREADS = 8;
    private static final int PER_THREAD = 50_000;
    private static final long EXPECTED = (long) THREADS * PER_THREAD;

    @Test(timeout = 10_000)
    public void unsafeCounter_concurrentIncrements_neverExceedsExpected() throws Exception {
        // Lost updates make it <= expected. It is usually less, but that is not guaranteed, so we do not assert '<'.
        assertTrue(RaceCondition.incrementConcurrently(new UnsafeCounter(), THREADS, PER_THREAD) <= EXPECTED);
    }

    @Test(timeout = 10_000)
    public void synchronizedCounter_concurrentIncrements_countsExactly() throws Exception {
        assertExact(new SynchronizedCounter());
    }

    @Test(timeout = 10_000)
    public void atomicCounter_concurrentIncrements_countsExactly() throws Exception {
        assertExact(new AtomicCounter());
    }

    @Test(timeout = 10_000)
    public void longAdderCounter_concurrentIncrements_countsExactly() throws Exception {
        assertExact(new LongAdderCounter());
    }

    private static void assertExact(Counter counter) throws Exception {
        assertEquals(EXPECTED, RaceCondition.incrementConcurrently(counter, THREADS, PER_THREAD));
    }
}
