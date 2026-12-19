package patterns.design.general;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * https://leetcode.com/problems/stock-price-fluctuation/
 */
/**
 * https://leetcode.com/problems/stock-price-fluctuation/
 * Problem: Design a stock price tracker with update, current, maximum and minimum (updates may correct earlier timestamps).
 *
 * Approach 1: Brute Force - HashMap + Linear Scan for Max/Min (not implemented here)
 * Algorithm:
 *  - Keep a HashMap timestamp -> price and track the latest timestamp.
 *  - update: put(timestamp, price) and update latest if needed.
 *  - current(): return map.get(latest).
 *  - maximum()/minimum(): iterate over all values and return the max/min.
 * Time: update/current O(1), max/min O(n), Space: O(n)
 * Why not enough: max/min scan every price on each call.
 *
 * Approach 2: HashMap + Two Heaps with Lazy Deletion
 * Algorithm:
 *  - timeToPrice maps timestamp -> latest Node; maxHeap and minHeap order Nodes by price; latest tracks the newest timestamp.
 *  - update(timestamp, price): create a Node, store it in timeToPrice, add it to both heaps and update latest if timestamp >= latest.timestamp.
 *  - current(): return latest.price.
 *  - maximum()/minimum(): pop heap tops while their price differs from timeToPrice[timestamp].price (stale entries).
 *  - Return the price of the valid heap top.
 * Time: update O(log n), current O(1), max/min amortized O(log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Corrections overwrite an old timestamp, so the heaps contain stale entries - validate against the map (lazy deletion) or use a TreeMap of price -> count.
 *  - The latest timestamp may itself be corrected; current() reads the map, not the heap.
 *  - TreeMap<price,count> gives O(log n) deterministic max/min without stale entries.
 *  - Out-of-order updates and memory growth (old timestamps never evicted) are the usual follow-ups.
 */
public class StockPrice {
    static class Node {
        public int timestamp;
        public int price;

        public Node(int timestamp, int price) {
            this.timestamp = timestamp;
            this.price = price;
        }
    }

    Map<Integer, Node> timeToPrice = new HashMap<>();

    PriorityQueue<Node> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b.price, a.price));

    PriorityQueue<Node> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a.price));

    Node latest = null;

    public StockPrice() {

    }

    /**
     * Updates the price of the stock at the given timestamp.
     */
    public void update(int timestamp, int price) {
        Node newNode = new Node(timestamp, price);
        timeToPrice.put(timestamp, newNode);
        maxHeap.add(newNode);
        minHeap.add(newNode);
        if (latest == null || timestamp >= latest.timestamp) {
            latest = newNode;
        }
    }

    /**
     * Returns the latest price of the stock.
     */
    public int current() {
        return latest.price;
    }

    /**
     * Returns the maximum price of the stock.
     */
    public int maximum() {
        if (maxHeap.isEmpty()) return -1;

        while (maxHeap.peek().price != timeToPrice.get(maxHeap.peek().timestamp).price) {
            maxHeap.remove();
        }
        return maxHeap.isEmpty() ? -1 : maxHeap.peek().price;
    }

    /**
     * Returns the minimum price of the stock.
     */
    public int minimum() {
        if (minHeap.isEmpty()) return -1;

        while (minHeap.peek().price != timeToPrice.get(minHeap.peek().timestamp).price) {
            minHeap.remove();
        }
        return minHeap.isEmpty() ? -1 : minHeap.peek().price;
    }
}
