package internals.maps;

import java.util.Objects;
import java.util.TreeMap;

/**
 * PROBLEM   : What did Java 8 change in HashMap? It treeifies a long collision chain.
 * IDEA      : A bucket starts as a linked chain. When a chain reaches TREEIFY_THRESHOLD (8) nodes,
 *             it becomes a balanced tree (a red-black tree in the JDK), so a hostile or poor
 *             hashCode drops from O(n) to O(log n) per bucket.
 * DETAILS   : - The JDK treeifies only when capacity >= 64. A smaller table just resizes,
 *               because a resize usually breaks the chain up anyway.
 *             - A tree shrinks back to a chain at UNTREEIFY_THRESHOLD (6). The gap of 2 stops
 *               it from flip-flopping when one key is added and removed repeatedly.
 *             - Tree order is: hash, then compareTo if the key is Comparable, then a tie-breaker.
 *               This version requires Comparable keys to keep the tree simple, and uses
 *               java.util.TreeMap (a red-black tree) as the tree bin.
 * WHY 8     : With a good hash and load factor 0.75, bucket sizes follow Poisson(0.5).
 *             P(chain length 8) is about 6e-8, so treeification happens only under attack or with a bad hashCode.
 */
public class TreeifyingHashMap<K extends Comparable<K>, V> {

    static final int TREEIFY_THRESHOLD = 8;
    static final int UNTREEIFY_THRESHOLD = 6;
    static final int MIN_TREEIFY_CAPACITY = 64;
    private static final float LOAD_FACTOR = 0.75f;

    /** A bin is either a chain (head != null) or a tree (tree != null). */
    private static final class Bin<K, V> {
        Node<K, V> head;
        TreeMap<K, V> tree;
        int count;
    }

    private static final class Node<K, V> {
        final K key;
        V value;
        Node<K, V> next;

        Node(K key, V value, Node<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Bin<K, V>[] table;
    private int size;

    public TreeifyingHashMap() {
        this(16);
    }

    public TreeifyingHashMap(int initialCapacity) {
        table = newTable(ChainedHashMap.tableSizeFor(initialCapacity));
    }

    public V put(K key, V value) {
        Objects.requireNonNull(key, "key");
        Bin<K, V> bin = binFor(key, table);
        if (bin.tree != null) {
            if (bin.tree.containsKey(key)) return bin.tree.put(key, value);
        } else {
            for (Node<K, V> n = bin.head; n != null; n = n.next) {
                if (n.key.equals(key)) {
                    V old = n.value;
                    n.value = value;
                    return old;
                }
            }
        }
        insertNew(bin, key, value);
        size++;
        if (size > table.length * LOAD_FACTOR) {
            resize();
        } else if (bin.tree == null && bin.count >= TREEIFY_THRESHOLD) {
            if (table.length < MIN_TREEIFY_CAPACITY) resize();
            else treeify(bin);
        }
        return null;
    }

    /** Adds a key known to be absent. Never triggers resize or treeify. */
    private static <K, V> void insertNew(Bin<K, V> bin, K key, V value) {
        if (bin.tree != null) bin.tree.put(key, value);
        else bin.head = new Node<>(key, value, bin.head);
        bin.count++;
    }

    public V get(K key) {
        Bin<K, V> bin = binFor(key, table);
        if (bin.tree != null) return bin.tree.get(key);
        for (Node<K, V> n = bin.head; n != null; n = n.next) {
            if (n.key.equals(key)) return n.value;
        }
        return null;
    }

    public V remove(K key) {
        Bin<K, V> bin = binFor(key, table);
        if (bin.tree != null) {
            if (!bin.tree.containsKey(key)) return null;
            V old = bin.tree.remove(key);
            bin.count--;
            size--;
            if (bin.count <= UNTREEIFY_THRESHOLD) untreeify(bin);
            return old;
        }
        Node<K, V> prev = null;
        for (Node<K, V> n = bin.head; n != null; prev = n, n = n.next) {
            if (n.key.equals(key)) {
                if (prev == null) bin.head = n.next;
                else prev.next = n.next;
                bin.count--;
                size--;
                return n.value;
            }
        }
        return null;
    }

    public int size() {
        return size;
    }

    int capacity() {
        return table.length;
    }

    /** Exposed for tests and demos: is the bin holding this key a tree? */
    boolean isTreeBin(K key) {
        return binFor(key, table).tree != null;
    }

    private void treeify(Bin<K, V> bin) {
        bin.tree = new TreeMap<>();
        for (Node<K, V> n = bin.head; n != null; n = n.next) bin.tree.put(n.key, n.value);
        bin.head = null;
    }

    private void untreeify(Bin<K, V> bin) {
        Node<K, V> head = null;
        for (var e : bin.tree.entrySet()) head = new Node<>(e.getKey(), e.getValue(), head);
        bin.head = head;
        bin.tree = null;
    }

    /** Rehash every entry into a table twice the size, then treeify any bin that is still too long. */
    private void resize() {
        Bin<K, V>[] old = table;
        Bin<K, V>[] next = newTable(old.length << 1);
        for (Bin<K, V> bin : old) {
            if (bin.tree != null) bin.tree.forEach((k, v) -> insertNew(binFor(k, next), k, v));
            for (Node<K, V> n = bin.head; n != null; n = n.next) insertNew(binFor(n.key, next), n.key, n.value);
        }
        table = next;
        if (table.length >= MIN_TREEIFY_CAPACITY) {
            for (Bin<K, V> bin : table) if (bin.count >= TREEIFY_THRESHOLD) treeify(bin);
        }
    }

    private Bin<K, V> binFor(K key, Bin<K, V>[] t) {
        return t[ChainedHashMap.spread(key) & (t.length - 1)];
    }

    @SuppressWarnings("unchecked")
    private static <K, V> Bin<K, V>[] newTable(int n) {
        Bin<K, V>[] t = (Bin<K, V>[]) new Bin[n];
        for (int i = 0; i < n; i++) t[i] = new Bin<>();
        return t;
    }
}
