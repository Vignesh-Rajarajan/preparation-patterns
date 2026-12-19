package patterns.dp.intervaldp;

/**
 * https://leetcode.com/problems/longest-palindromic-substring/
 */
/**
 * Problem: Find the longest palindromic substring of s.
 * https://leetcode.com/problems/longest-palindromic-substring/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate every substring (i, j).
 *  - Check each substring with a two-pointer palindrome test.
 *  - Keep the longest palindrome found.
 * Time: O(n^3), Space: O(1)
 * Why not enough: expand around center is already O(n^2); only the isPalindrome re-checking in the brute force is wasteful.
 *
 * Approach 2: Expand Around Center
 * Algorithm:
 *  - For every index i, expand around (i, i) for odd and (i, i+1) for even length palindromes.
 *  - expandAroundCenter() moves left-- and right++ while s[left] == s[right], then returns s.substring(left+1, right).
 *  - Keep the longer of oddPalindrome / evenPalindrome in longest.
 *  - Return longest.
 * Time: O(n^2), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Manacher's algorithm gives O(n) time, the usual 'can you do better?' follow-up.
 *  - Interval DP alternative: dp[i][j] = s[i] == s[j] && dp[i+1][j-1], O(n^2) space.
 *  - Pitfall: remember both odd (i, i) and even (i, i+1) centres; empty string input.
 *  - Follow-up: return all longest palindromes or count palindromic substrings.
 */
public class LongestPalindromicSubstring {

    public static void main(String[] args) {
        System.out.println(("bananas"));
    }

    public String longestPalindrome(String s) {
        if (s == null || s.length() < 2) {
            return s;
        }
        String longest = "";
        for (int i = 0; i < s.length(); i++) {
            // Check for odd-length palindromes
            String oddPalindrome = expandAroundCenter(s, i, i);
            // Check for even-length palindromes
            String evenPalindrome = expandAroundCenter(s, i, i + 1);

            // Update longest palindrome found so far
            if (oddPalindrome.length() > longest.length()) {
                longest = oddPalindrome;
            }
            if (evenPalindrome.length() > longest.length()) {
                longest = evenPalindrome;
            }
        }
        return longest;
    }

    private String expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        // Return the substring from left+1 to right-1 (since we went one step too far)
        return s.substring(left + 1, right);
    }
}