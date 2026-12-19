package patterns.binarysearch.sortedarray;

/**
 * Problem: Find the kth positive integer missing from a sorted array of positive integers.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Keep a counter missing = 0, a pointer i = 0 into arr and current = 1.
 *  - For each current value, if i < n and arr[i] == current advance i, else it is missing and missing++.
 *  - Stop when missing == k and return current.
 * Time: O(n + k), Space: O(1)
 * Why not enough: k can be much larger than n, and the missing count before any index can be computed in O(1) as arr[i] - (i + 1).
 *
 * Approach 2: Binary Search on Missing Count
 * Algorithm:
 *  - Set left = 0 and right = arr.length.
 *  - For mid, compute diff = arr[mid] - (mid + 1), the count of missing numbers before arr[mid].
 *  - If diff < k, set left = mid + 1; otherwise right = mid.
 *  - Return left + k.
 * Time: O(log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - If k is larger than the last element the answer lies beyond the array (that is why right = arr.length); [1,2,3,4], k = 2 gives 6.
 *  - Array starting above 1 (e.g. [2,3]) has missing numbers before the first element.
 *  - Related variation: kth missing number from an arbitrary start value, or with duplicates allowed.
 */
public class KthMissingPositive {

    public int findKthPositive(int[] arr, int k) {
        int left = 0;
        int right = arr.length; //Initialize right to arr.length instead of arr.length - 1.
                                // This allows the search to consider the position just after the array's end.
                                //[1,2,3,4], k = 2, the answer is 6, not 5.

        while (left < right) {
            int mid = left + (right - left) / 2;

            int diff = arr[mid] - (mid + 1);
            if (diff < k) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left + k;
    }
}
