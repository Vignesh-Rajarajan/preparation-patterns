package internals.structures;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * PROBLEM   : A sorted set with O(log n) expected search, insert and delete, without any rebalancing.
 * IDEA      : A stack of linked lists. Level 0 holds every key. Each higher level holds a random
 *             ~half of the level below, so it works like "express lanes".
 * SEARCH    : start at the top level of the head. Move right while next.key < target, otherwise
 *             drop down one level. Record the last node visited on each level in update[], since
 *             those are exactly the nodes whose pointers change on insert or delete.
 * LEVEL     : coin flips. P(level >= k) = p^k, with p = 1/2, so the expected height is log2(n).
 * WHY       : simpler than a red-black tree, and easy to make lock-free
 *             (java.util.concurrent.ConcurrentSkipListMap). Redis sorted sets use one.
 *             LevelDB/RocksDB memtables use one too.
 * PITFALL   : the old version reused ONE node array for every level and deleted by setting
 *             data = null, which broke compareTo on the next search.
 */
public class SkipList<T extends Comparable<? super T>> {

    static final int MAX_LEVEL = 16;
    private static final double P = 0.5;

    private static final class Node<T> {
        final T key;
        final Node<T>[] next;

        @SuppressWarnings("unchecked")
        Node(T key, int level) {
            this.key = key;
            this.next = (Node<T>[]) new Node[level];
        }
    }

    private final Node<T> head = new Node<>(null, MAX_LEVEL);
    private final Random random;
    private int level = 1;
    private int size;

    public SkipList() {
        this(new Random());
    }

    /** Pass a seeded Random for reproducible levels in tests. */
    public SkipList(Random random) {
        this.random = random;
    }

    public boolean contains(T key) {
        Node<T> x = head;
        for (int i = level - 1; i >= 0; i--) {
            while (x.next[i] != null && x.next[i].key.compareTo(key) < 0) x = x.next[i];
        }
        x = x.next[0];
        return x != null && x.key.compareTo(key) == 0;
    }

    /** Returns false if the key was already present. */
    public boolean add(T key) {
        @SuppressWarnings("unchecked")
        Node<T>[] update = (Node<T>[]) new Node[MAX_LEVEL];
        Node<T> x = head;
        for (int i = level - 1; i >= 0; i--) {
            while (x.next[i] != null && x.next[i].key.compareTo(key) < 0) x = x.next[i];
            update[i] = x;
        }
        if (x.next[0] != null && x.next[0].key.compareTo(key) == 0) return false;

        int lvl = randomLevel();
        if (lvl > level) {
            for (int i = level; i < lvl; i++) update[i] = head;
            level = lvl;
        }
        Node<T> node = new Node<>(key, lvl);
        for (int i = 0; i < lvl; i++) {
            node.next[i] = update[i].next[i];
            update[i].next[i] = node;
        }
        size++;
        return true;
    }

    public boolean remove(T key) {
        @SuppressWarnings("unchecked")
        Node<T>[] update = (Node<T>[]) new Node[MAX_LEVEL];
        Node<T> x = head;
        for (int i = level - 1; i >= 0; i--) {
            while (x.next[i] != null && x.next[i].key.compareTo(key) < 0) x = x.next[i];
            update[i] = x;
        }
        Node<T> target = x.next[0];
        if (target == null || target.key.compareTo(key) != 0) return false;
        for (int i = 0; i < level && update[i].next[i] == target; i++) {
            update[i].next[i] = target.next[i];
        }
        while (level > 1 && head.next[level - 1] == null) level--;
        size--;
        return true;
    }

    /** All keys in [from, to], in sorted order: one O(log n) descent, then a walk along level 0. */
    public List<T> range(T from, T to) {
        Node<T> x = head;
        for (int i = level - 1; i >= 0; i--) {
            while (x.next[i] != null && x.next[i].key.compareTo(from) < 0) x = x.next[i];
        }
        List<T> out = new ArrayList<>();
        for (x = x.next[0]; x != null && x.key.compareTo(to) <= 0; x = x.next[0]) out.add(x.key);
        return out;
    }

    public int size() {
        return size;
    }

    int height() {
        return level;
    }

    private int randomLevel() {
        int lvl = 1;
        while (lvl < MAX_LEVEL && random.nextDouble() < P) lvl++;
        return lvl;
    }
}
