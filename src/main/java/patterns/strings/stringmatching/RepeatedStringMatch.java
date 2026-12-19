package patterns.strings.stringmatching;

//https://leetcode.com/problems/repeated-string-match/
/**
 * https://leetcode.com/problems/repeated-string-match/
 * Problem: Find the minimum number of times base must be repeated so that target is a substring of it.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Repeat base k times for k = 1, 2, ... .
 *  - Check whether target is a substring using indexOf.
 *  - Stop at the first k that works.
 *  - Give up after k exceeds a bound (about target.length() / base.length() + 2) and return -1.
 * Time: O(k * n * m), Space: O(k * n)
 * Why not enough: rechecking every k from scratch is wasteful; only the minimum k and k+1 need testing.
 *
 * Approach 2: Repeat and Substring Check
 * Algorithm:
 *  - Start with repeatCount = 1 and repeated = new StringBuilder(base).
 *  - Append base while repeated.length() < target.length(), incrementing repeatCount.
 *  - If repeated.indexOf(target) >= 0, return repeatCount.
 *  - Append base once more (to cover a wrap-around match) and check again, returning repeatCount + 1 on success.
 *  - Otherwise return -1.
 * Time: O(n * m), Space: O(n + m)
 *
 * Follow-ups / Watch out:
 *  - Only repeatCount and repeatCount + 1 can possibly work; beyond that the pattern would already have appeared.
 *  - If base lacks a character of target, the answer is -1 immediately.
 *  - Follow-up: avoid building the long string using KMP over virtual wrap-around indexing.
 */
public class RepeatedStringMatch {
    //The logic is based on the idea that for a string B to be composed from repeated A,
    // we may need to repeat A several times. The maximum number of repetitions needed to check is when:
    //We build a repeated A such that its length ≥ B.length()
    //Then do one more repetition (A appended one more time), and check again
    //This is because the start of B could overlap the end of one repetition and the beginning of another.
    public int repeatedStringMatch(String base, String target) {
        // Start with one repetition
        int repeatCount = 1;

        // Build a string by repeating 'base' until it is at least as long as 'target'
        StringBuilder repeated = new StringBuilder(base);
        while (repeated.length() < target.length()) {
            repeated.append(base);
            repeatCount++;
        }

        // Check if 'target' is a substring of the current repeated string
        if (repeated.indexOf(target) >= 0) {
            return repeatCount;
        }

        // Try one more repetition in case the match wraps around to the next copy
        repeated.append(base);
        if (repeated.indexOf(target) >= 0) {
            return repeatCount + 1;
        }

        // 'target' is not found even after adding one more repetition
        return -1;
    }
}
