package multithreading.classic;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;

/**
 * PROBLEM   : Uber seating. Democrats and Republicans request rides. A car seats 4 and may only
 *             leave as 4D, 4R or 2D+2R (never 3+1).
 *             (The old "safecabs" MALE/FEMALE project was the same problem.)
 * PATTERN   : LEADER ELECTION + per-group waiting rooms + barrier.
 *             The arrival that COMPLETES a valid group becomes the leader. It releases exactly the
 *             waiters it needs from each waiting room (semaphore) and holds the lock until the car
 *             leaves, so the next group cannot form in the middle of this one.
 * STATE     : waiting counts per party (guarded by lock), one Semaphore(0) per party, CyclicBarrier(4)
 * PITFALL   : 1. Releasing the lock before the barrier trips. A second group then forms at the same
 *                time and threads from both groups meet at the barrier.
 *             2. Waiting for the semaphore while holding the lock (deadlock).
 * FOLLOW-UP : Generalize to K groups and any allowed mixes (check the allowed compositions in a table).
 */
public class UberRide {

    public enum Party { DEMOCRAT, REPUBLICAN }

    private final ReentrantLock lock = new ReentrantLock();
    private final Semaphore democratsWaiting = new Semaphore(0);
    private final Semaphore republicansWaiting = new Semaphore(0);
    private final List<Party> currentCar = new ArrayList<>();
    private final CyclicBarrier carFull;
    private int democrats;
    private int republicans;

    /** {@code onDepart} receives the 4 riders of each car (runs as the barrier action). */
    public UberRide(Consumer<List<Party>> onDepart) {
        this.carFull = new CyclicBarrier(4, () -> {
            List<Party> riders;
            synchronized (currentCar) {
                riders = List.copyOf(currentCar);
                currentCar.clear();
            }
            onDepart.accept(riders);
        });
    }

    public void seatDemocrat() throws InterruptedException, BrokenBarrierException {
        seat(Party.DEMOCRAT);
    }

    public void seatRepublican() throws InterruptedException, BrokenBarrierException {
        seat(Party.REPUBLICAN);
    }

    private void seat(Party party) throws InterruptedException, BrokenBarrierException {
        boolean isDem = party == Party.DEMOCRAT;
        Semaphore mine = isDem ? democratsWaiting : republicansWaiting;
        Semaphore other = isDem ? republicansWaiting : democratsWaiting;
        boolean leader = false;

        lock.lock();
        int myCount = isDem ? ++democrats : ++republicans;
        int otherCount = isDem ? republicans : democrats;

        if (myCount == 4) {                              // 4 of my party
            mine.release(3);
            adjust(isDem, -4, 0);
            leader = true;
        } else if (myCount == 2 && otherCount >= 2) {    // 2 + 2
            mine.release(1);
            other.release(2);
            adjust(isDem, -2, -2);
            leader = true;
        } else {
            lock.unlock();                               // NEVER block on the semaphore while holding the lock
            mine.acquire();
        }

        synchronized (currentCar) {
            currentCar.add(party);
        }
        try {
            carFull.await();
        } finally {
            if (leader) {
                lock.unlock();                           // the next group may form only after this car left
            }
        }
    }

    private void adjust(boolean isDem, int mineDelta, int otherDelta) {
        if (isDem) {
            democrats += mineDelta;
            republicans += otherDelta;
        } else {
            republicans += mineDelta;
            democrats += otherDelta;
        }
    }
}
