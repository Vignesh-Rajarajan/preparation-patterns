package patterns.heap.scheduling;

import java.util.PriorityQueue;

/**
 * https://www.geeksforgeeks.org/connect-n-ropes-minimum-cost/
 */
/**
 * https://www.geeksforgeeks.org/connect-n-ropes-minimum-cost/
 * Problem: Connect all ropes into one with the minimum total cost (cost = sum of lengths joined).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Keep the ropes in a list.
 *  - Repeatedly scan (or sort) the list to find the two shortest ropes.
 *  - Join them, record the cost, and put the new rope back.
 *  - Stop when one rope is left.
 * Time: O(n^2) with scanning (O(n^2 log n) with re-sorting), Space: O(n)
 * Why not enough: each join costs a linear scan; the min-heap makes each join O(log n).
 *
 * Approach 2: Min-Heap (Greedy)
 * Algorithm:
 *  - Add all rope lengths in arr to the min-heap pq.
 *  - While pq.size() > 1, remove the two smallest ropes remove and remove2.
 *  - Their sum is the cost of this join; print it.
 *  - Add the sum back into pq.
 * Time: O(n log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - The method only prints each join cost; accumulate and return the total cost if needed. Join costs are held in long, so they no longer overflow int.
 *  - 0 or 1 rope costs 0; the loop already skips because pq.size() > 1 is false.
 *  - Why greedy is correct: this is Huffman coding, always merging the two smallest minimises the repeated counting of long ropes.
 *  - Ties are irrelevant: equal lengths can be joined in any order with the same total.
 */
public class MinCostRopeConnect {

    // 6 + 4 = 10 .. 10 + 3 = 13 .. 13 +2 = 15

    // 2+3 = 5 .. 5 + 4 = 9 .. 9 + 6 = 15 ..

    public static void main(String[] args) {
        int arr[] = {4, 3, 2, 6};

        MinCostRopeConnect rope = new MinCostRopeConnect();
        rope.connectRopes(arr);
    }

    private void connectRopes(int[] arr) {
        PriorityQueue<Long> pq = new PriorityQueue<>();
        for (int i : arr)
            pq.add((long) i);

        while (pq.size() > 1) {
            Long remove = pq.remove();
            Long remove2 = pq.remove();

            System.out.println("cost" + (remove + remove2));
            pq.add(remove + remove2);
        }
    }
}
