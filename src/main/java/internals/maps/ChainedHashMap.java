package internals.maps;

import java.util.Objects;

/**
 * PROBLEM   : Implement HashMap: put / get / remove / containsKey in O(1) on average.
 * IDEA      : Array of buckets, each a singly linked chain. index = spread(hash) & (capacity - 1).
 * INVARIANT : capacity is a power of two, so the AND is a cheap modulo.
 *             size <= capacity * loadFactor; we double the capacity when this would break.
 * HASH      : spread(h) = h ^ (h >>> 16) folds the high bits into the low bits. Without it,
 *             keys that differ only in their high bits all fall into the same bucket.
 * RESIZE    : doubling means each node either stays at index i or moves to i + oldCap,
 *             decided by one bit, (hash & oldCap). There is no need to recompute the modulo.
 * NULL KEY  : allowed. It hashes to 0, the same as java.util.HashMap.
 * FOLLOW-UP : Java 8 turns a long chain into a red-black tree (see TreeifyingHashMap).
 *             Open addressing (linear probing) is more cache-friendly but makes delete harder (tombstones).
 */
public class ChainedHashMap<K, V> {

    private static final int DEFAULT_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    private static final class Node<K, V> {
        final int hash;
        final K key;
        V value;
        Node<K, V> next;

        Node(int hash, K key, V value, Node<K, V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Node<K, V>[] table;
    private int size;

    public ChainedHashMap() {
        this(DEFAULT_CAPACITY);
    }

    @SuppressWarnings("unchecked")
    public ChainedHashMap(int initialCapacity) {
        table = (Node<K, V>[]) new Node[tableSizeFor(initialCapacity)];
    }

    /** Returns the previous value, or null if the key was absent. */
    public V put(K key, V value) {
        int h = spread(key);
        int i = h & (table.length - 1);
        for (Node<K, V> n = table[i]; n != null; n = n.next) {
            if (n.hash == h && Objects.equals(n.key, key)) {
                V old = n.value;
                n.value = value;
                return old;
            }
        }
        table[i] = new Node<>(h, key, value, table[i]);
        if (++size > table.length * LOAD_FACTOR) {
            resize();
        }
        return null;
    }

    public V get(K key) {
        Node<K, V> n = find(key);
        return n == null ? null : n.value;
    }

    public boolean containsKey(K key) {
        return find(key) != null;
    }

    public V remove(K key) {
        int h = spread(key);
        int i = h & (table.length - 1);
        Node<K, V> prev = null;
        for (Node<K, V> n = table[i]; n != null; prev = n, n = n.next) {
            if (n.hash == h && Objects.equals(n.key, key)) {
                if (prev == null) table[i] = n.next;
                else prev.next = n.next;
                size--;
                return n.value;
            }
        }
        return null;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    int capacity() {
        return table.length;
    }

    private Node<K, V> find(K key) {
        int h = spread(key);
        for (Node<K, V> n = table[h & (table.length - 1)]; n != null; n = n.next) {
            if (n.hash == h && Objects.equals(n.key, key)) return n;
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        Node<K, V>[] old = table;
        int oldCap = old.length;
        Node<K, V>[] next = (Node<K, V>[]) new Node[oldCap << 1];
        for (int i = 0; i < oldCap; i++) {
            Node<K, V> n = old[i];
            while (n != null) {
                Node<K, V> following = n.next;
                // the split: (hash & oldCap) == 0 -> stays at i, else moves to i + oldCap
                int j = (n.hash & oldCap) == 0 ? i : i + oldCap;
                n.next = next[j];
                next[j] = n;
                n = following;
            }
        }
        table = next;
    }

    static int spread(Object key) {
        int h;
        return key == null ? 0 : (h = key.hashCode()) ^ (h >>> 16);
    }

    static int tableSizeFor(int cap) {
        int n = Math.max(1, cap - 1);
        return Math.min(1 << 30, Integer.highestOneBit(n) << 1);
    }
}
