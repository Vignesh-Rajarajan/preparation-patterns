package multithreading.ordering;

import java.util.concurrent.Semaphore;

/**
 * PROBLEM   : LeetCode 1115. Thread A prints "foo" n times and thread B prints "bar" n times.
 *             Output must be "foobar" n times.
 * PATTERN   : Semaphore ping-pong. Two gates; exactly one starts open.
 * STATE     : fooGate(1), barGate(0)
 * GUARD     : foo waits on fooGate, bar waits on barGate
 * SIGNAL    : foo opens barGate, bar opens fooGate
 * PITFALL   : Opening both gates at the start, which lets "foofoo" happen.
 */
public class FooBar {

    private final int n;
    private final Semaphore fooGate = new Semaphore(1);
    private final Semaphore barGate = new Semaphore(0);

    public FooBar(int n) {
        this.n = n;
    }

    public void foo(Runnable printFoo) throws InterruptedException {
        for (int i = 0; i < n; i++) {
            fooGate.acquire();
            printFoo.run();
            barGate.release();
        }
    }

    public void bar(Runnable printBar) throws InterruptedException {
        for (int i = 0; i < n; i++) {
            barGate.acquire();
            printBar.run();
            fooGate.release();
        }
    }
}
