package patterns.strings;

/**
 * TODO
 * given 2 string s , t we have to find kth character from the string formed by following process lets say x = ""
 * i = 1 append s to x 1 time
 * i = 2 append t to x 2 times
 * i = 3 append s to x 3 times
 * i = 4 append t to x 4 times
 * i = 5 append s to x 5 times
 * and so on
 * <p>
 * you are given k <= 10^16, you have to find kth character from x formed using above process.
 * eg: s = "a", t = "bc", k = 4 ---> given input
 * Output: b
 * (since string x = "abcbcaaabcbcbcbc..... 4th char is b)
 */
/**
 * Problem: Find the k-th character of the string built by appending s once, t twice, s three times, t four times, and so on.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Build the full string by appending s once, t twice, s three times and so on.
 *  - Stop when the length reaches k.
 *  - Return the character at index k-1.
 * Time: O(k), Space: O(k)
 * Why not enough: k can be huge (e.g. 10^9) so building the string is not feasible; skipping whole blocks is O(sqrt(k)).
 *
 * Approach 2: Skip Blocks by Length
 * Algorithm:
 *  - Convert to zero-based: k = k - 1.
 *  - For i = 1, 2, 3...: odd i uses s, even i uses t; block length = i * word.length().
 *  - If the block length is greater than k, return word.charAt(k % word.length()).
 *  - Otherwise subtract the block length from k and continue.
 *  - Return 'x' as a fallback if nothing is found.
 * Time: O(sqrt(k)), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - k is 1-based; convert to 0-based before the modulo.
 *  - Use long for k and block lengths to avoid overflow.
 *  - If k exceeds a given total length, define behaviour instead of returning the 'x' fallback silently.
 *  - Empty s or t makes block lengths 0 - guard against an infinite loop.
 */
public class KthCharacterInString {

    public static char kthCharacter(String s, String t, int k) {
        k = k - 1;
        for (int i = 1; k >= 0; i++) {
            if ((i) % 2 == 1) {//odd s
                int currIdxLen1 = (i) * s.length();
                if (currIdxLen1 > k) { // can't reduce k further
                    return s.charAt(k % s.length());
                } else {
                    k = k - currIdxLen1;
                }
            } else {
                int currIdxLen = (i) * t.length();
                if (currIdxLen > k) { // can't reduce k further
                    return t.charAt(k % t.length());
                } else {
                    k = k - currIdxLen;
                }
            }
        }
        return 'x';
    }
}
