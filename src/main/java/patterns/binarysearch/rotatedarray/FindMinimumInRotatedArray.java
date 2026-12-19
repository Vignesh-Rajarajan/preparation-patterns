package patterns.binarysearch.rotatedarray;

/**
 * https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/
 */
/**
 * https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/
 * Problem: Find the minimum element in a rotated sorted array.
 *
 * Method: findMin()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate through the array once, tracking the smallest element seen.
 *  - Return that minimum (equivalently find the first index i where nums[i] < nums[i-1]).
 * Time: O(n), Space: O(1)
 * Why not enough: the rotation structure lets us discard half the array each step.
 *
 * Approach 2: Binary Search (distinct values)
 * Algorithm:
 *  - Set start = 0 and end = nums.length - 1.
 *  - If nums[start] <= nums[end], the range is sorted so return nums[start].
 *  - Compute mid; if nums[mid] < nums[end], the minimum is at or left of mid so end = mid.
 *  - Otherwise the minimum is right of mid so start = mid + 1.
 * Time: O(log n), Space: O(1)
 *
 * Method: findMinWithDuplicate()
 * Approach 3: Binary Search with Duplicate Handling
 * Algorithm:
 *  - While start < end, if nums[start] == nums[end] do start++ to safely shrink.
 *  - Otherwise compute mid = start + (end - start) / 2.
 *  - If nums[mid] > nums[end], set start = mid + 1; else end = mid.
 *  - Return nums[start].
 * Time: O(log n) average, O(n) worst case, Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Duplicates: findMin with nums[mid] == nums[end] cannot decide a side, so shrink end-- (worst case O(n)); do not compare with nums[start].
 *  - Not rotated (already sorted) array and single element array should return nums[0].
 *  - Follow-up: also return the rotation count / pivot index.
 */
public class FindMinimumInRotatedArray {

    public static int findMin(int[] nums) {
        if (nums.length == 0) {
            return -1;
        }
        if (nums.length == 1) {
            return nums[0];
        }
        int start = 0;
        int end = nums.length - 1;
        while (start < end) {
            int mid = ((end - start) / 2) + start;

            if (nums[start] <= nums[end]) {
                return nums[start];
            }
            // mid is compared against end, if mid is high, then the rotated part is right of mid
            if (nums[mid] < nums[end]) {
                end = mid;
            } else {
                start = mid + 1;
            }
        }
        return -1;
    }

    public int findMinWithDuplicate(int[] nums) {
        if (nums.length == 1) return nums[0];
        int start = 0;
        int end = nums.length - 1;
        while (start < end) {

            if (nums[start] == nums[end]) {
                start++; // conservative approach that ensures we don't accidentally skip over the minimum element.
            } else {
                int mid = start + (end - start) / 2;
                if (nums[mid] > nums[end]) {
                    start = mid + 1;
                } else {
                    end = mid;
                }
            }

        }

        return nums[start];
    }

    public static void main(String[] args) {
        int[] arr = {7, 1, 2, 3, 4, 5, 6};
        findMin(arr);
    }
}