package multithreading.classic;

import java.util.concurrent.Semaphore;

/**
 * PROBLEM   : LeetCode 1226. Five philosophers and five forks. Each needs BOTH neighbouring forks
 *             to eat. Philosopher p's left fork is p and right fork is (p + 1) % 5.
 * PATTERN   : Deadlock avoidance for resource acquisition. Break ONE Coffman condition:
 *             LIMIT_DINERS : at most 4 may TRY at once, so at least one gets both forks
 *                            (breaks circular wait by capacity).
 *             ORDERED      : always pick up the LOWER-numbered fork first (global lock order,
 *                            breaks circular wait). Same fix as Deadlock.transferOrdered.
 * STATE     : one binary semaphore per fork
 * PITFALL   : Everyone picks up their left fork, then waits for the right one. Deadlock.
 * FOLLOW-UP : Starvation is still possible. Fixes: a fair semaphore, or Chandy/Misra (dirty forks).
 */
public class DiningPhilosophers {

    public enum Strategy { LIMIT_DINERS, ORDERED }

    private static final int N = 5;
    private final Semaphore[] forks = new Semaphore[N];
    private final Semaphore seats = new Semaphore(N - 1);
    private final Strategy strategy;

    public DiningPhilosophers(Strategy strategy) {
        this.strategy = strategy;
        for (int i = 0; i < N; i++) {
            forks[i] = new Semaphore(1);
        }
    }

    public void wantsToEat(int philosopher,
                           Runnable pickLeftFork,
                           Runnable pickRightFork,
                           Runnable eat,
                           Runnable putLeftFork,
                           Runnable putRightFork) throws InterruptedException {
        int left = philosopher;
        int right = (philosopher + 1) % N;
        int first = strategy == Strategy.ORDERED ? Math.min(left, right) : left;
        int second = first == left ? right : left;

        if (strategy == Strategy.LIMIT_DINERS) {
            seats.acquire();
        }
        try {
            forks[first].acquire();
            try {
                forks[second].acquire();
                try {
                    pickLeftFork.run();
                    pickRightFork.run();
                    eat.run();
                    putLeftFork.run();
                    putRightFork.run();
                } finally {
                    forks[second].release();
                }
            } finally {
                forks[first].release();
            }
        } finally {
            if (strategy == Strategy.LIMIT_DINERS) {
                seats.release();
            }
        }
    }
}
