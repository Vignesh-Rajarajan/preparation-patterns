package patterns.dp.lcs;

import java.util.Arrays;

// https://leetcode.com/problems/longest-common-subsequence/
/**
 * https://leetcode.com/problems/longest-common-subsequence/
 *
 * Problem: Return the length (or one actual string) of the longest common subsequence of two strings.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Compare the strings from the ends with indices i and j.
 *  - If text1[i] == text2[j], return 1 + recursion on (i-1, j-1).
 *  - Otherwise return the max of recursion on (i-1, j) and (i, j-1).
 *  - Return 0 when either index goes below 0.
 * Time: O(2^(m+n)), Space: O(m+n) recursion stack
 * Why not enough: the same (i, j) pairs are recomputed; the table caches them in O(m * n).
 *
 * Approach 2: Tabulation (longestCommonSubsequence)
 * Algorithm:
 *  - State: dp[i][j] = LCS length of text1[0..i-1] and text2[0..j-1].
 *  - Base case: dp[0][*] = dp[*][0] = 0.
 *  - Transition: if chars match dp[i][j] = 1 + dp[i-1][j-1]; else max(dp[i][j-1], dp[i-1][j]).
 *  - Answer = dp[text1.length()][text2.length()].
 * Time: O(m * n), Space: O(m * n)
 *
 * Approach 3: Tabulation storing strings (longestCommonSubSeqPrint)
 * Algorithm:
 *  - State: dp[i][j] = one LCS string of str1[0..i-1] and str2[0..j-1]; base case is "".
 *  - If chars match, dp[i][j] = dp[i-1][j-1] + str1.charAt(i-1).
 *  - Else dp[i][j] = the longer of dp[i-1][j] and dp[i][j-1].
 *  - Answer = dp[str1.length()][str2.length()].
 * Time: O(m * n * L), Space: O(m * n * L)
 *
 * Approach 4: Memoization (longestCommonSubsequenceTopDown / recursionHelper)
 * Algorithm:
 *  - State: cache[index1][index2] = LCS of text1[0..index1] and text2[0..index2].
 *  - Base case: index1 < 0 or index2 < 0 -> 0.
 *  - If chars match: 1 + recursionHelper(index1-1, index2-1); else max(recursionHelper(index1-1, index2), recursionHelper(index1, index2-1)).
 *  - Answer = recursionHelper(len1-1, len2-1).
 * Time: O(m * n), Space: O(m * n)
 *
 * Follow-ups / Watch out:
 *  - Reconstruct the string: backtrack from dp[m][n] (diagonal on a match, else move toward the larger neighbour) instead of storing strings in every cell (O(m * n * L) memory).
 *  - Space-optimise to two rows (length only); then the actual subsequence needs Hirschberg's algorithm.
 *  - Variants: print all LCS (LongestCommonSubsequencePrintAll), shortest common supersequence, min deletions = m + n - 2 * LCS.
 *  - Null/empty strings return 0; for three strings the table becomes 3D.
 */
public class LongestCommonSubsequence {

    Integer[][] cache;

    public static void main(String[] args) {
        String str1 = "ABCD";
        String str2 = "AEDB";
        System.out.println(longestCommonSubSeqPrint(str1, str2));
    }

    public static int longestCommonSubsequence(String text1, String text2) {
        if (text1 == null || text2 == null) return 0;

        int[][] dp = new int[text1.length() + 1][text2.length() + 1];

        for (int i = 1; i <= text1.length(); i++) {
            for (int j = 1; j <= text2.length(); j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1]; // previously matched characters
                } else {
                    dp[i][j] = Math.max(dp[i][j - 1], dp[i - 1][j]);
                }
            }
        }

        return dp[text1.length()][text2.length()];
    }

    // this prints only one of the longest common subsequences
    private static String longestCommonSubSeqPrint(String str1, String str2) {
        String[][] dp = new String[str1.length() + 1][str2.length() + 1];
        for (String[] strings : dp) {
            Arrays.fill(strings, "");
        }
        for (int i = 1; i <= str1.length(); i++) {
            for (int j = 1; j <= str2.length(); j++) {
                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + str1.charAt(i - 1);
                } else {
                    dp[i][j] = dp[i - 1][j].length() > dp[i][j - 1].length() ? dp[i - 1][j] : dp[i][j - 1];
                }
            }
        }
        return dp[str1.length()][str2.length()];
    }

    public int longestCommonSubsequenceTopDown(String text1, String text2) {
        cache = new Integer[text1.length() + 1][text2.length() + 1];
        return recursionHelper(text1, text2, text1.length() - 1, text2.length() - 1);
    }

    public int recursionHelper(String text1, String text2, int index1, int index2) {
        if (index1 < 0 || index2 < 0) return 0;
        if (cache[index1][index2] != null) return cache[index1][index2];

        if (text1.charAt(index1) == text2.charAt(index2)) {
            return cache[index1][index2] = 1 + recursionHelper(text1, text2, index1 - 1, index2 - 1);
        }
        return cache[index1][index2] = Math.max(recursionHelper(text1, text2, index1 - 1, index2), recursionHelper(text1, text2, index1, index2 - 1));

    }
}


