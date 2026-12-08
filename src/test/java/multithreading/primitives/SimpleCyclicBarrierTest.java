package multithreading.primitives;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import static multithreading.ConcurrencyTestKit.awaitBlocked;
import static multithreading.ConcurrencyTestKit.joinOrFail;
import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.startThread;
import static multithreading.ConcurrencyTestKit.times;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class SimpleCyclicBarrierTest {

    @Test(timeout = 5_000)
    public void await_beforeAllArrive_blocks() throws Exception {
        SimpleCyclicBarrier barrier = new SimpleCyclicBarrier(2);
        Thread first = startThread(barrier::await);
        awaitBlocked(first);
        barrier.await();
        joinOrFail(first);
    }

    @Test(timeout = 5_000)
    public void await_returnsDistinctArrivalIndexes() throws Exception {
        SimpleCyclicBarrier barrier = new SimpleCyclicBarrier(4);
        Set<Integer> indexes = ConcurrentHashMap.newKeySet();
        runConcurrently(times(4, () -> indexes.add(barrier.await())));
        assertEquals(Set.of(0, 1, 2, 3), indexes);
    }

    @Test(timeout = 10_000)
    public void await_reusedAcrossRounds_nobodyRunsAhead() throws Exception {
        int parties = 4;
        int rounds = 200;
        SimpleCyclicBarrier barrier = new SimpleCyclicBarrier(parties);
        AtomicInteger[] arrivedInRound = new AtomicInteger[rounds];
        for (int r = 0; r < rounds; r++) {
            arrivedInRound[r] = new AtomicInteger();
        }
        List<String> violations = Collections.synchronizedList(new ArrayList<>());
        runConcurrently(times(parties, () -> {
            for (int r = 0; r < rounds; r++) {
                arrivedInRound[r].incrementAndGet();
                barrier.await();
                // After the barrier, EVERY party must have arrived for this round.
                if (arrivedInRound[r].get() != parties) {
                    violations.add("round " + r);
                }
            }
        }));
        assertTrue(violations.toString(), violations.isEmpty());
    }
}
