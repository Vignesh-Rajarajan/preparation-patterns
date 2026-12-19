package patterns.design.general;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Problem: Design a Least Recently Used cache with O(1) get and put.
 *
 * Approach 1: Brute Force - HashMap + Timestamp Scan (not implemented here)
 * Algorithm:
 *  - Keep a HashMap key -> (value, lastUsedTime) and a global counter.
 *  - get(key): update the entry's time with counter++ and return the value or -1.
 *  - put(key, value): if full, scan all entries and evict the one with the smallest lastUsedTime.
 *  - Insert or update the entry with the current time.
 * Time: get O(1), put O(n) on eviction, Space: O(capacity)
 * Why not enough: eviction scans every entry instead of using a list ordered by recency.
 *
 * Approach 2: HashMap + Doubly Linked List (LRUCache)
 * Algorithm:
 *  - map stores key -> DLLNode; dummy head and tail bound the list (most recent right after head).
 *  - get(key): return -1 if absent; otherwise update(node) (remove + updateHead) and return node.val.
 *  - put(key, value): if present, set node.val and update(node).
 *  - Otherwise, if map.size() >= capacity, removeTail() unlinks tail.prev and removes its key from map.
 *  - Create the new node, store it in map and insert it right after head with updateHead.
 * Time: O(1) per operation, Space: O(capacity)
 *
 * Approach 3: LinkedHashMap with Access Order (LRUCache1)
 * Algorithm:
 *  - Create a LinkedHashMap(capacity, 0.5F, true) so iteration order follows access order.
 *  - Override removeEldestEntry to return size() > capacity, evicting the least recently used entry.
 *  - get(key): return cache.getOrDefault(key, -1) (access moves the entry to most recent).
 *  - put(key, value): call cache.put(key, value).
 * Time: O(1) per operation, Space: O(capacity)
 *
 * Follow-ups / Watch out:
 *  - Updating an existing key must refresh recency but never evict.
 *  - Capacity 1 and capacity 0 edge cases.
 *  - Thread safety: get mutates the order, so even reads need a lock (or sharded caches / Caffeine-style buffers).
 *  - Follow-ups: TTL expiry, size in bytes rather than count, write-through/persistence, distributed cache (consistent hashing).
 */
class LRUCache {

    static class DLLNode {
        DLLNode prev;
        DLLNode next;
        int val;
        int key;

        public DLLNode(int key, int val) {
            this.val = val;
            this.key = key;

        }
    }
    Map<Integer, DLLNode> map;
    DLLNode head;
    DLLNode tail;
    int capacity = 0;

    public LRUCache(int capacity) {
        map = new HashMap<>();
        head = new DLLNode(-1, -1);
        tail = new DLLNode(-1, -1);
        head.next = tail;
        tail.prev = head;
        this.capacity = capacity;
    }

    public int get(int key) {
        if (!map.containsKey(key)) return -1;
        DLLNode node = map.get(key);
        update(node);
        return node.val;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            DLLNode node = map.get(key);
            node.val = value;
            update(node);
        } else {
            if (map.size() >= capacity) {
                removeTail();
            }
            DLLNode newNode = new DLLNode(key, value);
            map.put(key, newNode);

            updateHead(newNode);
        }
    }

    public void removeTail() {
        DLLNode tailNode = tail.prev;
        remove(tailNode);
        map.remove(tailNode.key);
    }

    public void updateHead(DLLNode node) {
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    }

    public void remove(DLLNode node) {
        DLLNode next = node.next;
        DLLNode prev = node.prev;
        prev.next = next;
        next.prev = prev;
    }

    public void update(DLLNode node) {
        remove(node);
        updateHead(node);
    }
}


class LRUCache1 {
    LinkedHashMap<Integer, Integer> cache;
    int capacity = 0;

    public LRUCache1(int capacity) {
        cache = new LinkedHashMap<>(capacity, 0.50F, true) {
            protected boolean removeEldestEntry(Map.Entry eldest) {
                return size() > capacity;
            }
        };
        this.capacity = capacity;
    }

    public int get(int key) {
        return cache.getOrDefault(key, -1);
    }

    public void put(int key, int value) {
        cache.put(key, value);
    }

}