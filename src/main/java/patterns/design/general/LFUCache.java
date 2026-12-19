package patterns.design.general;

import java.util.HashMap;
import java.util.Map;

/**
 * tricky
 * revise
 */
/**
 * Problem: Design a Least Frequently Used cache with O(1) get and put.
 *
 * Approach 1: Brute Force - HashMap + Scan for the Minimum Frequency (not implemented here)
 * Algorithm:
 *  - Keep a HashMap key -> (value, frequency, last-used time).
 *  - get(key): increment the frequency and update the time; return the value or -1.
 *  - put(key, value): if full, scan all entries and evict the one with the lowest frequency (oldest time on ties).
 *  - Insert the new entry with frequency 1.
 * Time: get O(1), put O(n) on eviction, Space: O(capacity)
 * Why not enough: eviction scans every entry instead of locating the least frequent in O(1).
 *
 * Approach 2: HashMap + Frequency -> Doubly Linked List
 * Algorithm:
 *  - cache maps key -> DLLNode; frequencyMap maps frequency -> DoubleLinkedList (most recent at head); minFrequency tracks the lowest frequency.
 *  - get(key): return -1 if absent, else updateNode(node) and return node.val.
 *  - updateNode: remove the node from its frequency list; if it was the only node at minFrequency, minFrequency++; then add it to the list for frequency + 1.
 *  - put(key, value): if present, update value and updateNode; otherwise if full, evict removeTail() from frequencyMap.get(minFrequency).
 *  - Insert the new node with frequency 1 at the head of list 1 and set minFrequency = 1.
 * Time: O(1) per operation, Space: O(capacity)
 *
 * Follow-ups / Watch out:
 *  - Capacity 0 must be handled: put does nothing.
 *  - Ties: evict the least recently used among the lowest frequency, hence the per-frequency list.
 *  - Put of an existing key counts as a use and increments its frequency.
 *  - Frequency counters can overflow or grow stale (cache pollution) - discuss aging/decay; thread safety needs a lock around the compound updates.
 */
public class LFUCache {

    final int capacity;
    int curSize;
    int minFrequency;
    Map<Integer, DLLNode> cache;
    Map<Integer, DoubleLinkedList> frequencyMap;

    public LFUCache(int capacity) {

        this.capacity = capacity;
        this.curSize = 0;
        this.minFrequency = 0;

        this.cache = new HashMap<>();
        this.frequencyMap = new HashMap<>();
    }

    /**
     * get node value by key, and then update node frequency as well as relocate that node
     **/
    public int get(int key) {
        DLLNode curNode = cache.get(key);
        if (curNode == null) {
            return -1;
        }
        updateNode(curNode);
        return curNode.val;
    }

    /**
     * add new node into LFU cache, as well as double linked list
     * condition 1: if LFU cache has input key, update node value and node position in list
     * condition 2: if LFU cache does NOT have input key
     * - sub condition 1: if LFU cache does NOT have enough space, remove the Least Recent Used node
     * in minimum frequency list, then add new node
     * - sub condition 2: if LFU cache has enough space, add new node directly
     **/
    public void put(int key, int value) {
        // corner case: check cache capacity initialization
        if (capacity == 0) {
            return;
        }

        if (cache.containsKey(key)) {
            DLLNode curNode = cache.get(key);
            curNode.val = value;
            updateNode(curNode);
        } else {
            curSize++;
            if (curSize > capacity) {
                // get minimum frequency list
                DoubleLinkedList minFreqList = frequencyMap.get(minFrequency);
                DLLNode deleteNode = minFreqList.removeTail();
                cache.remove(deleteNode.key);
                curSize--;
            }
            // reset min frequency to 1 because of adding new node
            minFrequency = 1;
            DLLNode newNode = new DLLNode(key, value);

            // get the list with frequency 1, and then add new node into the list, as well as into LFU cache
            frequencyMap.putIfAbsent(minFrequency, new DoubleLinkedList());
            frequencyMap.get(minFrequency).addNode(newNode);
            cache.put(key, newNode);
        }
    }

    public void updateNode(DLLNode curNode) {
        int curFreq = curNode.frequency;
        DoubleLinkedList curList = frequencyMap.get(curFreq);
        curList.removeNode(curNode);

        // if current list the last list which has lowest frequency and current node is the only node in that list
        // we need to remove the entire list and then increase min frequency value by 1
        if (curFreq == minFrequency && curList.listSize == 0) {
            minFrequency++;
        }

        curNode.frequency++;
        // add current node to another list has current frequency + 1,
        // if we do not have the list with this frequency, initialize it
        frequencyMap.putIfAbsent(curNode.frequency, new DoubleLinkedList());
        frequencyMap.get(curNode.frequency).addNode(curNode);
    }

    /*
     * @param key: node key
     * @param val: node value
     * @param frequency: frequency count of current node
     * (all nodes connected in same double linked list has same frequency)
     * @param prev: previous pointer of current node
     * @param next: next pointer of current node
     * */
    static class DLLNode {
        int key;
        int val;
        int frequency;
        DLLNode prev;
        DLLNode next;

        public DLLNode(int key, int val) {
            this.key = key;
            this.val = val;
            this.frequency = 1;
        }
    }

    /*
     * @param listSize: current size of double linked list
     * @param head: head node of double linked list
     * @param tail: tail node of double linked list
     * */
    static class DoubleLinkedList {
        int listSize;
        DLLNode head;
        DLLNode tail;

        public DoubleLinkedList() {
            this.listSize = 0;
            this.head = new DLLNode(0, 0);
            this.tail = new DLLNode(0, 0);
            head.next = tail;
            tail.prev = head;
        }

        /**
         * add new node into head of list and increase list size by 1
         **/
        public void addNode(DLLNode curNode) {
            DLLNode nextNode = head.next;
            curNode.next = nextNode;
            curNode.prev = head;
            head.next = curNode;
            nextNode.prev = curNode;
            listSize++;
        }

        /**
         * remove input node and decrease list size by 1
         **/
        public void removeNode(DLLNode curNode) {
            DLLNode prevNode = curNode.prev;
            DLLNode nextNode = curNode.next;
            prevNode.next = nextNode;
            nextNode.prev = prevNode;
            listSize--;
        }

        /**
         * remove tail node
         **/
        public DLLNode removeTail() {
            // DO NOT FORGET to check list size
            if (listSize > 0) {
                DLLNode tailNode = tail.prev;
                removeNode(tailNode);
                return tailNode;
            }
            return null;
        }
    }
}