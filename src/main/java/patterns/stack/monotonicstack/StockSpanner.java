package patterns.stack.monotonicstack;


import patterns.graphs.Pair;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Online: for each price, return the number of consecutive previous days with price <= today.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Store all prices in a list.
 *  - On next(price), walk backward from the latest day.
 *  - Count consecutive days with price <= today.
 *  - Return that count.
 * Time: O(n) per call, Space: O(n)
 * Why not enough: Repeated backward walks make n calls quadratic; stacking spans makes each call amortized O(1).
 *
 * Approach 2: Monotonic Stack (price, span)
 * Algorithm:
 *  - Start with value = 1.
 *  - While stack.peek().key() <= price, pop it and add its span (value()) to value.
 *  - Push Pair(price, value).
 *  - Return value as the span.
 * Time: O(1) amortized per call, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - The problem is online: each call must answer without seeing future prices.
 *  - Equal prices are included in the span (<=).
 *  - Amortized O(1) per call but a single call can be O(n).
 *  - Memory grows with distinct decreasing prices.
 */
class StockSpanner {

    Deque<Pair<Integer, Integer>> stack;

    public StockSpanner() {
        this.stack = new ArrayDeque<>();
    }

    public int next(int price) {
        int value = 1;
        while (!stack.isEmpty() && stack.peek().key() <= price) {
            value += stack.pop().value();
        }

        stack.push(new Pair<>(price, value));

        return stack.isEmpty() ? 0 : stack.peek().value();
    }
}