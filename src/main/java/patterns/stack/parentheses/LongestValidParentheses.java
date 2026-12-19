package patterns.stack.parentheses;

/**
 * https://leetcode.com/problems/longest-valid-parentheses/submissions/
 */
/**
 * https://leetcode.com/problems/longest-valid-parentheses/submissions/
 *
 * Problem: Length of the longest valid (well-formed) parentheses substring.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each start i from 0 to n-1, keep a balance counter.
 *  - Extend j; +1 for "(" and -1 for ")".
 *  - Break if the balance becomes negative.
 *  - When balance is 0, update maxLen with j - i + 1.
 * Time: O(n^2), Space: O(1)
 * Why not enough: Quadratic; the two-pass counter does it in linear time.
 *
 * Approach 2: Two Pass Counting
 * Algorithm:
 *  - Left to right: count open and close; when open == close update maxLen = Math.max(open + close, maxLen).
 *  - If close > open, reset both counters.
 *  - Right to left: repeat, but reset when open > close.
 *  - Return maxLen.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - A stack of indices or DP are common alternatives.
 *  - Resetting counters when close > open (and open > close on the reverse pass) is easy to forget.
 *  - Return the substring itself by tracking its start.
 *  - Strings like "()(()" show why the reverse pass is needed.
 */
public class LongestValidParentheses {

    public int longestValidParentheses(String s) {

        int open = 0;
        int close = 0;
        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                open++;
            } else {
                close++;
            }

            if (open == close) {
                maxLen = Math.max(open + close, maxLen);
            }
            if (close > open) {
                open = 0;
                close = 0;
            }
        }
        open = 0;
        close = 0;
        for (int i = s.length() - 1; i >= 0; i--) {

            if (s.charAt(i) == '(') {
                open++;
            } else {
                close++;
            }

            if (open == close) {
                maxLen = Math.max(open + close, maxLen);
            }
            if (open > close) {
                open = 0;
                close = 0;
            }
        }

        return maxLen;
    }
}
