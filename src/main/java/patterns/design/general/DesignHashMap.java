package patterns.design.general;

/**
 * Problem: Design a HashMap (put, get, remove) without using built-in hash table libraries.
 *
 * Approach 1: Brute Force - Direct Address Array / Plain List of Pairs (not implemented here)
 * Algorithm:
 *  - Keep an ArrayList of (key, value) pairs.
 *  - put(key, value): scan for key and overwrite, else append.
 *  - get(key): scan the list and return the value or -1.
 *  - remove(key): scan and delete the matching pair.
 * Time: O(n) per operation, Space: O(n)
 * Why not enough: linear scans per operation; a direct array of size 10^6 would be O(1) but wastes memory.
 *
 * Approach 2: Array of Buckets + Chained Linked Lists
 * Algorithm:
 *  - nodes is an array of 10000 buckets; idx(key) = Integer.hashCode(key) % nodes.length picks the bucket.
 *  - Each bucket starts with a dummy ListNode(-1, -1); find(node, key) returns the node before the matching key (or the last node).
 *  - put(key, value): create the dummy if needed, then update prev.next.val if the key exists, else append a new ListNode.
 *  - get(key): return prev.next.val if found, otherwise -1.
 *  - remove(key): if found, unlink with prev.next = prev.next.next.
 * Time: O(n / buckets) average per operation, Space: O(buckets + n)
 *
 * Follow-ups / Watch out:
 *  - Resizing/rehashing: a fixed 10000 buckets degrades to O(n/10000) as n grows - discuss load factor and doubling.
 *  - Negative or colliding hash codes: use Math.abs/floorMod and handle collisions via chaining.
 *  - Distinguish a stored value of -1 from 'not found' if values may be negative.
 *  - Thread safety: per-bucket locks (striping) beat a global lock; ConcurrentHashMap does this.
 */
public class DesignHashMap {
    ListNode[] nodes;

    /**
     * Initialize your data structure here.
     */
    public DesignHashMap() {
        nodes = new ListNode[10000];
    }

    private int idx(int key) {
        return Integer.hashCode(key) % nodes.length;
    }

    private ListNode find(ListNode node, int val) {
        ListNode temp = node, prev = null;
        while (temp != null && temp.key != val) {
            prev = temp;
            temp = temp.next;
        }
        return prev;
    }

    /**
     * value will always be non-negative.
     */
    public void put(int key, int value) {
        int i = idx(key);
        if (nodes[i] == null) {
            nodes[i] = new ListNode(-1, -1);
        }
        ListNode prev = find(nodes[i], key);
        if (prev.next == null) {
            prev.next = new ListNode(key, value);
        } else {
            prev.next.val = value;
        }
    }

    /**
     * Returns the value to which the specified key is mapped, or -1 if this map contains no mapping for the key
     */
    public int get(int key) {
        int i = idx(key);
        if (nodes[i] == null) {
            return -1;
        }
        ListNode prev = find(nodes[i], key);
        if (prev.next == null) {
            return -1;
        }
        return prev.next.val;
    }

    /**
     * Removes the mapping of the specified value key if this map contains a mapping for the key
     */
    public void remove(int key) {
        int i = idx(key);
        if (nodes[i] == null) {
            return;
        }
        ListNode prev = find(nodes[i], key);
        if (prev.next == null) {
            return;
        }
        prev.next = prev.next.next;
    }

    class ListNode {
        int key;
        int val;
        ListNode next;

        public ListNode(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }
}



