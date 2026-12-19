package patterns.greedy;

/**
 * https://leetcode.com/problems/non-decreasing-array/description/
 *
 * tricky
 */
/**
 * https://leetcode.com/problems/non-decreasing-array/description/
 * Problem: Check whether the array can become non-decreasing by modifying at most one element.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each index i, try changing nums[i] to nums[i - 1], to nums[i + 1], or leave it.
 *  - After each trial check whether the whole array is non-decreasing.
 *  - Return true if any single modification works.
 * Time: O(n^2), Space: O(1)
 * Why not enough: re-checks the array for every candidate; one pass decides locally.
 *
 * Approach 2: Greedy Single Pass
 * Algorithm:
 *  - Scan i from 1 while count <= 1.
 *  - On a violation nums[i - 1] > nums[i], do count++.
 *  - If i - 2 < 0 or nums[i - 2] <= nums[i], lower nums[i - 1] = nums[i].
 *  - Otherwise raise nums[i] = nums[i - 1]; return count <= 1.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Why look at nums[i - 2]? It decides whether to lower nums[i - 1] (keeps the prefix as small as possible) or raise nums[i].
 *  - Always prefer lowering nums[i - 1] when allowed because that keeps later elements easier to satisfy.
 *  - Edge cases: violation at index 1, length <= 2, two separate violations (false).
 *  - The code modifies the input array.
 */
class NonDecreasingArray {
    /**
     * Whenever we encounter a violation at a particular index i, we need to check what modification we can make to make the array sorted
     * [3,4,5,3,6,8]
     * In the example above, we consider the numbers 4, 5, 3 for deciding on how to fix the violation or.
     * In this case, the correct modification is to change the number 3 to 5.
     * If we change 5 to 3, then we won't be fixing the violation because the resulting array would be 3, 4, 3, 3, 6, 8.
     * The basic decision-making process for fixing a violation is listed below.
     * Without considering the number at the index i - 2, we won't be able to choose between updating nums[i] or nums[i - 1]
     *
     * in the example above nums[i-2] <= nums[i] so there's no point in changing nums[i-1] to nums[i] (i.e 5 to 3)
     * so we change the nums[i] to nums[i-1] (i.e 3 to 5)
     *
     * @param nums
     * @return
     */
    public boolean checkPossibility(int[] nums) {

        int count = 0;
        for (int i = 1; i < nums.length && count <= 1; i++) {
            if (nums[i - 1] > nums[i]) {
                count++;
                if ((i - 2 < 0) || nums[i - 2] <= nums[i]) {
                    nums[i - 1] = nums[i];
                } else {
                    nums[i] = nums[i - 1];
                }
            }
        }
        return count <= 1;
    }

    public static void main(String[] args) {
        // 1,4,2,3
        //        //3,4,2,3
        int[] nums = {7, 8, 2, 3};
        NonDecreasingArray nda = new NonDecreasingArray();
        System.out.println(nda.checkPossibility(nums));
    }
}
