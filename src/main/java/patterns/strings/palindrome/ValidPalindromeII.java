package patterns.strings.palindrome;

/**
 * https://leetcode.com/problems/valid-palindrome-ii/
 */
/**
 * https://leetcode.com/problems/valid-palindrome-ii/
 * Problem: Check whether s can become a palindrome after deleting at most one character.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Check whether s itself is a palindrome.
 *  - Otherwise, try deleting each index i in turn.
 *  - Check whether the remaining string is a palindrome.
 *  - Return true if any deletion works.
 * Time: O(n^2), Space: O(n)
 * Why not enough: each deletion costs an O(n) palindrome check; two pointers deletes only at the first mismatch.
 *
 * Approach 2: Two Pointers with One Skip
 * Algorithm:
 *  - Set i = 0 and j = s.length() - 1 and move inward while s.charAt(i) == s.charAt(j).
 *  - If i >= j, the string is already a palindrome, return true.
 *  - On the first mismatch, try skipping the left character: isPalindrome(s, i + 1, j).
 *  - Or skip the right character: isPalindrome(s, i, j - 1).
 *  - Return true if either remainder is a palindrome.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Only the first mismatch needs branching: try skipping left or right once.
 *  - Follow-up: at most k deletions needs DP (longest palindromic subsequence).
 *  - Compare cases/punctuation: confirm whether to ignore non-alphanumerics (Valid Palindrome I).
 */
class ValidPalindromeII {

    public static boolean validPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j && s.charAt(i) == s.charAt(j)) {
            i++;
            j--;
        }

        if (i >= j) {
            return true;
        }

        return isPalindrome(s, i + 1, j) || isPalindrome(s, i, j - 1);
    }

    private static boolean isPalindrome(String s, int i, int j) {
        while (i < j) {
            if (s.charAt(i) == s.charAt(j)) {
                i++;
                j--;
            } else {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(validPalindrome("ddeeeef"));
    }
}