package multithreading.ordering;

import org.junit.Test;

import static multithreading.ConcurrencyTestKit.awaitBlocked;
import static multithreading.ConcurrencyTestKit.joinOrFail;
import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.startThread;
import static org.junit.Assert.assertEquals;

public class ZeroEvenOddTest {

    @Test(timeout = 5_000)
    public void allThree_concurrently_printZeroBeforeEachNumber() throws Exception {
        ZeroEvenOdd z = new ZeroEvenOdd(5);
        StringBuffer out = new StringBuffer();
        runConcurrently(() -> z.odd(out::append), () -> z.even(out::append), () -> z.zero(out::append));
        assertEquals("0102030405", out.toString());
    }

    @Test(timeout = 5_000)
    public void evenN_endsWithEvenNumber() throws Exception {
        ZeroEvenOdd z = new ZeroEvenOdd(4);
        StringBuffer out = new StringBuffer();
        runConcurrently(() -> z.zero(out::append), () -> z.even(out::append), () -> z.odd(out::append));
        assertEquals("01020304", out.toString());
    }

    @Test(timeout = 5_000)
    public void odd_withoutZero_blocks() throws Exception {
        ZeroEvenOdd z = new ZeroEvenOdd(1);
        StringBuffer out = new StringBuffer();
        Thread odd = startThread(() -> z.odd(out::append));
        awaitBlocked(odd);
        assertEquals("", out.toString());
        z.zero(out::append);
        joinOrFail(odd);
        assertEquals("01", out.toString());
    }
}
