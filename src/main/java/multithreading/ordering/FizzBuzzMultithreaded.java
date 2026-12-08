package multithreading.ordering;

import java.util.function.IntConsumer;
import java.util.function.IntPredicate;

/**
 * PROBLEM   : LeetCode 1195. Four threads (fizz, buzz, fizzbuzz, number) together print 1..n
 *             FizzBuzz-style, in order.
 * PATTERN   : Shared counter + "is it my turn?" predicate per thread (monitor recipe).
 *             This GENERALIZES every ordering problem: K threads, one counter, K predicates.
 * STATE     : int current
 * GUARD     : wait while current <= n and the current number is not mine
 * SIGNAL    : current++ then notifyAll (several kinds of waiters, so notify() is unsafe)
 * PITFALL   : Forgetting the exit check (current > n), which leaves the other threads waiting forever.
 */
public class FizzBuzzMultithreaded {

    private final int n;
    private int current = 1;

    public FizzBuzzMultithreaded(int n) {
        this.n = n;
    }

    public void fizz(Runnable printFizz) throws InterruptedException {
        loop(i -> i % 3 == 0 && i % 5 != 0, i -> printFizz.run());
    }

    public void buzz(Runnable printBuzz) throws InterruptedException {
        loop(i -> i % 5 == 0 && i % 3 != 0, i -> printBuzz.run());
    }

    public void fizzbuzz(Runnable printFizzBuzz) throws InterruptedException {
        loop(i -> i % 15 == 0, i -> printFizzBuzz.run());
    }

    public void number(IntConsumer printNumber) throws InterruptedException {
        loop(i -> i % 3 != 0 && i % 5 != 0, printNumber);
    }

    private synchronized void loop(IntPredicate mine, IntConsumer action) throws InterruptedException {
        while (true) {
            while (current <= n && !mine.test(current)) {
                wait();
            }
            if (current > n) {
                return;
            }
            action.accept(current);
            current++;
            notifyAll();
        }
    }
}
