package patterns.slidingwindow.variablesize;

/**
 * Input:
 * S = "abcdebdde", T = "bde"
 * Output: "bcde"
 * Explanation:
 * "bcde" is the answer because it occurs before "bdde" which has the same length.
 * "deb" is not a smaller window because the elements of T in the window must occur in order.
 */
// unresolved
/**
 * Problem: Find the smallest substring of S in which T appears as a subsequence.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every index i where S[i] == T[0], start a greedy match.
 *  - Walk forward through S matching the next unmatched character of T.
 *  - If all of T is matched ending at index j, candidate window is S[i..j].
 *  - Keep the shortest candidate (leftmost on ties).
 * Time: O(|S|^2), Space: O(1)
 * Why not enough: Restarting from every start repeats scanning; forward-then-backward pass skips redundant starts.
 *
 * Approach 2: Two Pointers (forward match, backward shrink)
 * Algorithm:
 *  - Move right forward, advancing tIndex whenever S.charAt(right) == T.charAt(tIndex), until all of T is matched.
 *  - From that right, walk left backward matching T from its last char to find the tightest start.
 *  - If right - left + 1 < minLen, update minLen and result = S.substring(left, right + 1).
 *  - Restart the scan with right = left + 1; repeat until right reaches S.length().
 * Time: O(|S| * |T|), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - T must be a subsequence (order matters, gaps allowed), unlike minimum window substring where order is irrelevant.
 *  - Ties return the leftmost window, so only update on strictly smaller length.
 *  - No window exists: return an empty string.
 *  - A DP over (i, j) with start positions gives O(|S| * |T|) as another option when the scan is hard to get right.
 */
public class MinimumWindowSubsequence  {
    public String minWindow(String S, String T) {
        if (S.isEmpty() || T.isEmpty()) {
            return "";
        }

        /**
         * we can conduct two steps by using two pointers for this probelm:
         * 1. check feasibility from left to right
         * 2. check optimization from right to left
         * we can traverse from left to right, find a possible candidate until reach the first ending character of T
         * eg: for the string s = abcdebdde and t = bde, we should traverse s string until we find first e,
         * i.e. abcde, then traverse back from current "e" to find if we have other combination of bde with smaller
         * length.
         * */
        int right = 0;
        int minLen = Integer.MAX_VALUE;
        String result = "";

        while (right < S.length()) {
            int tIndex = 0;
            // use fast pointer to find the last character of T in S
            while (right < S.length()) {
                if (S.charAt(right) == T.charAt(tIndex)) {
                    tIndex++;
                }
                if (tIndex == T.length()) {
                    break;
                }
                right++;
            }

            // if right pointer is over than boundary
            if (right == S.length()) {
                break;
            }

            // use another slow pointer to traverse from right to left until find first character of T in S
            int left = right;
            tIndex = T.length() - 1;
            while (left >= 0) {
                if (S.charAt(left) == T.charAt(tIndex)) {
                    tIndex--;
                }
                if (tIndex < 0) {
                    break;
                }
                left--;
            }
            // if we found another subsequence with smaller length, update result
            if (right - left + 1 < minLen) {
                minLen = right - left + 1;
                result = S.substring(left, right + 1);
            }
            // WARNING: we have to move right pointer to the next position of left pointer, NOT the next position
            // of right pointer
            right = left + 1;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.printf(new MinimumWindowSubsequence().minWindow("abcdebdde","bcde"));
    }
}
