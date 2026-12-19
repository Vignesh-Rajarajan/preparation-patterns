package patterns.arraymatrix;

import java.util.Arrays;
import java.util.Random;

/**
 * https://leetcode.com/problems/shuffle-an-array/
 * Problem: Support reset() to the original array and shuffle() to return a uniformly random permutation.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Copy the array into a list.
 *  - Repeat n times: pick a random index in the list, remove that element and append it to the result.
 * Time: O(n^2) (list removal), Space: O(n)
 * Why not enough: list removal makes it quadratic; Fisher-Yates swaps in O(n).
 *
 * Approach 2: Fisher-Yates Shuffle
 * Algorithm:
 *  - Keep the original in nums; reset() simply returns nums.
 *  - In shuffle(), copy nums into a with Arrays.copyOfRange.
 *  - For j from 1 to a.length-1, pick i = random.nextInt(j + 1).
 *  - Swap a[i] and a[j]; return a.
 * Time: O(n) per shuffle, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Pitfall: using random.nextInt(n) for every swap (instead of j + 1) gives a biased distribution.
 *  - reset() returns the same array reference the caller passed in; defensively copy if the caller may mutate it.
 *  - Verify uniformity: each of the n! permutations must have probability 1 / n!.
 */
public class ShuffleArray {

    private int[] nums;
    private Random random;

    public ShuffleArray(int[] nums) {
        this.nums = nums;
        random = new Random();
    }

    /**
     * Resets the array to its original configuration and return it.
     */
    public int[] reset() {
        return nums;
    }

    /**
     * Returns a random shuffling of the array.
     */
    public int[] shuffle() {

        int[] a = Arrays.copyOfRange(nums, 0, nums.length);
        for (int j = 1; j < a.length; j++) {
            int i = random.nextInt(j + 1);
            swap(a, i, j);
        }
        return a;
    }

    private void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3 };
        ShuffleArray sa = new ShuffleArray(arr);
        System.out.println("After shuffling :" + Arrays.toString(sa.shuffle()));
        System.out.println("Reset : " + Arrays.toString(sa.reset()));
    }
}
