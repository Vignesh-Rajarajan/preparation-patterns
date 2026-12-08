package multithreading.ordering;

import java.util.concurrent.Semaphore;
import java.util.function.IntConsumer;

/**
 * PROBLEM   : Two threads print 1..n in order. One prints the odd numbers, the other the even ones.
 * PATTERN   : Turn-taking, shown both ways so you can compare:
 *             (a) the SEMAPHORE baton, and
 *             (b) the MONITOR recipe: lock, while (!myTurn) wait, act, change state, notifyAll.
 * STATE     : (a) oddGate / evenGate   (b) int next
 * GUARD     : (b) odd waits while next is even; even waits while next is odd
 * SIGNAL    : (b) notifyAll after next++
 * PITFALL   : Using "if" instead of "while" around wait() (spurious wakeups). Calling notify()
 *             when more than one kind of waiter exists. Calling wait() on an object you have not
 *             locked (IllegalMonitorStateException).
 */
public final class OddEvenPrinter {

    private OddEvenPrinter() {
    }

    public interface Printer {
        void printOdd(IntConsumer out) throws InterruptedException;

        void printEven(IntConsumer out) throws InterruptedException;
    }

    /** (a) Semaphore baton. */
    public static final class SemaphorePrinter implements Printer {
        private final int n;
        private final Semaphore oddGate = new Semaphore(1);
        private final Semaphore evenGate = new Semaphore(0);

        public SemaphorePrinter(int n) {
            this.n = n;
        }

        @Override
        public void printOdd(IntConsumer out) throws InterruptedException {
            for (int i = 1; i <= n; i += 2) {
                oddGate.acquire();
                out.accept(i);
                evenGate.release();
            }
        }

        @Override
        public void printEven(IntConsumer out) throws InterruptedException {
            for (int i = 2; i <= n; i += 2) {
                evenGate.acquire();
                out.accept(i);
                oddGate.release();
            }
        }
    }

    /** (b) Monitor: STATE = next, GUARD = parity matches, SIGNAL = notifyAll. */
    public static final class MonitorPrinter implements Printer {
        private final int n;
        private int next = 1; // STATE, guarded by "this"

        public MonitorPrinter(int n) {
            this.n = n;
        }

        @Override
        public void printOdd(IntConsumer out) throws InterruptedException {
            print(out, 1);
        }

        @Override
        public void printEven(IntConsumer out) throws InterruptedException {
            print(out, 0);
        }

        private synchronized void print(IntConsumer out, int parity) throws InterruptedException {
            while (true) {
                while (next <= n && next % 2 != parity) { // GUARD (always a while loop)
                    wait();
                }
                if (next > n) {
                    return;
                }
                out.accept(next);
                next++;                                   // change STATE
                notifyAll();                              // SIGNAL
            }
        }
    }
}
