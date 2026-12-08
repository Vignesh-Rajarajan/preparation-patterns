package multithreading.ordering;

import multithreading.ordering.OddEvenPrinter.MonitorPrinter;
import multithreading.ordering.OddEvenPrinter.Printer;
import multithreading.ordering.OddEvenPrinter.SemaphorePrinter;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.IntFunction;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static multithreading.ConcurrencyTestKit.awaitBlocked;
import static multithreading.ConcurrencyTestKit.joinOrFail;
import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.startThread;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class OddEvenPrinterTest {

    @Test(timeout = 5_000)
    public void semaphorePrinter_printOddAndEven_printsOneToNInOrder() throws Exception {
        assertPrintsInOrder(SemaphorePrinter::new, 1_001);
    }

    @Test(timeout = 5_000)
    public void monitorPrinter_printOddAndEven_printsOneToNInOrder() throws Exception {
        assertPrintsInOrder(MonitorPrinter::new, 1_001);
    }

    @Test(timeout = 5_000)
    public void semaphorePrinter_printEvenAlone_blocksUntilOddPrints() throws Exception {
        assertEvenWaitsForOdd(new SemaphorePrinter(2));
    }

    @Test(timeout = 5_000)
    public void monitorPrinter_printEvenAlone_blocksUntilOddPrints() throws Exception {
        assertEvenWaitsForOdd(new MonitorPrinter(2));
    }

    private static void assertPrintsInOrder(IntFunction<Printer> factory, int n) throws Exception {
        Printer p = factory.apply(n);
        List<Integer> out = Collections.synchronizedList(new ArrayList<>());
        runConcurrently(() -> p.printEven(out::add), () -> p.printOdd(out::add));
        assertEquals(IntStream.rangeClosed(1, n).boxed().collect(Collectors.toList()), out);
    }

    private static void assertEvenWaitsForOdd(Printer p) throws Exception {
        List<Integer> out = Collections.synchronizedList(new ArrayList<>());
        Thread even = startThread(() -> p.printEven(out::add));
        awaitBlocked(even);
        assertTrue(out.isEmpty());
        p.printOdd(out::add);
        joinOrFail(even);
        assertEquals(List.of(1, 2), out);
    }
}
