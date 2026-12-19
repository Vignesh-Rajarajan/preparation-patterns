package patterns.slidingwindow.monotonicqueue;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * https://leetcode.com/problems/sliding-window-maximum/
 */
/**
 * https://leetcode.com/problems/sliding-window-maximum/
 *
 * Problem: Return the maximum of every window of size k in nums.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each window start i from 0 to n - k, scan the k elements nums[i..i + k - 1].
 *  - Keep the largest value seen while scanning the window.
 *  - Store that maximum as result[i].
 *  - Return the result array.
 * Time: O(n * k), Space: O(1) extra (output aside)
 * Why not enough: n * k is too slow when k is close to n/2 and n is large.
 *
 * Approach 2: Monotonic Deque (Sliding Window)
 * Algorithm:
 *  - Keep deque of indices whose values in nums are in decreasing order.
 *  - For each i, removeFirst() while queue.peekFirst() < i - k + 1 (outside the window).
 *  - Pop from the back with pollLast() while nums[queue.peekLast()] < nums[i], then addLast(i).
 *  - Once i >= k - 1, nums[queue.peekFirst()] is the window max; add it to result.
 * Time: O(n), Space: O(k)
 *
 * Follow-ups / Watch out:
 *  - k > n or k == 0 makes the result size n - k + 1 invalid; validate k first.
 *  - Streaming input: the deque approach works online (emit once i >= k - 1); a heap needs lazy deletion.
 *  - Equal values are kept in the deque (strict < pop), which is fine because the older one expires first.
 *  - Need minimum instead? Flip the comparison; need indices instead of values? Return queue.peekFirst().
 */
public class SlidingWindow {

    public static void main(String[] args) {
        int arr[] = {8, 5, 10, 7, 9, 4, 15, 12, 90, 13};
        int k = 3;
        maxSlidingWindow(arr, k);
    }

    public static int[] maxSlidingWindow(int[] nums, int k) {

        List<Integer> result = new ArrayList<>();

        Deque<Integer> queue = new ArrayDeque<>();
    // order to follow
    // 1. Remove the elements which are out of this window
    // 2. Remove the elements which are smaller than the current element
    // 3. Add the current element
    // 4. Add the maximum element to the result
        for (int i = 0; i < nums.length; i++) {
            // This step ensures that the queue only contains indices of elements
            // that are within the current window of size k.
            while (!queue.isEmpty() && queue.peekFirst() < i - k + 1) {
                queue.removeFirst();
            }
            while (!queue.isEmpty() && nums[queue.peekLast()] < nums[i]) {
                queue.pollLast();
            }

            queue.addLast(i);

            if (!queue.isEmpty() && i >= k - 1) {
                result.add(nums[queue.peekFirst()]);
            }
        }
        int[] res = new int[nums.length - k + 1];

        for (int j = 0; j < result.size(); j++) {
            res[j] = result.get(j);
        }
        return res;
    }
}