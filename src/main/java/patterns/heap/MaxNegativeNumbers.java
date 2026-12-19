package patterns.heap;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * Problem: Maximize how many numbers can be negated (subtracted) while keeping the running sum positive.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every subset of numbers to negate (2^n masks).
 *  - For each mask simulate the running sum in the given order and check it stays positive after every element.
 *  - Keep the largest subset size among the valid masks.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: exponential, the greedy 'undo the largest negation' needs only a heap.
 *
 * Approach 2: Max-Heap (Greedy)
 * Algorithm:
 *  - For each val, do sum -= val, offer val to pq (max-heap) and ans++.
 *  - While sum <= 0 and pq is non-empty, poll the largest top.
 *  - Flip it back to positive: sum += 2 * top.
 *  - Decrement ans for each flipped number.
 * Time: O(n log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Fixed: sum is a long, so sum -= val and sum += 2 * top do not overflow int.
 *  - The condition is sum <= 0 (not < 0) because the running sum must stay strictly positive.
 *  - Empty array returns 0; it also works online since each prefix keeps its own optimal answer.
 *  - Ties/duplicates do not matter: flipping any copy of the largest value gives the same sum.
 */
public class MaxNegativeNumbers {


    /**
     * We add each number to the priority queue and increment ans, assuming we can keep it negative.
     * If the sum becomes non-positive, we need to make some numbers positive to keep the overall sum positive.
     * We choose the largest available number (top of the priority queue) to make positive, as this allows us to keep more numbers negative overall.
     * When we make a number positive, we add twice its value to the sum (reversing the initial subtraction and then adding it).
     * We decrease ans each time we make a number positive.
     * @param numbers
     * @return
     */
    public static int maxNegativeSigns(int[] numbers) {
        long sum = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        int ans = 0;

        for (int val : numbers) {
            sum -= val;
            pq.offer(val);
            ans++;
            while (!pq.isEmpty() && sum <= 0) {
                int top = pq.peek();
                sum += 2L * top; // make it positive by adding twice its value
                pq.poll();
                ans--;
            }
        }
        return ans;

    }

    public static void main(String[] args) {
        System.out.println(maxNegativeSigns(new int[]{3, 2, 1, 1, 1,1}));
        System.out.println(maxNegativeSigns(new int[]{1, 2, 3, 4, 5}));
    }
}
