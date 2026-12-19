package patterns.design.general;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/**
 * TODO
 */
/**
 * Problem: Design a structure supporting inc(key), dec(key), getMaxKey() and getMinKey() in O(1).
 *
 * Approach 1: Brute Force - HashMap of Key -> Count (not implemented here)
 * Algorithm:
 *  - Keep a HashMap key -> count.
 *  - inc(key): put(key, count + 1); dec(key): decrement and remove the key when it reaches 0.
 *  - getMaxKey()/getMinKey(): scan all entries and track the largest/smallest count.
 * Time: inc/dec O(1), getMax/getMin O(n), Space: O(n)
 * Why not enough: every max/min query scans all keys, so it cannot meet the O(1) requirement.
 *
 * Approach 2: HashMap + Doubly Linked List of Count Buckets
 * Algorithm:
 *  - Keep a sorted doubly linked list of ValueNode (val, set of keys) between dummy valueHead and valueTail, plus map keys: key -> ValueNode.
 *  - inc(key): find node (or valueHead if new); take node.next if its val == node.val + 1, else insert a new ValueNode; move key into it and remove it from the old node.
 *  - dec(key): if node.val == 1 remove the key entirely; else move key to node.prev (create a node with val - 1 if needed) and remove from the old node.
 *  - ValueNode.remove(str) unlinks the node from the list when its key set becomes empty.
 *  - getMaxKey()/getMinKey(): return any key of valueTail.prev / valueHead.next (empty string if the list is empty).
 * Time: O(1) per operation, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Ties for max/min: any key is accepted, so a LinkedHashSet/HashSet per bucket is enough.
 *  - dec on a missing key must be a no-op; dec at count 1 must remove the key from both the map and the bucket.
 *  - Always unlink a bucket node when its key set becomes empty, otherwise getMax/getMin return stale or empty buckets.
 *  - Thread safety: inc/dec touch the map and two buckets, so they need one lock (or a single-threaded executor).
 */
public class AllOneDataStructure {

    class ValueNode {
        ValueNode prev, next;
        int val;
        Set<String> strs;

        ValueNode(int v) {
            val = v;
            strs = new LinkedHashSet<>();
        }

        void insertAt(ValueNode node) {
            next = node;
            prev = node.prev;
            next.prev = this;
            prev.next = this;
        }

        void remove(String str) {
            strs.remove(str);
            if (strs.isEmpty()) {
                prev.next = next;
                next.prev = prev;
            }
        }
    }

    ValueNode valueHead, valueTail; // dummy
    Map<String, ValueNode> keys;

    /**
     * Initialize your data structure here.
     */
    public AllOneDataStructure() {
        valueHead = new ValueNode(0);
        valueTail = new ValueNode(0);
        valueHead.next = valueTail;
        valueTail.prev = valueHead;
        keys = new HashMap<>();
    }

    /**
     * Inserts a new key <Key> with value 1. Or increments an existing key by 1.
     */
    public void inc(String key) {
        ValueNode node = keys.getOrDefault(key, valueHead);
        ValueNode vn = node.next;
        if (vn.val != node.val + 1) {
            vn = new ValueNode(node.val + 1);
            vn.insertAt(node.next);
        }
        vn.strs.add(key);
        keys.put(key, vn);
        if (node != valueHead) node.remove(key);
    }

    /**
     * Decrements an existing key by 1. If Key's value is 1, remove it from the data structure.
     */
    public void dec(String key) {
        ValueNode node = keys.get(key);
        if (node == null) return;
        if (node.val == 1) {
            keys.remove(key);
            node.remove(key);
            return;
        }
        ValueNode vn = node.prev;
        if (vn.val != node.val - 1) {
            vn = new ValueNode(node.val - 1);
            vn.insertAt(node);
        }
        vn.strs.add(key);
        keys.put(key, vn);
        node.remove(key);
    }

    /**
     * Returns one of the keys with maximal value.
     */
    public String getMaxKey() {
        if (valueTail.prev == valueHead) return "";
        return valueTail.prev.strs.iterator().next();
    }

    /**
     * Returns one of the keys with Minimal value.
     */
    public String getMinKey() {
        if (valueHead.next == valueTail) return "";
        return valueHead.next.strs.iterator().next();
    }

    public static void main(String[] args) {
        AllOneDataStructure o = new AllOneDataStructure();
        o.inc("Hello");
        o.inc("Hello");
        o.inc("Leet");
        o.dec("Hello");
    }
}
