package multithreading.basics;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * PROBLEM   : Create exactly one instance, lazily, when many threads call getInstance().
 * PATTERN   : Safe publication.
 * PITFALL   : Plain lazy init (if (x == null) x = new X()) can create two instances.
 *             Double-checked locking WITHOUT volatile can publish a half-built object,
 *             because the reference write may be reordered before the constructor's writes.
 * FOLLOW-UP : The holder idiom relies on JVM class-init locking (lazy, no volatile).
 *             The enum singleton is also safe against serialization and reflection.
 */
public final class Singletons {

    private Singletons() {
    }

    /** Eager: created when the class is initialized. Simple and thread-safe, but not lazy. */
    public static final class Eager {
        private static final Eager INSTANCE = new Eager();

        private Eager() {
        }

        public static Eager getInstance() {
            return INSTANCE;
        }
    }

    /** Double-checked locking. The volatile is REQUIRED. */
    public static final class DoubleChecked {
        static final AtomicInteger CONSTRUCTIONS = new AtomicInteger();
        private static volatile DoubleChecked instance;

        private DoubleChecked() {
            CONSTRUCTIONS.incrementAndGet();
        }

        public static DoubleChecked getInstance() {
            DoubleChecked local = instance;          // one volatile read on the fast path
            if (local == null) {
                synchronized (DoubleChecked.class) {
                    local = instance;
                    if (local == null) {             // second check: someone may have won the race
                        instance = local = new DoubleChecked();
                    }
                }
            }
            return local;
        }
    }

    /** Initialization-on-demand holder. Lazy, and the JVM guarantees thread-safety. Preferred. */
    public static final class Holder {
        static final AtomicInteger CONSTRUCTIONS = new AtomicInteger();

        private Holder() {
            CONSTRUCTIONS.incrementAndGet();
        }

        private static final class Lazy {
            static final Holder INSTANCE = new Holder();
        }

        public static Holder getInstance() {
            return Lazy.INSTANCE;
        }
    }

    /** Enum singleton. Also handles serialization and reflection. */
    public enum EnumSingleton {
        INSTANCE
    }
}
