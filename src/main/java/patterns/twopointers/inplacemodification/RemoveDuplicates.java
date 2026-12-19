package patterns.twopointers.inplacemodification;

/**
 * https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 */
/**
 * https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 * Problem: Remove duplicates from a sorted array in place and return the new length.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Insert every element into a LinkedHashSet to drop duplicates.
 *  - Copy the set contents back into the array.
 *  - Return the set size.
 * Time: O(n), Space: O(n)
 * Why not enough: uses extra space; sorted input lets two pointers do it in place.
 *
 * Approach 2: Slow-Fast Pointers
 * Algorithm:
 *  - Return 0 for null/empty input and place nums[0] at index i = 0 (i becomes 1).
 *  - Loop j from 1 to nums.length - 1.
 *  - If nums[j] != nums[j - 1], copy nums[i++] = nums[j].
 *  - Return i as the count of unique elements.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Only valid because the array is sorted, so duplicates are adjacent.
 *  - Variant: allow at most two copies - compare with nums[i - 2] instead of nums[j - 1].
 *  - The elements after the returned length are irrelevant, no need to clear them.
 *  - Empty array returns 0.
 */
class RemoveDuplicates {

    public int removeDuplicates(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int i = 0;
        nums[i++] = nums[0];
        for (int j = 1; j < nums.length; j++) {
            if (nums[j] != nums[j - 1]) {
                nums[i++] = nums[j];
            }
        }
        return i;
    }

    public static void main(String[] args) {
        RemoveDuplicates removeDuplicates = new RemoveDuplicates();
        int[] nums = {1, 1, 2};
        removeDuplicates.removeDuplicates(nums);
    }
}