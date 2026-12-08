package multithreading.primitives;

/**
 * PROBLEM   : N threads each call await(). Nobody passes until all N have arrived. Then it resets
 *             for the next round.
 * PATTERN   : Monitor recipe with a GENERATION number.
 * STATE     : arrived, generation
 * GUARD     : wait while my generation is still the current one
 * SIGNAL    : the last arriver resets arrived, bumps generation and calls notifyAll
 * PITFALL   : Waiting on "arrived < parties" breaks on reuse. A fast thread can re-enter the next
 *             round and change "arrived" before slow threads wake up. The generation number makes
 *             each round's wake-up condition stable. (Educative's version uses a "released" counter
 *             for the same reason.)
 * FOLLOW-UP : JDK CyclicBarrier adds a barrier action and a "broken" state for interrupts/timeouts.
 */
public class SimpleCyclicBarrier {

    private final int parties;
    private int arrived;
    private long generation;

    public SimpleCyclicBarrier(int parties) {
        if (parties < 1) {
            throw new IllegalArgumentException("parties must be >= 1");
        }
        this.parties = parties;
    }

    /** Returns this thread's arrival index: parties-1 for the first arriver, 0 for the last (same as the JDK). */
    public synchronized int await() throws InterruptedException {
        long myGeneration = generation;
        int index = parties - 1 - arrived;
        arrived++;
        if (arrived == parties) {
            arrived = 0;
            generation++;
            notifyAll();
            return index;
        }
        while (myGeneration == generation) {
            wait();
        }
        return index;
    }
}
