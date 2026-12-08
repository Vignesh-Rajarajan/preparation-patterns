package multithreading.ordering;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static multithreading.ConcurrencyTestKit.ThrowingRunnable;
import static multithreading.ConcurrencyTestKit.awaitBlocked;
import static multithreading.ConcurrencyTestKit.joinOrFail;
import static multithreading.ConcurrencyTestKit.repeat;
import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.startThread;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class PrintInOrderTest {

    @Test(timeout = 10_000)
    public void allThree_startedInAnyOrder_printFirstSecondThird() throws Exception {
        repeat(200, () -> {
            PrintInOrder p = new PrintInOrder();
            List<String> out = Collections.synchronizedList(new ArrayList<>());
            List<ThrowingRunnable> tasks = new ArrayList<>(Arrays.<ThrowingRunnable>asList(
                    () -> p.third(() -> out.add("third")),
                    () -> p.second(() -> out.add("second")),
                    () -> p.first(() -> out.add("first"))));
            Collections.shuffle(tasks);
            runConcurrently(tasks);
            assertEquals(Arrays.asList("first", "second", "third"), out);
        });
    }

    @Test(timeout = 5_000)
    public void second_beforeFirstRuns_blocksUntilFirst() throws Exception {
        PrintInOrder p = new PrintInOrder();
        List<String> out = Collections.synchronizedList(new ArrayList<>());
        Thread second = startThread(() -> p.second(() -> out.add("second")));
        awaitBlocked(second);
        assertTrue(out.isEmpty());

        p.first(() -> out.add("first"));
        joinOrFail(second);
        assertEquals(Arrays.asList("first", "second"), out);
    }

    @Test(timeout = 5_000)
    public void third_afterOnlyFirst_staysBlockedUntilSecond() throws Exception {
        PrintInOrder p = new PrintInOrder();
        List<String> out = Collections.synchronizedList(new ArrayList<>());
        Thread third = startThread(() -> p.third(() -> out.add("third")));
        p.first(() -> out.add("first"));
        awaitBlocked(third);
        assertEquals(Arrays.asList("first"), out);

        p.second(() -> out.add("second"));
        joinOrFail(third);
        assertEquals(Arrays.asList("first", "second", "third"), out);
    }
}
