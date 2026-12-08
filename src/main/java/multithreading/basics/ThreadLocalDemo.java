package multithreading.basics;

/**
 * PROBLEM   : Give each thread its own copy of a value (a per-thread counter, a SimpleDateFormat,
 *             a request id) without locking.
 * PATTERN   : Thread confinement. Data that is not shared needs no synchronization.
 * PITFALL   : Pools REUSE threads, so a value left in a ThreadLocal leaks into the next task
 *             (wrong user id, memory leak). Always call remove() in a finally block.
 * FOLLOW-UP : InheritableThreadLocal copies the value to child threads. Java 21+ ScopedValue
 *             is the safer option for virtual threads.
 */
public final class ThreadLocalDemo {

    private final ThreadLocal<Integer> perThreadCount = ThreadLocal.withInitial(() -> 0);

    public void increment() {
        perThreadCount.set(perThreadCount.get() + 1);
    }

    public int current() {
        return perThreadCount.get();
    }

    public void clear() {
        perThreadCount.remove();
    }
}
