package patterns.dp.lcs;

/**
 * Problem: Find the length of the longest contiguous substring common to str1 and str2.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate through str1 with an index i from 0 to m-1.
 *  - For each i, iterate through str2 with an index j from 0 to n-1.
 *  - While str1[i + k] == str2[j + k], extend k and update the maximum length.
 *  - Return the maximum length.
 * Time: O(m * n * min(m, n)), Space: O(1)
 * Why not enough: re-compares overlapping characters; the table reuses the previous diagonal.
 *
 * Approach 2: Tabulation
 * Algorithm:
 *  - State: T[i][j] = length of the common substring ending exactly at str1[i-1] and str2[j-1].
 *  - Base case: T[0][*] = T[*][0] = 0.
 *  - If chars match, T[i][j] = T[i-1][j-1] + 1; otherwise it stays 0 (substring must be contiguous).
 *  - Keep max = max(max, T[i][j]); answer = max.
 * Time: O(m * n), Space: O(m * n)
 *
 * Follow-ups / Watch out:
 *  - Print the substring: remember the end index where max improves and slice max characters.
 *  - Substring vs subsequence: a mismatch resets the cell to 0, no max of neighbours.
 *  - Space: keep a single row (iterate j backwards) to get O(min(m, n)).
 *  - Faster options for large inputs: suffix automaton / suffix array, or binary search on length with rolling hash.
 */
public class LongestCommonSubstring {

    public static void main(String args[]) {
        LongestCommonSubstring lcs = new LongestCommonSubstring();
        char str1[] = "abcdef".toCharArray();
        char str2[] = "zcdemf".toCharArray();
        System.out.println(lcs.longestCommonSubstring(str1, str2));
    }

    public int longestCommonSubstring(char str1[], char str2[]) {
        int[][] T = new int[str1.length + 1][str2.length + 1];

        int max = 0;
        for (int i = 1; i <= str1.length; i++) {
            for (int j = 1; j <= str2.length; j++) {
                if (str1[i - 1] == str2[j - 1]) {
                    T[i][j] = T[i - 1][j - 1] + 1;
                    max = Math.max(max, T[i][j]);
                }
            }
        }

        return max;
    }

}