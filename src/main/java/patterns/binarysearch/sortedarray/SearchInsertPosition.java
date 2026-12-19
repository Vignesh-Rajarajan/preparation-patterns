package patterns.binarysearch.sortedarray;

/**
 * https://leetcode.com/problems/search-insert-position/
 */
/**
 * https://leetcode.com/problems/search-insert-position/
 * Problem: Return the index of target in a sorted array, or where it would be inserted.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate through the array with an index i from 0 to n-1.
 *  - Return i at the first element with nums[i] >= target.
 *  - If no such element exists, return n.
 * Time: O(n), Space: O(1)
 * Why not enough: the array is sorted, so O(log n) binary search applies.
 *
 * Approach 2: Binary Search (Lower Bound)
 * Algorithm:
 *  - Set left = 0 and right = nums.length (insert position may be after the last element).
 *  - While left < right, compute mid = left + (right - left) / 2.
 *  - If nums[mid] >= target set right = mid; otherwise left = mid + 1.
 *  - Return left.
 * Time: O(log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Target larger than all elements returns n (hence right = nums.length) and smaller than all returns 0.
 *  - With duplicates, this lower bound returns the first position of target; an upper bound variant gives the last + 1.
 *  - Empty array returns 0.
 */
public class SearchInsertPosition {

    public int searchInsert(int[] nums, int target) {
        int left = 0;
        //Also notice that the input target might be larger than all elements in nums and therefore needs to placed at the end of the array.
        // That's why we should initialize right = len(nums) instead of right = len(nums) - 1.
        int right = nums.length;  // search space is [0, len] since insert index could be after last element

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] >= target) right = mid;
            else left = mid + 1;
        }

        return left;
    }
}
