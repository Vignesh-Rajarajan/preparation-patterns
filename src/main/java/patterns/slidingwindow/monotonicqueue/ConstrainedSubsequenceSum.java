package patterns.slidingwindow.monotonicqueue;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

/**
 * Problem: Maximum sum of a non-empty subsequence where consecutive chosen indices differ by at most k.
 *
 * Method: constrainedSubsetSum()
 * Approach 1: Monotonic Deque (DP + Sliding Window Maximum)
 * Algorithm:
 *  - Keep deque of {bestSum, index} pairs with sums in decreasing order.
 *  - For each i, remove from the front while deque.peekFirst()[1] < i - k (out of range).
 *  - cur = nums[i] + (front sum if deque not empty, else 0); update max = Math.max(max, cur).
 *  - If cur > 0, pop from the back while deque.peekLast()[0] <= cur, then addLast({cur, i}).
 * Time: O(n), Space: O(k)
 *  - Brute force (not implemented here): dp[i] = nums[i] + max(0, best dp[j] for j in [i - k, i - 1]) found by scanning all k previous states for every i. Time: O(n * k), Space: O(n).
 *
 * Method: constrainedSubsetSumHeap()
 * Approach 2: Max Heap (DP + Priority Queue)
 * Algorithm:
 *  - Seed maxHeap with {nums[0], 0}; res = nums[0].
 *  - For each i, poll from maxHeap while i - maxHeap.peek()[1] > k (too far back).
 *  - curMax = Math.max(nums[i], nums[i] + maxHeap.peek()[0]); update res.
 *  - Offer {curMax, i} to the heap.
 * Time: O(n log n), Space: O(n)
 *  - Brute force (not implemented here): same dp recurrence, but the best previous dp is found by a linear scan of the last k entries instead of a heap. Time: O(n * k), Space: O(n).
 *
 * Follow-ups / Watch out:
 *  - All numbers negative: the answer is the largest single element (subsequence must be non-empty), so never start from 0.
 *  - k == 1 degenerates to Kadane (contiguous subarray); k >= n means no distance limit at all.
 *  - Return the subsequence itself? Store a parent index per dp state and walk back from the best end.
 *  - Deque version stores only positive sums; a negative or zero dp is never worth extending from.
 */
public class ConstrainedSubsequenceSum {
    public int constrainedSubsetSum(int[] nums, int k) {
        int max = nums[0];
        ArrayDeque<int[]> deque = new ArrayDeque<>();
        for (int i = 0; i < nums.length; i++) {
            while (!deque.isEmpty() && deque.peekFirst()[1] < i - k) {
                deque.removeFirst();
            }
            int cur = 0;
            if (!deque.isEmpty()) {
                cur = deque.peekFirst()[0];
            }
            cur += nums[i];
            max = Math.max(max, cur);
            if (cur > 0) {
                while (!deque.isEmpty() && deque.peekLast()[0] <= cur) {
                    deque.removeLast();
                }
                deque.addLast(new int[]{cur, i});
            }
        }
        return max;
    }

    //Think of this code as a game where you’re trying to find the highest possible score by jumping through an array of numbers
    public int constrainedSubsetSumHeap(int[] nums, int k) {
        int res = nums[0];
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
                (a, b) -> b[0] - a[0] // max_sum, index
        );
        //The PriorityQueue acts like a "leaderboard." It stores two things for every jump you've made:
        //The total score you had when you landed there.
        //The index (position) of that landing.
        maxHeap.offer(new int[]{nums[0], 0});

        for (int i = 1; i < nums.length; i++) {
            //Before you make a new jump, you check the leader at the top of the heap.
            // If that leader’s position is more than $k$ steps behind you, you can't reach them.
            // You toss them out (poll) and look at the next best one until you find a score you can actually reach.
            while (i - maxHeap.peek()[1] > k) {
                maxHeap.poll();
            }

            //When you stand at position i, you have two choices to get the best score:
            //Start fresh: Just take the value at nums[i] (useful if all previous scores were deeply negative).
            //Keep the momentum: Take the best available score from the heap (maxHeap.peek()[0]) and add the current number to it.
            int curMax = Math.max(nums[i], nums[i] + maxHeap.peek()[0]);
            res = Math.max(res, curMax);

            //The core of the algorithm is Dynamic Programming.
            //Each time we "add back" a value to the heap, we are saving the best possible score that ends at that specific index.
            //The Heap acts as a sliding window of previous "best endings."
            maxHeap.offer(new int[]{curMax, i});
        }

        //nums = [10, -2, -10, 5, 20], k = 2
        // +-------+------+--------+----------------+--------------------------+---------+
        //| Index | Num  | Action | Valid Heap Top | Calculation (curMax)     | Result  |
        //+-------+------+--------+----------------+--------------------------+---------+
        //|   0   |  10  | Offer  |      N/A       | Initial: 10              | res=10  |
        //|   1   |  -2  | Offer  |    [10, 0]     | max(-2, -2 + 10) = 8     | res=10  |
        //|   2   | -10  | Offer  |    [10, 0]     | max(-10, -10 + 10) = 0   | res=10  |
        //|   3   |   5  | Poll* |    [8, 1]       | max(5, 5 + 8) = 13       | res=13  |
        //|   4   |  20  | Offer  |    [13, 3]     | max(20, 20 + 13) = 33    | res=33  |
        //+-------+------+--------+----------------+--------------------------+---------+
        //*At Index 3, [10, 0] was polled because (3 - 0) > k.

        return res;
    }
}
