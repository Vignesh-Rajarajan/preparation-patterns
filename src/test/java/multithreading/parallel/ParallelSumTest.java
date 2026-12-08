package multithreading.parallel;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ParallelSumTest {

    @Test(timeout = 10_000)
    public void sum_largeRangeManyThreads_matchesFormula() throws Exception {
        long n = 10_000_000L;
        assertEquals(n * (n + 1) / 2, ParallelSum.sum(1, n, 8));
    }

    @Test(timeout = 5_000)
    public void sum_moreThreadsThanElements_stillCorrect() throws Exception {
        assertEquals(6, ParallelSum.sum(1, 3, 16));
    }

    @Test(timeout = 5_000)
    public void sum_emptyRange_isZero() throws Exception {
        assertEquals(0, ParallelSum.sum(5, 4, 4));
    }

    @Test(timeout = 5_000)
    public void sumWithParallelStream_matchesThreadedVersion() throws Exception {
        assertEquals(ParallelSum.sum(-500, 1_000_000, 4), ParallelSum.sumWithParallelStream(-500, 1_000_000));
    }
}
