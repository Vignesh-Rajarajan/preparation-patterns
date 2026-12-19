package patterns.dp.intervaldp;

/**
 * revise
 * https://leetcode.com/problems/palindrome-partitioning-ii
 */
/**
 * Problem: Minimum cuts needed to partition a string into palindromic substrings.
 * https://leetcode.com/problems/palindrome-partitioning-ii
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try every prefix s[idx..i] that is a palindrome.
 *  - Recursively compute the minimum cuts for the rest of the string.
 *  - Take the minimum over all palindromic prefixes plus 1 cut.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: the same suffix is solved repeatedly, and isPalindrome is recomputed each time.
 *
 * Method: minCutPalindromicSubstringVariant()   (Expand Around Center DP)
 * Algorithm:
 *  - State: cutsDp[j] = min cuts for s[0..j]; init cutsDp[i] = i (worst case).
 *  - For each center (mid, mid) and (mid, mid+1), expand while s[i] == s[j].
 *  - Update cutsDp[j] = min(cutsDp[j], i == 0 ? 0 : cutsDp[i-1] + 1).
 *  - Answer: cutsDp[n-1].
 * Time: O(n^2), Space: O(n)
 *
 * Method: minCut()   (Tabulation)
 * Algorithm:
 *  - State: dp[i] = min partitions of s[i..n-1]; dp[n] = 0.
 *  - Transition: for i from n-1 to 0, min over j with isPalindrome(s, i, j) of 1 + dp[j+1].
 *  - Answer: dp[0] - 1 (partitions minus one = cuts).
 * Time: O(n^3), Space: O(n)
 *
 * Method: minCutRecursive()   (Memoization)
 * Algorithm:
 *  - State: cache[idx] = min partitions of s[idx..].
 *  - Base: idx >= s.length() returns 0.
 *  - Transition: min over i with isPalindrome(s, idx, i) of 1 + recursionHelper(i+1).
 *  - Answer: recursionHelper(s, 0, cache) - 1.
 * Time: O(n^3), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Precompute a boolean isPal[i][j] table in O(n^2) so the partitioning DP becomes O(n^2) (minCut here is O(n^3) because of isPalindrome).
 *  - Follow-up: return the actual partitions (Palindrome Partitioning I uses backtracking).
 *  - Pitfall: the answer is partitions - 1 for the tabulation / recursive versions; a palindrome string needs 0 cuts.
 *  - Edge case: empty or single character string returns 0.
 */
public class PalindromePartitioningII {


    public static int minCutPalindromicSubstringVariant(String s) {
        int[] cutsDp = new int[s.length()];
        for (int i = 1; i < s.length(); i++) {
            cutsDp[i] = i;
        }

        for (int mid = 0; mid < s.length(); mid++) {
            findMin(mid, mid, cutsDp, s);
            findMin(mid, mid + 1, cutsDp, s);
        }

        return cutsDp[s.length() - 1];
    }

    public static void findMin(int start, int end, int[] cutsDp, String s) {
        for (int i = start, j = end; i >= 0 && j < s.length() && s.charAt(i) == s.charAt(j); i--, j++) {
            int newCut = i == 0 ? 0 : cutsDp[i - 1] + 1;
            cutsDp[j] = Math.min(cutsDp[j], newCut);
        }
    }

    public static void main(String[] args) {
        minCutPalindromicSubstringVariant("nooradars");
    }

    public int minCut(String s) {
        int[] dp = new int[s.length() + 1];
        for (int i = s.length() - 1; i >= 0; i--) {
            int minCost = Integer.MAX_VALUE;

            for (int j = i; j < s.length(); j++) {
                if (isPalindrome(s, i, j)) {
                    int cost = 1 + dp[j + 1];
                    minCost = Math.min(minCost, cost);
                }
            }

            dp[i] = minCost;
        }

        return dp[0] - 1;
    }

    public int minCutRecursive(String s) {
        Integer[] cache = new Integer[s.length() + 1];
        return recursionHelper(s, 0, cache) - 1;
    }

    int recursionHelper(String s, int idx, Integer[] cache) {
        if (idx >= s.length()) {
            return 0;
        }
        if (cache[idx] != null) {
            return cache[idx];
        }
        int result = Integer.MAX_VALUE;
        for (int i = idx; i < s.length(); i++) {

            if (isPalindrome(s, idx, i)) {
                int cost = 1 + recursionHelper(s, i + 1, cache);
                result = Math.min(result, cost);
            }
        }

        return cache[idx] = result;
    }

    public boolean isPalindrome(String s, int start, int end) {
        if (start > end) return false;

        while (start < end) {
            if (s.charAt(start) != s.charAt(end)) return false;

            start++;
            end--;
        }

        return true;

    }
}
