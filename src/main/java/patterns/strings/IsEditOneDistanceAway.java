package patterns.strings;

/**
 * https://leetcode.com/problems/one-edit-distance/
 *
 * Insert exactly one character into s to get t.
 * Delete exactly one character from s to get t.
 * Replace exactly one character of s with a different c
 *
 * Input: s = "ab", t = "acb"
 * Output: true
 * Explanation: We can insert 'c' into s to get t.
 */
/**
 * https://leetcode.com/problems/one-edit-distance/
 * Problem: Check whether two strings are exactly one edit (insert, delete, replace) apart.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try every single edit on s.
 *  - Try deleting each character of s and compare with t.
 *  - Try inserting each possible character at each position and compare with t.
 *  - Try replacing each character and compare with t.
 * Time: O(n^2 * alphabet), Space: O(n)
 * Why not enough: every edit builds and compares a new string; a single scan to the first mismatch is enough.
 *
 * Approach 2: Two Pointers with Diff Counter (isOneEdit)
 * Algorithm:
 *  - Return false if the strings are equal or their length difference is more than 1.
 *  - Walk i over first and j over second; on equal chars advance both.
 *  - On a mismatch, increment diff and advance i (delete), j (insert) or both (replace) based on lengths.
 *  - Return false as soon as diff > 1.
 *  - Finally validate leftover characters with the length condition.
 * Time: O(n), Space: O(1)
 *
 * Approach 3: First Mismatch and Substring Compare (isOneEditDistance)
 * Algorithm:
 *  - Loop i up to min(s.length(), t.length()) looking for the first mismatch.
 *  - If lengths are equal, return s.substring(i+1).equals(t.substring(i+1)).
 *  - If s is shorter, return s.substring(i).equals(t.substring(i+1)); otherwise the mirror case.
 *  - If no mismatch is found, return Math.abs(s.length() - t.length()) == 1.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Identical strings are NOT one edit apart (distance 0) - handle explicitly.
 *  - Length difference greater than 1 can be rejected immediately.
 *  - Follow-up: general edit distance (k edits) needs DP, O(n*m).
 */
public class IsEditOneDistanceAway {
    static boolean isOneEdit(String first, String second) {
        // if the input string are same
        if (first.equals(second))
            return false;

        int len1 = first.length();
        int len2 = second.length();
        // If the length difference of the stings is more than 1, return false.
        if ((len1 - len2) > 1 || (len2 - len1) > 1) {
            return false;
        }
        int i = 0, j = 0;
        int diff = 0;
        while (i < len1 && j < len2) {
            char f = first.charAt(i);
            char s = second.charAt(j);
            if (f != s) {
                diff++;
                // delete a character
                if (len1 > len2) {
                    i++;
                }
                // add a character
                if (len2 > len1) {
                    j++;
                }
                // replace a character
                if (len1 == len2) {
                    i++;
                    j++;
                }

            } else {
                i++;
                j++;
            }
            if (diff > 1) {
                return false;
            }
        }
        // If the length of the string is not same. ex. "abc" and "abde" are not one
        // edit distance.
        return diff != 1 || len1 == len2 || (i == len1 && j == len2);
    }

    /*
 * There are 3 possibilities to satisfy one edit distance apart:
 *
 * 1) Replace 1 char:
 	  s: a B c
 	  t: a D c
 * 2) Delete 1 char from s:
	  s: a D  b c
	  t: a    b c
 * 3) Delete 1 char from t
	  s: a   b c
	  t: a D b c
	  *
	  *  tricky substring
 */
    public boolean isOneEditDistance(String s, String t) {
        for (int i = 0; i < Math.min(s.length(), t.length()); i++) {
            if (s.charAt(i) != t.charAt(i)) {
                if (s.length() == t.length()) // s has the same length as t, so the only possibility is replacing one char in s and t
                    return s.substring(i + 1).equals(t.substring(i + 1));
                else if (s.length() < t.length()) // t is longer than s, so the only possibility is deleting one char from t
                    return s.substring(i).equals(t.substring(i + 1));
                else // s is longer than t, so the only possibility is deleting one char from s
                    return t.substring(i).equals(s.substring(i + 1));
            }
        }
        //All previous chars are the same, the only possibility is deleting the end char in the longer one of s and t
        return Math.abs(s.length() - t.length()) == 1;
    }
}