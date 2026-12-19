package patterns.dp.lcs;

import java.util.*;

//  The problem is that your DP approach only keeps one possible LCS string at each cell,
//  but for all longest common subsequences, we need to maintain all possible strings
/**
 * Problem: Return all distinct longest common subsequences of str1 and str2 (sorted).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate every subsequence of str1 (2^m of them).
 *  - Keep only those that are also a subsequence of str2.
 *  - Track the maximum length found and collect all subsequences of that length in a set.
 *  - Return the sorted set.
 * Time: O(2^m * n), Space: O(2^m)
 * Why not enough: exponential; the DP only builds strings along optimal paths.
 *
 * Approach 2: Tabulation with sets of strings
 * Algorithm:
 *  - State: dp[i][j] = set of all LCS strings of str1[0..i-1] and str2[0..j-1].
 *  - Base case: dp[0][j] and dp[i][0] contain only "".
 *  - If chars match, append str1.charAt(i-1) to every string in dp[i-1][j-1].
 *  - Else take the set (dp[i-1][j] or dp[i][j-1]) with longer strings via getLengthOfAnyString; if equal, union both.
 *  - Answer = sorted list of dp[str1.length()][str2.length()].
 * Time: O(m * n * K * L) (K = number of LCS, L = LCS length), Space: O(m * n * K * L)
 *
 * Follow-ups / Watch out:
 *  - The number of distinct LCS strings can itself be exponential, so output size (not the table) may dominate.
 *  - If only the count is needed, store counts instead of sets (subtract the overlapping case when up and left tie).
 *  - Alternative to storing sets in every cell: compute the length table, then DFS back from (m, n) collecting strings.
 *  - Use a Set to deduplicate; the answer must be sorted, as the code does.
 */
public class LongestCommonSubsequencePrintAll {
    public List<String> all_longest_common_subsequences(String str1, String str2) {
        Set<String>[][] dp = new HashSet[str1.length() + 1][str2.length() + 1];

        // Initialize with empty sets
        for (int i = 0; i <= str1.length(); i++) {
            for (int j = 0; j <= str2.length(); j++) {
                dp[i][j] = new HashSet<>();
                if (i == 0 || j == 0) dp[i][j].add(""); // base case
            }
        }

        // Fill the dp table
        for (int i = 1; i <= str1.length(); i++) {
            for (int j = 1; j <= str2.length(); j++) {
                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    // Add current char to all sequences from dp[i-1][j-1]
                    for (String prev : dp[i - 1][j - 1]) {
                        dp[i][j].add(prev + str1.charAt(i - 1));
                    }
                    continue;
                }
                // Take the longer sequences
                if (getLengthOfAnyString(dp[i - 1][j]) > getLengthOfAnyString(dp[i][j - 1])) {
                    dp[i][j].addAll(dp[i - 1][j]);
                } else if (getLengthOfAnyString(dp[i][j - 1]) > getLengthOfAnyString(dp[i - 1][j])) {
                    dp[i][j].addAll(dp[i][j - 1]);
                } else {
                    // If lengths are equal, take both
                    dp[i][j].addAll(dp[i - 1][j]);
                    dp[i][j].addAll(dp[i][j - 1]);
                }

            }
        }
        List<String> result = new ArrayList<>(dp[str1.length()][str2.length()]);
        Collections.sort(result);
        return result;
    }

    private int getLengthOfAnyString(Set<String> set) {
        if (set.isEmpty()) return 0;
        return set.iterator().next().length(); // All strings in a cell have same length
    }

}
