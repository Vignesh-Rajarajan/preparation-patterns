package patterns.dp.lcs;

import java.util.Arrays;

/**
 * http://www.geeksforgeeks.org/check-whether-a-given-string-is-an-interleaving-of-two-other-given-strings-set-2/
 *
 * Problem: Check whether s3 is formed by interleaving s1 and s2, preserving each string's character order.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Quick reject if len(s1) + len(s2) != len(s3).
 *  - Recurse with pointers i (s1), j (s2); k = i + j is the position in s3.
 *  - If s3[k] == s1[i], try advancing i; if s3[k] == s2[j], try advancing j.
 *  - Return true when both strings are consumed together with s3.
 * Time: O(2^(m+n)), Space: O(m+n) recursion stack
 * Why not enough: when both characters match s3[k] it branches twice; (i, j) is cached in the table.
 *
 * Approach 2: Tabulation (isInterleave(s1, s2, s3))
 * Algorithm:
 *  - Return false if m + n != s3.length().
 *  - State: dp[i][j] = s3[0..i+j-1] is an interleaving of s1[0..i-1] and s2[0..j-1]; base case dp[0][0] = true.
 *  - Fill first column/row by matching only s1 (or s2) against s3.
 *  - dp[i][j] = true if (s1[i-1] == s3[i+j-1] && dp[i-1][j]) or (s2[j-1] == s3[i+j-1] && dp[i][j-1]).
 *  - Answer = dp[m][n].
 * Time: O(m * n), Space: O(m * n)
 *
 * Approach 3: Memoization (isInterleaveRecursive / isInterleave with indices)
 * Algorithm:
 *  - State: memo[i][j] = can s1[i..] and s2[j..] interleave to form s3[k..] (k = i + j).
 *  - Base case: i == s1.length() -> s2.substring(j) equals s3.substring(k); j == s2.length() -> same with s1.
 *  - Transition: (s3[k] == s1[i] && solve(i+1, j)) || (s3[k] == s2[j] && solve(i, j+1)).
 *  - Answer = isInterleave(s1, 0, s2, 0, s3, 0, memo).
 * Time: O(m * n), Space: O(m * n)
 *
 * Follow-ups / Watch out:
 *  - The length check is required first; otherwise index k can run off s3.
 *  - Both branches can be valid when characters repeat, so a greedy pick is wrong.
 *  - The memo version compares substrings with equals at the base case, which costs O(n); an index compare would avoid copying.
 *  - Space optimise to a single row of size n + 1; generalising to k strings makes the state k-dimensional.
 */
public class TwoStringInterleavingToFormThird {

    public boolean isInterleave(String s1, String s2, String s3) {
        int m = s1.length();
        int n = s2.length();
        if (m + n != s3.length()) return false;
        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[0][0] = true;
        for (int i = 1; i <= m; i++) {
            if (dp[i - 1][0] && s1.charAt(i - 1) == s3.charAt(i - 1)) {
                dp[i][0] = true;
            }
        }
        for (int i = 1; i <= n; i++) {
            if (dp[0][i - 1] && s2.charAt(i - 1) == s3.charAt(i - 1)) {
                dp[0][i] = true;
            }
        }
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s3.charAt(i + j - 1) && dp[i - 1][j]) {
                    dp[i][j] = true;
                }
                if (s2.charAt(j - 1) == s3.charAt(i + j - 1) && dp[i][j - 1]) {
                    dp[i][j] = true;
                }
            }
        }
        return dp[m][n];
    }

    public static void main(String args[]) {
        String str1 = "aab";
        String str2 = "axy";
        String str3 = "aaxaby";
        TwoStringInterleavingToFormThird sti = new TwoStringInterleavingToFormThird();
        System.out.println(sti.isInterleave(str1, str2, str3));
    }

	public boolean isInterleave(String s1, int i, String s2, int j, String s3, int k, Integer[][] memo) {
		if (i == s1.length()) {
			return s2.substring(j).equals(s3.substring(k));
		}
		if (j == s2.length()) {
			return s1.substring(i).equals(s3.substring(k));
		}
		if (memo[i][j] !=null) {
			return memo[i][j] == 1;
		}
		boolean ans = s3.charAt(k) == s1.charAt(i) && isInterleave(s1, i + 1, s2, j, s3, k + 1, memo)
				|| s3.charAt(k) == s2.charAt(j) && isInterleave(s1, i, s2, j + 1, s3, k + 1, memo);

		memo[i][j] = ans ? 1 : 0;
		return ans;
	}
	public boolean isInterleaveRecursive(String s1, String s2, String s3) {
		if (s1.length() + s2.length() != s3.length()) {
			return false;
		}
		Integer[][] memo= new Integer[s1.length()][s2.length()];

		return isInterleave(s1, 0, s2, 0, s3, 0, memo);
	}
}
