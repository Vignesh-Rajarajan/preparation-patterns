package patterns.heap;

import java.util.PriorityQueue;

//https://leetcode.com/problems/longest-happy-string/
/**
 * Problem: Build the longest string from a 'a's, b 'b's and c 'c's with no three equal letters in a row.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Use backtracking over positions: at each step try appending 'a', 'b' or 'c' while a count remains.
 *  - Skip a letter if it would make three equal letters in a row.
 *  - Recurse until no letter can be appended and keep the longest string seen.
 * Time: O(3^n) (n = a + b + c), Space: O(n) recursion
 * Why not enough: exponential, the greedy heap picks the right letter directly in O(n log 3).
 *
 * Approach 2: Max-Heap (Greedy)
 * Algorithm:
 *  - Push {count, letter} for each count > 0 into maxHeap ordered by count.
 *  - Poll first; if res already ends with first[1] twice, poll second instead (break if none).
 *  - Append the chosen letter, decrement its count, and push it back if count > 0.
 *  - If second was used, also push first back.
 *  - Repeat until maxHeap is empty.
 * Time: O(n log 3), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Generalising to k letters only grows the heap to size k, so it stays O(n log k).
 *  - The no-three-in-a-row check must look at the last two appended chars, not only at the counts.
 *  - Ties between equal counts are fine: any valid longest string is accepted; all-zero counts return "".
 */
public class LongestHappyString {
    public String longestDiverseString(int a, int b, int c) {
        StringBuilder res = new StringBuilder();
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((x, y) -> y[0] - x[0]);

        if (a > 0) maxHeap.offer(new int[]{a, 'a'});
        if (b > 0) maxHeap.offer(new int[]{b, 'b'});
        if (c > 0) maxHeap.offer(new int[]{c, 'c'});

        while (!maxHeap.isEmpty()) {
            int[] first = maxHeap.poll();
            if (res.length() > 1 && res.charAt(res.length() - 1) == first[1] && res.charAt(res.length() - 2) == first[1]) {
                if (maxHeap.isEmpty()) break;
                int[] second = maxHeap.poll();
                res.append((char) second[1]);
                second[0]--;
                if (second[0] > 0) maxHeap.offer(second);
                maxHeap.offer(first);
            } else {
                res.append((char) first[1]);
                first[0]--;
                if (first[0] > 0) maxHeap.offer(first);
            }
        }

        return res.toString();
    }
}
