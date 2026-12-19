package patterns.twopointers.inplacemodification;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/move-zeroes/
 * [[4,2,4,0,0,3,0,5,1,0]]
 */
/**
 * https://leetcode.com/problems/move-zeroes/
 * Problem: Move all zeroes to the end of the array while keeping the order of non-zero elements.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Create a new array of the same size.
 *  - Copy all non-zero values in order, then fill the rest with zeros.
 *  - Copy the result back into nums.
 * Time: O(n), Space: O(n)
 * Why not enough: extra array; in-place write pointer needs O(1).
 *
 * Approach 2: Write Pointer Compaction
 * Algorithm:
 *  - Return if nums is null or empty.
 *  - Keep insertPos = 0 as the next slot for a non-zero value.
 *  - For each num in nums, if num != 0, write nums[insertPos++] = num.
 *  - Fill the remaining positions from insertPos to nums.length - 1 with 0.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Minimise the number of writes: swap with the write pointer only when i != insertPos.
 *  - Relative order of non-zero elements must be preserved.
 *  - Variant: move all instances of a given value (Remove Element).
 */
class MoveZeroes {

    public static void main(String[] args) {
        MoveZeroes mz = new MoveZeroes();
        int[] arr = { 0, 1, 0, 3, 12 };
        mz.moveZeroes(arr);
        System.out.println(Arrays.toString(arr));
    }

    public void moveZeroes(int[] nums) {
        if (nums == null || nums.length == 0) {
            return;
        }

        int insertPos = 0;
        for (int num : nums) {
            if (num != 0) {
                nums[insertPos++] = num;
            }
        }

        while (insertPos < nums.length) {
            nums[insertPos++] = 0;
        }
    }
}