package multithreading.ordering;

import java.util.concurrent.Semaphore;
import java.util.function.IntConsumer;

/**
 * PROBLEM   : LeetCode 1116. Three threads print "0 1 0 2 0 3 ... 0 n".
 * PATTERN   : Semaphore baton with a ROUTER. The zero thread decides who goes next.
 * STATE     : zeroGate(1), oddGate(0), evenGate(0)
 * GUARD     : each thread acquires its own gate
 * SIGNAL    : zero releases odd or even based on i; odd and even always hand back to zero
 */
public class ZeroEvenOdd {

    private final int n;
    private final Semaphore zeroGate = new Semaphore(1);
    private final Semaphore oddGate = new Semaphore(0);
    private final Semaphore evenGate = new Semaphore(0);

    public ZeroEvenOdd(int n) {
        this.n = n;
    }

    public void zero(IntConsumer printNumber) throws InterruptedException {
        for (int i = 1; i <= n; i++) {
            zeroGate.acquire();
            printNumber.accept(0);
            (i % 2 == 0 ? evenGate : oddGate).release();
        }
    }

    public void even(IntConsumer printNumber) throws InterruptedException {
        for (int i = 2; i <= n; i += 2) {
            evenGate.acquire();
            printNumber.accept(i);
            zeroGate.release();
        }
    }

    public void odd(IntConsumer printNumber) throws InterruptedException {
        for (int i = 1; i <= n; i += 2) {
            oddGate.acquire();
            printNumber.accept(i);
            zeroGate.release();
        }
    }
}
