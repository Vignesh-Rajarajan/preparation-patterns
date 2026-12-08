package multithreading.design;

import org.junit.Test;

import java.util.concurrent.atomic.AtomicLong;

import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.times;
import static org.junit.Assert.assertEquals;

public class HitCounterTest {

    private final AtomicLong now = new AtomicLong();

    @Test
    public void getHits_countsOnlyHitsInsideWindow() {
        HitCounter counter = new HitCounter(300, now::get);
        now.set(1);   counter.hit();
        now.set(2);   counter.hit();
        now.set(3);   counter.hit();
        now.set(4);   assertEquals(3, counter.getHits());
        now.set(300); counter.hit();
        assertEquals(4, counter.getHits());
        now.set(301); assertEquals(3, counter.getHits());   // hit at t=1 expired
    }

    @Test
    public void hit_reusesStaleBucket_afterWrapAround() {
        HitCounter counter = new HitCounter(5, now::get);
        now.set(2); counter.hit(); counter.hit();
        now.set(7); counter.hit();                          // same slot as t=2, must reset
        assertEquals(1, counter.getHits());
    }

    @Test
    public void getHits_afterLongSilence_isZero() {
        HitCounter counter = new HitCounter(10, now::get);
        now.set(1); counter.hit();
        now.set(1_000);
        assertEquals(0, counter.getHits());
    }

    @Test(timeout = 5_000)
    public void hit_concurrentCallers_noLostUpdates() throws Exception {
        HitCounter counter = new HitCounter(60, now::get);
        now.set(42);
        runConcurrently(times(8, () -> { for (int i = 0; i < 1_000; i++) counter.hit(); }));
        assertEquals(8_000, counter.getHits());
    }
}
