package patterns.dp.lcs;

// https://leetcode.com/problems/distinct-subsequences/
// tricky
/**
 * Problem: Count the distinct subsequences of s that equal t.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Match t against s from the ends with indices i and j.
 *  - If the characters are equal, count both using it (i-1, j-1) and skipping it (i-1, j).
 *  - If they differ, only skip s[i]: (i-1, j).
 *  - Base cases: j < 0 -> 1 (t fully matched), i < 0 -> 0.
 * Time: O(2^m), Space: O(m) recursion stack
 * Why not enough: exponential on repeated characters; (i, j) pairs are cached in the table.
 *
 * Approach 2: Memoization (numDistinct / recursionHelper)
 * Algorithm:
 *  - State: cache[idx1][idx2] = ways s[0..idx1] contains t[0..idx2] as a subsequence.
 *  - Base case: idx2 < 0 -> 1; idx1 < 0 -> 0.
 *  - If chars match: recursionHelper(idx1-1, idx2-1) + recursionHelper(idx1-1, idx2); else recursionHelper(idx1-1, idx2).
 *  - Answer = recursionHelper(s.length()-1, t.length()-1).
 * Time: O(m * n), Space: O(m * n)
 *
 * Approach 3: Tabulation (numDistinctTopDown)
 * Algorithm:
 *  - State: dp[i][j] = ways s[0..i-1] contains t[0..j-1].
 *  - Base case: dp[i][0] = 1 (empty t matches once).
 *  - If chars match dp[i][j] = dp[i-1][j-1] + dp[i-1][j]; else dp[i-1][j].
 *  - Answer = dp[s.length()][t.length()].
 * Time: O(m * n), Space: O(m * n)
 *
 * Follow-ups / Watch out:
 *  - Base cases: empty t matches exactly once (dp[i][0] = 1); empty s with non-empty t gives 0.
 *  - If t is longer than s the answer is 0.
 *  - Counts can overflow int on long strings (LeetCode guarantees fit, but intermediate states may not) - consider long or modulo.
 *  - Space optimise to 1D by iterating j from right to left.
 */
public class NumberOfDistinctSubSequence {
    public int numDistinct(String s, String t) {
        Integer[][] cache = new Integer[s.length()][t.length()];
        return recursionHelper(s, t, s.length() - 1, t.length() - 1, cache);
    }

    public int recursionHelper(String s, String t, int idx1, int idx2, Integer[][] cache) {
        if (idx2 < 0) {
            return 1;
        }
        if (idx1 < 0) {
            return 0;
        }
        if (cache[idx1][idx2] != null) {
            return cache[idx1][idx2];
        }

        // if both chars are same we skip both, and also we explore by skipping the source index to find the target char elsewhere
        if (s.charAt(idx1) == t.charAt(idx2)) {
            return cache[idx1][idx2] = recursionHelper(s, t, idx1 - 1, idx2 - 1, cache)
                    + recursionHelper(s, t, idx1 - 1, idx2, cache);
        }
        return cache[idx1][idx2] = recursionHelper(s, t, idx1 - 1, idx2, cache);
    }

    /**
     * Copy the recurrence relation into tabulation that's all is the trick
     */
    public int numDistinctTopDown(String s, String t) {

        int[][] dp = new int[s.length() + 1][t.length() + 1];

        // the first row must be filled with 1.
        // That's because the empty string is a subsequence of any string but only 1 time.
        // which is nothing but if (idx2 < 0) in the above recursion
        for (int i = 0; i <= s.length(); i++) {
            dp[i][0] = 1;
        }

        for (int i = 1; i <= s.length(); i++) {
            for (int j = 1; j <= t.length(); j++) {

                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + dp[i - 1][j];
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        return dp[s.length()][t.length()];
    }
}
