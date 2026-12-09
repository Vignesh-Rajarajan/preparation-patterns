package internals.maps;

import java.util.Objects;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.BiFunction;

/**
 * PROBLEM   : A thread-safe hash map that scales better than Collections.synchronizedMap.
 * IDEA      : Lock striping, the Java 7 "segments" design. The map is split into N independent
 *             segments, each a small hash table with its own lock. A key's segment comes from the
 *             high bits of its hash, and its bucket inside the segment from the low bits, so the
 *             two choices are independent.
 * STATE     : segments[], each with its own table and count.
 * GUARD     : one ReadWriteLock per segment: reads share it, writes are exclusive. Writers on
 *             different segments never contend.
 * SIZE      : the sum over segments. It is only a snapshot under concurrency, as in the JDK.
 * ATOMICS   : compute / putIfAbsent run under the segment's write lock. A plain get-then-put
 *             in client code would NOT be atomic.
 * PITFALL   : the old version picked lock = hash % capacity but stored entries by a different
 *             modulo, and resized without any lock, so two threads could corrupt the table.
 *             Resizing must happen under the same lock that guards the bucket.
 * FOLLOW-UP : Java 8 CHM removed segments. It CASes into an empty bin, synchronizes on the first
 *             node of a non-empty bin, resizes cooperatively (threads help transfer), counts with
 *             LongAdder-style cells, and reads without locks through volatile fields.
 */
public class StripedConcurrentHashMap<K, V> {

    private static final int DEFAULT_SEGMENTS = 16;

    private final Segment<K, V>[] segments;
    private final int segmentShift;

    public StripedConcurrentHashMap() {
        this(DEFAULT_SEGMENTS);
    }

    @SuppressWarnings("unchecked")
    public StripedConcurrentHashMap(int concurrencyLevel) {
        int n = ChainedHashMap.tableSizeFor(concurrencyLevel);
        segments = (Segment<K, V>[]) new Segment[n];
        for (int i = 0; i < n; i++) segments[i] = new Segment<>();
        segmentShift = 32 - Integer.numberOfTrailingZeros(n);
    }

    public V get(K key) {
        return segmentFor(key).read(s -> s.map.get(key));
    }

    public V put(K key, V value) {
        return segmentFor(key).write(s -> s.map.put(key, value));
    }

    public V putIfAbsent(K key, V value) {
        return segmentFor(key).write(s -> {
            V cur = s.map.get(key);
            if (cur == null) s.map.put(key, value);
            return cur;
        });
    }

    /** Atomically computes the new value. A null result removes the key. */
    public V compute(K key, BiFunction<? super K, ? super V, ? extends V> fn) {
        return segmentFor(key).write(s -> {
            V next = fn.apply(key, s.map.get(key));
            if (next == null) s.map.remove(key);
            else s.map.put(key, next);
            return next;
        });
    }

    public V remove(K key) {
        return segmentFor(key).write(s -> s.map.remove(key));
    }

    public int size() {
        int total = 0;
        for (Segment<K, V> s : segments) total += s.read(x -> x.map.size());
        return total;
    }

    private Segment<K, V> segmentFor(K key) {
        Objects.requireNonNull(key, "ConcurrentHashMap does not allow null keys");
        int h = ChainedHashMap.spread(key) * 0x9E3779B9; // mix, then take the high bits
        return segments[segmentShift == 32 ? 0 : h >>> segmentShift];
    }

    private static final class Segment<K, V> {
        final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
        final ChainedHashMap<K, V> map = new ChainedHashMap<>(4);

        <R> R read(java.util.function.Function<Segment<K, V>, R> op) {
            lock.readLock().lock();
            try {
                return op.apply(this);
            } finally {
                lock.readLock().unlock();
            }
        }

        <R> R write(java.util.function.Function<Segment<K, V>, R> op) {
            lock.writeLock().lock();
            try {
                return op.apply(this);
            } finally {
                lock.writeLock().unlock();
            }
        }
    }
}
