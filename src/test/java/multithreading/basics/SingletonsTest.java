package multithreading.basics;

import org.junit.Test;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.times;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

public class SingletonsTest {

    @Test(timeout = 5_000)
    public void eager_getInstance_returnsSameInstanceToAllThreads() throws Exception {
        assertSingleInstance(Singletons.Eager::getInstance);
    }

    @Test(timeout = 5_000)
    public void doubleChecked_getInstance_constructsOnceUnderContention() throws Exception {
        assertSingleInstance(Singletons.DoubleChecked::getInstance);
        assertEquals(1, Singletons.DoubleChecked.CONSTRUCTIONS.get());
    }

    @Test(timeout = 5_000)
    public void holder_getInstance_constructsOnceUnderContention() throws Exception {
        assertSingleInstance(Singletons.Holder::getInstance);
        assertEquals(1, Singletons.Holder.CONSTRUCTIONS.get());
    }

    @Test
    public void enumSingleton_isSingleConstant() {
        assertSame(Singletons.EnumSingleton.INSTANCE, Singletons.EnumSingleton.valueOf("INSTANCE"));
    }

    private static void assertSingleInstance(Supplier<Object> getInstance) throws Exception {
        Set<Object> seen = ConcurrentHashMap.newKeySet();
        runConcurrently(times(32, () -> seen.add(getInstance.get())));
        assertEquals(1, seen.size());
    }
}
