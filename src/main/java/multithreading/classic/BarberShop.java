package multithreading.classic;

import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

/**
 * PROBLEM   : Sleeping barber. One barber, N waiting chairs. A customer who finds every chair
 *             taken leaves. The barber sleeps when nobody is waiting.
 * PATTERN   : RENDEZVOUS with paired semaphores. Each handshake step is "I signal you, then I
 *             wait for you":
 *               customer: customerArrived.release() -> barberReady.acquire()
 *               barber  : customerArrived.acquire() -> barberReady.release()
 *               barber  : haircutDone.release()     -> customerLeft.acquire()
 *               customer: haircutDone.acquire()     -> customerLeft.release()
 * STATE     : waitingCustomers (guarded by lock), 4 semaphores starting at 0
 * PITFALL   : Checking and incrementing waitingCustomers without the lock lets the chairs overflow.
 * FOLLOW-UP : Several barbers: the same code with several barber threads works, because the
 *             semaphores pair them up.
 */
public class BarberShop {

    private final int chairs;
    private final ReentrantLock lock = new ReentrantLock();
    private int waitingCustomers;

    private final Semaphore customerArrived = new Semaphore(0);
    private final Semaphore barberReady = new Semaphore(0);
    private final Semaphore haircutDone = new Semaphore(0);
    private final Semaphore customerLeft = new Semaphore(0);

    public BarberShop(int chairs) {
        this.chairs = chairs;
    }

    /** Barber loop. Runs until the thread is interrupted. */
    public void runBarber(Runnable cutHair) throws InterruptedException {
        while (!Thread.currentThread().isInterrupted()) {
            customerArrived.acquire();   // sleep until a customer arrives
            barberReady.release();       // call the next customer to the chair
            cutHair.run();
            haircutDone.release();
            customerLeft.acquire();      // wait for the chair to be free
        }
    }

    /** Returns true if the customer got a haircut, false if every chair was taken and they left. */
    public boolean customerWalksIn() throws InterruptedException {
        lock.lock();
        try {
            if (waitingCustomers == chairs) {
                return false;
            }
            waitingCustomers++;
        } finally {
            lock.unlock();
        }

        customerArrived.release();
        barberReady.acquire();

        lock.lock();
        try {
            waitingCustomers--;          // moved from a waiting chair to the barber chair
        } finally {
            lock.unlock();
        }

        haircutDone.acquire();
        customerLeft.release();
        return true;
    }

    public int waitingCustomers() {
        lock.lock();
        try {
            return waitingCustomers;
        } finally {
            lock.unlock();
        }
    }
}
