package multithreading.ordering;

import org.junit.Test;

import static multithreading.ConcurrencyTestKit.awaitBlocked;
import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.startThread;
import static org.junit.Assert.assertEquals;

public class FooBarTest {

    @Test(timeout = 5_000)
    public void fooAndBar_concurrently_alternateStartingWithFoo() throws Exception {
        FooBar fb = new FooBar(500);
        StringBuffer out = new StringBuffer(); // StringBuffer is synchronized
        runConcurrently(() -> fb.bar(() -> out.append("bar")), () -> fb.foo(() -> out.append("foo")));
        assertEquals("foobar".repeat(500), out.toString());
    }

    @Test(timeout = 5_000)
    public void bar_alone_blocksUntilFooRuns() throws Exception {
        FooBar fb = new FooBar(1);
        StringBuffer out = new StringBuffer();
        Thread bar = startThread(() -> fb.bar(() -> out.append("bar")));
        awaitBlocked(bar);
        assertEquals("", out.toString());
        fb.foo(() -> out.append("foo"));
        bar.join();
        assertEquals("foobar", out.toString());
    }
}
