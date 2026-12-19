package patterns.backtracking;

//https://leetcode.com/problems/splitting-a-string-into-descending-consecutive-values
/**
 * https://leetcode.com/problems/splitting-a-string-into-descending-consecutive-values
 * Problem: Check whether a digit string can be split into at least two parts whose values are strictly descending by 1.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try every way to cut the string into at least two non-empty parts (2^(n-1) splits).
 *  - Convert each part to a number.
 *  - Check that each number is exactly one less than the previous one.
 *  - Return true if any split passes.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: it checks complete splits; DFS only extends when the next part equals prev - 1, so almost every branch dies after the first character.
 *
 * Approach 2: Backtracking
 * Algorithm:
 *  - Call backTrack(s, 0, -1, 0) where prevNumber = -1 means no previous part yet.
 *  - At index >= s.length() return count >= 2.
 *  - Build currNo digit by digit for i from index.
 *  - If prevNumber == -1 or prevNumber - currNo == 1, recurse with i + 1, currNo, count + 1 and return true if it succeeds.
 * Time: O(n^2) approx (pruned by the descending-by-1 rule), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Overflow: with s up to 20 digits, a part can exceed long; guard against it or stop when currNo > prev.
 *  - Leading zeros are allowed in parts ("0090089" works), unlike many split problems.
 *  - Single part (count < 2) must return false, e.g. "1".
 *  - A first part cannot be larger than the rest of the string allows; a simple cap on currNo prunes more.
 */
public class SplitString {
    public boolean splitString(String s) {
        return backTrack(s, 0, -1, 0);
    }

    public boolean backTrack(String s, int index, long prevNumber, int count) {
        if (index >= s.length()) {
            return count >= 2;
        }

        long currNo = 0;
        for (int i = index; i < s.length(); i++) {
            currNo = currNo * 10 + (s.charAt(i) - '0');
            if (prevNumber == -1 || (prevNumber - currNo) == 1)
                if (backTrack(s, i + 1, currNo, count + 1))
                    return true;
        }
        return false;
    }
}
