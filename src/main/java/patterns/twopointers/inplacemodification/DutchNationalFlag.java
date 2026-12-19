package patterns.twopointers.inplacemodification;

/**
 * https://leetcode.com/problems/sort-colors/
 */
/**
 * https://leetcode.com/problems/sort-colors/
 * Problem: Sort an array containing only 0s, 1s and 2s in place.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Count the 0s, 1s and 2s in one pass.
 *  - Overwrite the array with that many 0s, then 1s, then 2s.
 * Time: O(n), Space: O(1)
 * Why not enough: two passes (counting plus overwrite); the three pointer version is one pass, and counting does not work when elements are objects with attached data.
 *
 * Approach 2: Three Pointers (Dutch National Flag)
 * Algorithm:
 *  - Keep nextRed = 0, nextBlue = nums.length - 1 and current = 0.
 *  - While current <= nextBlue: if nums[current] == 0, swap with nextRed, then nextRed++ and current++.
 *  - If nums[current] == 1, just current++.
 *  - If nums[current] == 2, swap with nextBlue and nextBlue-- (do not advance current).
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - After swapping with nextBlue do NOT advance current - the swapped-in value is unchecked.
 *  - After swapping with nextRed advancing current is safe because it holds a 1.
 *  - Follow-up: generalise to k colors (counting sort or repeated partition).
 *  - Alternatively use Arrays.sort, but the problem forbids the library sort.
 */
class DutchNationalFlag {
    public void sortColors(int[] nums) {
        // Pointer for where the next Red (0) should go
        int nextRed = 0;

        // Pointer for where the next Blue (2) should go
        int nextBlue = nums.length - 1;

        // The explorer/scanner moving through the array
        int current = 0;

        while (current <= nextBlue) {
            if (nums[current] == 0) {
                swap(nums, current, nextRed);
                nextRed++;
                current++;
            } else if (nums[current] == 1) {
                // White is already in the "middle," just skip it
                current++;
            } else { // nums[current] == 2
                swap(nums, current, nextBlue);
                nextBlue--;
                // Stay at 'current' to inspect the mystery swap
            }
        }
    }

    public void swap(int[] arr, int i, int j) {
        int temp = arr[j];
        arr[j] = arr[i];
        arr[i] = temp;
    }
}