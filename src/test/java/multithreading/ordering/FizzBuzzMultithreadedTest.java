package multithreading.ordering;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static multithreading.ConcurrencyTestKit.runConcurrently;
import static org.junit.Assert.assertEquals;

public class FizzBuzzMultithreadedTest {

    @Test(timeout = 5_000)
    public void allFourThreads_concurrently_printCorrectSequence() throws Exception {
        int n = 100;
        FizzBuzzMultithreaded fb = new FizzBuzzMultithreaded(n);
        List<String> out = Collections.synchronizedList(new ArrayList<>());
        runConcurrently(
                () -> fb.fizz(() -> out.add("fizz")),
                () -> fb.buzz(() -> out.add("buzz")),
                () -> fb.fizzbuzz(() -> out.add("fizzbuzz")),
                () -> fb.number(i -> out.add(String.valueOf(i))));
        assertEquals(expected(n), out);
    }

    @Test(timeout = 5_000)
    public void smallN_withNoFizzBuzz_fizzbuzzThreadStillTerminates() throws Exception {
        FizzBuzzMultithreaded fb = new FizzBuzzMultithreaded(2);
        List<String> out = Collections.synchronizedList(new ArrayList<>());
        runConcurrently(
                () -> fb.fizz(() -> out.add("fizz")),
                () -> fb.buzz(() -> out.add("buzz")),
                () -> fb.fizzbuzz(() -> out.add("fizzbuzz")),
                () -> fb.number(i -> out.add(String.valueOf(i))));
        assertEquals(List.of("1", "2"), out);
    }

    private static List<String> expected(int n) {
        List<String> e = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            e.add(i % 15 == 0 ? "fizzbuzz" : i % 3 == 0 ? "fizz" : i % 5 == 0 ? "buzz" : String.valueOf(i));
        }
        return e;
    }
}
