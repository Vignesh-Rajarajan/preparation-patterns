package internals.maps;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * PROBLEM   : A hash map that remembers order: insertion order, or access order (which gives LRU).
 * IDEA      : HashMap<K, Node> for O(1) lookup, plus a doubly linked list threaded through the nodes.
 *             The JDK adds before/after pointers to each entry. Here a sentinel head and tail
 *             remove every null check.
 * ORDER     : accessOrder = false: put() of a new key appends at the tail, and updates keep the position.
 *             accessOrder = true : get() and put() move the node to the tail, so head.next is the LRU entry.
 * EVICTION  : capacity > 0 evicts head.next after an insert (the JDK's removeEldestEntry hook).
 * COMPLEXITY: O(1) for every operation. Iteration follows the list, not the bucket array.
 */
public class LinkedHashMapImpl<K, V> {

    private static final class Node<K, V> {
        K key;
        V value;
        Node<K, V> prev, next;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private final Map<K, Node<K, V>> index = new HashMap<>();
    private final Node<K, V> head = new Node<>(null, null);
    private final Node<K, V> tail = new Node<>(null, null);
    private final boolean accessOrder;
    private final int capacity;

    /** Insertion-ordered and unbounded. */
    public LinkedHashMapImpl() {
        this(false, 0);
    }

    /** capacity <= 0 means unbounded. */
    public LinkedHashMapImpl(boolean accessOrder, int capacity) {
        this.accessOrder = accessOrder;
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    /** An LRU cache: access order plus eviction. */
    public static <K, V> LinkedHashMapImpl<K, V> lruCache(int capacity) {
        return new LinkedHashMapImpl<>(true, capacity);
    }

    public V get(K key) {
        Node<K, V> n = index.get(key);
        if (n == null) return null;
        if (accessOrder) moveToTail(n);
        return n.value;
    }

    public V put(K key, V value) {
        Node<K, V> n = index.get(key);
        if (n != null) {
            V old = n.value;
            n.value = value;
            if (accessOrder) moveToTail(n);
            return old;
        }
        n = new Node<>(key, value);
        index.put(key, n);
        linkLast(n);
        if (capacity > 0 && index.size() > capacity) {
            Node<K, V> eldest = head.next;
            unlink(eldest);
            index.remove(eldest.key);
        }
        return null;
    }

    public V remove(K key) {
        Node<K, V> n = index.remove(key);
        if (n == null) return null;
        unlink(n);
        return n.value;
    }

    public int size() {
        return index.size();
    }

    /** Keys from eldest to newest. */
    public List<K> keys() {
        List<K> out = new ArrayList<>(index.size());
        for (Node<K, V> n = head.next; n != tail; n = n.next) out.add(n.key);
        return out;
    }

    private void moveToTail(Node<K, V> n) {
        unlink(n);
        linkLast(n);
    }

    private void linkLast(Node<K, V> n) {
        n.prev = tail.prev;
        n.next = tail;
        tail.prev.next = n;
        tail.prev = n;
    }

    private void unlink(Node<K, V> n) {
        n.prev.next = n.next;
        n.next.prev = n.prev;
        n.prev = n.next = null;
    }
}
