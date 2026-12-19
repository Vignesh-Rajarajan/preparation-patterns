package patterns.twopointers.converging;

/**
 * https://leetcode.com/problems/squares-of-a-sorted-array
 */
/**
 * https://leetcode.com/problems/squares-of-a-sorted-array
 * Problem: Return the squares of a sorted array in sorted order.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Square every element into a new array.
 *  - Sort the new array.
 *  - Return it.
 * Time: O(n log n), Space: O(n)
 * Why not enough: ignores the fact that the input is already sorted; two pointers merge in O(n).
 *
 * Approach 2: Two Pointers Filling from the End
 * Algorithm:
 *  - Create result[] and set i = 0, j = nums.length - 1 and k = nums.length - 1.
 *  - While i <= j, compare nums[i] * nums[i] and nums[j] * nums[j].
 *  - Write the larger square to result[k--] and move the corresponding pointer (j-- or i++).
 *  - If they are equal, write the square (twice when room is left) and move both pointers.
 *  - Return result.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - The largest square is always at one of the two ends (negative or positive extremes).
 *  - If i == j write the square once; the equal-case branch writes twice only when room is left.
 *  - Follow-up: in-place is hard because values arrive in descending order.
 */
public class SortedSquares {
    // Input: [-7,-3,2,3,11]
    // Output: [4,9,9,49,121]
    public int[] sortedSquares(int[] nums) {

        int[] result = new int[nums.length];

        int i = 0;
        int j = nums.length - 1;
        int k = nums.length - 1;
        while (i <= j) {

            if (nums[i] * nums[i] < nums[j] * nums[j]) {
                result[k--] = nums[j] * nums[j];
                j--;
            } else if (nums[i] * nums[i] > nums[j] * nums[j]) {
                result[k--] = nums[i] * nums[i];
                i++;
            } else {
                result[k--] = nums[i] * nums[i];
                if (k >= 0) result[k--] = nums[i] * nums[i];
                i++;
                j--;
            }
        }

        return result;
    }
}