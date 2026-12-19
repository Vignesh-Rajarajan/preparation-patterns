package patterns.greedy;

/**
 * Problem: Minimum replacements so the string has no 3 contiguous identical letters.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try replacing every subset of positions with the other letter.
 *  - Check each resulting string for three equal consecutive letters.
 *  - Return the smallest subset size that works.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: exponential; each run is handled independently in O(n).
 *
 * Approach 2: Run-Length Greedy
 * Algorithm:
 *  - Return 0 if s is null or shorter than 3.
 *  - Scan s, extending runLength while s.charAt(i) == s.charAt(i + 1).
 *  - Each run needs runLength / 3 changes (one per full group of three).
 *  - Add that to moves and return it.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Why runLength / 3? Changing every third letter breaks the run into pieces of length at most 2; fewer changes cannot do it.
 *  - Replacing a middle letter may be needed so the new letter does not itself create a new triple with neighbors.
 *  - Edge cases: null or short strings, run of exactly 3, 5 or 6, a run adjacent to the other letter.
 *  - Only two letters are allowed here; with a larger alphabet the same counting applies.
 */
public class StringWithout3ConsequitiveLetter {

    // Minimum number of swaps to make string without any instance of 3 contiguous identical letters, swaps permitted a transforms to b and vice versa
    public int solution(String s) {


            // Corner Cases: s === null, s.length < 3 - return 0

            // Observations: for consecutive letter lengths divisible by 3 exactly, replace middle
            // if in between lengths from numbers divisible by 3, then replace the position in the divisible by 3 position
            // e.g. 3 consecutive - replace middle, 4 cons. - replace 3rd, 5 cons. - replace 3rd
            // 6 cons. - turns back in the 3 cons. case, therefore, replace middle

            // Time Complexity: O(n)
            // Space Complexity: O(1)

            if (s == null || s.length() < 3) {
                return 0;
            }
        int moves = 0;
        for (int i = 0 ; i < s.length(); i++) {
            int runLength = 1;
            for (; i + 1 < s.length() && s.charAt(i) == s.charAt(i + 1); i++) {
                runLength++;
            }
            moves += runLength / 3;
        }
        return moves;
    }


}
