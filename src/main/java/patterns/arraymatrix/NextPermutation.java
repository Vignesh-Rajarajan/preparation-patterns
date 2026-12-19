package patterns.arraymatrix;

/**
 * https://leetcode.com/problems/next-permutation
 * https://www.youtube.com/watch?v=LuLCLgMElus
 */
/**
 * https://leetcode.com/problems/next-permutation
 * Problem: Rearrange nums into the next lexicographically greater permutation, in place.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate all permutations of nums and sort them lexicographically.
 *  - Find the position of the current permutation.
 *  - Return the next one (or the first one if current is last).
 * Time: O(n! * n), Space: O(n!)
 * Why not enough: factorial blow-up; the break-point, swap, reverse approach is linear.
 *
 * Approach 2: Break-point, Swap, Reverse
 * Algorithm:
 *  - Scan from i = n-2 down to find idx, the first index with nums[i] < nums[i+1].
 *  - If idx == -1 the array is descending: reverse the whole array and return.
 *  - Scan from the end for the first nums[i] > nums[idx] and swap it with nums[idx].
 *  - Reverse the suffix from idx + 1 to n - 1 using start/end pointers.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Duplicates are fine: the strict nums[i] < nums[i+1] and nums[i] > nums[idx] comparisons handle them.
 *  - Previous permutation is the mirror image (flip the comparisons).
 *  - Descending array wraps around to the smallest permutation; single element array stays unchanged.
 */
public class NextPermutation {
    public void nextPermutation(int[] nums) {
        if (nums.length == 0)
            return;

        //Find the break-point, i:first index i from the back of the given array arr[i] becomes smaller than arr[i+1].
        //For example, if the given array is {2,1,5,4,3,0,0}, the break-point will be index 1(0-based indexing).
        // Here from the back of the array, index 1 is the first index where arr[1] i.e. 1 is smaller than arr[i+1] i.e. 5.
        int idx = -1;
        int n = nums.length;
        // the reason for starting backwards is we need to find a sub-array in descending order
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                idx = i;
                break;
            }
        }

        if (idx == -1) {
            //If such a break-point does not exist i.e. if the array is sorted in decreasing order,
            // the given permutation is the last one in the sorted order of all possible permutations.
            // So, the next permutation must be the first i.e. the permutation in increasing order.
            //So, in this case, we will reverse the whole array and will return it as our answer.
            for (int i = 0; i < n / 2; i++) {
                swap(nums, i, n - i - 1);
            }
            return;
        }

        //Find the smallest number i.e. > arr[i] and in the right half of index i
        // (i.e. from index i+1 to n-1) and swap it with arr[i].
        for (int i = n - 1; i >= idx; i--) {
            if (nums[i] > nums[idx]) {
                swap(nums, i, idx);
                break;
            }
        }

        //Reverse the entire right half(i.e. from index i+1 to n-1) of index i. And finally, return the array.
        int start = idx + 1;
        int end = n - 1;
        while (start < end) {
            swap(nums, start, end);
            start++;
            end--;
        }
        return;

    }

    void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }


}
