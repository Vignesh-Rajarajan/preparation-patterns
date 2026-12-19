package patterns.heap.scheduling;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.PriorityQueue;

/**
 * https://leetcode.com/problems/rearrange-string-k-distance-apart/
 */
/**
 * https://leetcode.com/problems/rearrange-string-k-distance-apart/
 * Problem: Rearrange s so that equal characters are at least k apart, or return "".
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Build the answer position by position with backtracking.
 *  - At each position try every letter that still has a count and was not used in the last k - 1 positions.
 *  - Backtrack on dead ends and succeed when all letters are placed (otherwise return "").
 * Time: O(n!) worst case (about 26^n), Space: O(n)
 * Why not enough: explodes for long strings; the greedy heap + wait queue is O(n log 26).
 *
 * Approach 2: Max-Heap + Wait Queue (Greedy)
 * Algorithm:
 *  - Count letters in freq[] and push {letter, count} into pq (max-heap by count).
 *  - Poll the top current, append its letter to ans, decrement current[1].
 *  - Offer current to the wait queue q; once q.size() == k, poll front and push it back into pq if front[1] > 0.
 *  - Repeat until pq is empty.
 *  - Return ans if ans.length() == s.length(), else "".
 * Time: O(n log 26), Space: O(26 + k)
 *
 * Follow-ups / Watch out:
 *  - k == 0 (and k == 1) means no restriction, so the string is returned as is.
 *  - Impossible case: the heap becomes empty while the wait queue still holds letters, so the result is shorter than s and "" is returned.
 *  - Input is assumed lowercase a-z (int[26]); widen the count array for other alphabets.
 *  - Any valid arrangement is accepted; ties in count are broken arbitrarily by the heap.
 */
public class ReArrangeStringKDistanceApart {

    /**
     * The greedy algorithm is that in each step, select the char with highest remaining count if possible (if it is not in the waiting queue).
     * PQ is used to achieve the greedy. A regular queue waitQueue is used to "freeze" previous appeared char in the period of k.
     *
     * In each iteration, we need to add current char to the waitQueue and also release the char at front of the queue, put back to maxHeap.
     * The "impossible" case happens when the maxHeap is empty but there is still some char in the waitQueue.
     *
     * The idea of using two Queue is brilliant! By polling entries from the PriorityQueue which are used to construct our result,
     * and offering to queue which served as ensuring the distance larger than K,
     * we can keep recording all the entries and these entries are "transferred" between two queues. The idea is fantastic.
     */
    public String rearrangeString(String s, int k) {
        if (k == 0) return s;
        int[] freq = new int[26];
        StringBuilder ans = new StringBuilder();
        for (char c : s.toCharArray()) freq[c - 'a']++;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[1] - a[1]);
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                pq.add(new int[]{i, freq[i]});
            }
        }
        Deque<int[]> q = new ArrayDeque<>();
        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            ans.append((char) (current[0] + 'a'));
            current[1]--;
            q.offer(current);
            if (q.size() == k) {
                int[] front = q.poll();
                if (front[1] > 0) pq.offer(front);
            }
        }
        return ans.length() == s.length() ? ans.toString() : "";
    }
}
