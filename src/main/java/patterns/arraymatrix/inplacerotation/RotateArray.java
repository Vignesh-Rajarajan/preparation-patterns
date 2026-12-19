package patterns.arraymatrix.inplacerotation;

/**
 * https://leetcode.com/problems/rotate-array/
 * Problem: Rotate nums to the right by k steps in place.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Normalise k %= n.
 *  - Repeat k times: save the last element, shift all others right by one, place the saved element at index 0.
 * Time: O(n * k), Space: O(1)
 * Why not enough: too slow for large k; an extra array is O(n) space, three reversals are both O(n) and O(1).
 *
 * Approach 2: Three Reversals
 * Algorithm:
 *  - Normalise k %= nums.length.
 *  - reverse(nums, 0, nums.length - 1) to reverse the whole array.
 *  - reverse(nums, 0, k - 1) to restore the first k elements.
 *  - reverse(nums, k, nums.length - 1) to restore the rest.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Normalise k with k %= n first; k = 0 or k multiple of n is a no-op, and n = 0 would divide by zero.
 *  - Cyclic replacement (juggling by gcd) is another O(1) space method.
 *  - Left rotation is the same with k replaced by n - k.
 */
public class RotateArray {
    public void rotate(int[] nums, int k) {
        k %= nums.length;
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);
    }

    public void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}