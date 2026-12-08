package multithreading.producerconsumer;

import org.junit.Test;

import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.junit.Assert.assertEquals;

public class PoisonPillPipelineTest {

    @Test(timeout = 10_000)
    public void run_manyProducersAndConsumers_handlesEveryItemOnceAndTerminates() throws Exception {
        List<List<Integer>> sources = List.of(range(0, 1_000), range(1_000, 2_000), range(2_000, 3_000));
        Set<Integer> seen = ConcurrentHashMap.newKeySet();
        AtomicInteger handled = new AtomicInteger();

        PoisonPillPipeline.run(sources, 4, 5, item -> {
            seen.add(item);
            handled.incrementAndGet();
        });

        assertEquals(3_000, handled.get());   // no duplicates...
        assertEquals(3_000, seen.size());     // ...and nothing lost
    }

    @Test(timeout = 5_000)
    public void run_noItems_consumersStillTerminate() throws Exception {
        AtomicInteger handled = new AtomicInteger();
        PoisonPillPipeline.run(List.of(List.<Integer>of()), 3, 1, i -> handled.incrementAndGet());
        assertEquals(0, handled.get());
    }

    @Test(timeout = 5_000, expected = IllegalStateException.class)
    public void run_handlerThrows_failureIsReported() throws Exception {
        PoisonPillPipeline.run(List.of(List.of(1)), 1, 1, i -> {
            throw new RuntimeException("bad item");
        });
    }

    private static List<Integer> range(int from, int to) {
        return IntStream.range(from, to).boxed().collect(Collectors.toList());
    }
}
