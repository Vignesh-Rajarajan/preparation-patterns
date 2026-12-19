package patterns.dp.lcs;

/**
 * https://leetcode.com/problems/maximum-length-of-repeated-subarray/
 *
 * Idea is same as Longest common substring, in case of subsequence only we'll do if(nums1[i-1]!=nums2[j-1])
 */
/**
 * Problem: Find the length of the longest subarray that appears in both nums1 and nums2.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate i over nums1 and j over nums2.
 *  - For each pair, extend k while nums1[i+k] == nums2[j+k].
 *  - Keep the maximum k seen.
 *  - Return it.
 * Time: O(m * n * min(m, n)), Space: O(1)
 * Why not enough: re-compares overlapping runs; the table reuses the diagonal.
 *
 * Approach 2: Tabulation
 * Algorithm:
 *  - State: dp[i][j] = length of the common subarray ending at nums1[i-1] and nums2[j-1].
 *  - Base case: dp[0][*] = dp[*][0] = 0.
 *  - If nums1[i-1] == nums2[j-1]: dp[i][j] = 1 + dp[i-1][j-1]; otherwise 0.
 *  - result = max over all dp[i][j].
 * Time: O(m * n), Space: O(m * n)
 *
 * Follow-ups / Watch out:
 *  - Subarray means contiguous: a mismatch resets dp[i][j] to 0 (unlike LCS).
 *  - Return the subarray itself by remembering where the maximum ended.
 *  - Use a 1D dp iterated from right to left (or a rolling row) for O(min(m, n)) space.
 *  - For large inputs use binary search on the length plus rolling hash (O((m+n) log n)).
 */
public class MaximumLengthRepeatedSubarray {

    public int findLength(int[] nums1, int[] nums2) {
        int[][] dp = new int[nums1.length + 1][nums2.length + 1];

        int result = 0;
        for (int i = 1; i <= nums1.length; i++) {
            for (int j = 1; j <= nums2.length; j++) {
                if (nums1[i - 1] == nums2[j - 1]) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                    result = Math.max(result, dp[i][j]);
                }
            }
        }

        return result;
    }
}
