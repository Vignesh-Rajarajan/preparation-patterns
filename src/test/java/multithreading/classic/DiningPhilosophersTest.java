package multithreading.classic;

import multithreading.classic.DiningPhilosophers.Strategy;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

import static multithreading.ConcurrencyTestKit.ThrowingRunnable;
import static multithreading.ConcurrencyTestKit.runConcurrently;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

public class DiningPhilosophersTest {

    @Test(timeout = 10_000)
    public void limitDiners_fivePhilosophersEatRepeatedly_noDeadlockNoSharedFork() throws Exception {
        assertEveryoneEatsSafely(Strategy.LIMIT_DINERS);
    }

    @Test(timeout = 10_000)
    public void ordered_fivePhilosophersEatRepeatedly_noDeadlockNoSharedFork() throws Exception {
        assertEveryoneEatsSafely(Strategy.ORDERED);
    }

    private static void assertEveryoneEatsSafely(Strategy strategy) throws Exception {
        DiningPhilosophers table = new DiningPhilosophers(strategy);
        int meals = 300;
        AtomicIntegerArray forkHolder = new AtomicIntegerArray(new int[]{-1, -1, -1, -1, -1});
        AtomicBoolean conflict = new AtomicBoolean();
        AtomicInteger eaten = new AtomicInteger();

        List<ThrowingRunnable> philosophers = new ArrayList<>();
        for (int p = 0; p < 5; p++) {
            final int id = p;
            final int left = id;
            final int right = (id + 1) % 5;
            philosophers.add(() -> {
                for (int m = 0; m < meals; m++) {
                    table.wantsToEat(id,
                            () -> take(forkHolder, left, id, conflict),
                            () -> take(forkHolder, right, id, conflict),
                            eaten::incrementAndGet,
                            () -> forkHolder.set(left, -1),
                            () -> forkHolder.set(right, -1));
                }
            });
        }
        runConcurrently(philosophers);

        assertFalse("two philosophers held the same fork", conflict.get());
        assertEquals(5 * meals, eaten.get());
    }

    private static void take(AtomicIntegerArray holder, int fork, int who, AtomicBoolean conflict) {
        if (!holder.compareAndSet(fork, -1, who)) {
            conflict.set(true);
        }
    }
}
