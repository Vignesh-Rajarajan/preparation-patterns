package patterns.strings;

import java.util.Arrays;

//https://leetcode.com/problems/longest-common-prefix/
/**
 * https://leetcode.com/problems/longest-common-prefix/
 * Problem: Find the longest common prefix among an array of strings.
 *
 * Method: longestCommonPrefix()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - For each column index j of the first string, take its character.
 *  - Compare it with the character at j in every other string.
 *  - Stop at the first string that is too short or mismatches.
 *  - Return the prefix up to j.
 * Time: O(S), Space: O(1)
 * Why not enough: vertical scanning has the same cost; the gain is only early termination.
 * Approach 1: Horizontal Scanning
 * Algorithm:
 *  - Start with prefix = strs[0].
 *  - For each next string curr, compute minLen = min(prefix.length(), curr.length()).
 *  - Advance j while j < minLen and prefix.charAt(j) == curr.charAt(j).
 *  - Shrink prefix to prefix.substring(0, j).
 *  - Return prefix after all strings are processed.
 * Time: O(S) where S is total characters, Space: O(1)
 *
 * Method: longestCommonPrefixSort()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Compute the common prefix of every pair of strings.
 *  - Take the shortest result over all pairs.
 * Time: O(n^2 * L), Space: O(1)
 * Why not enough: quadratic in the number of strings.
 * Approach 2: Sort and Compare First/Last
 * Algorithm:
 *  - Return strs[0] if there is a single string.
 *  - Sort strs lexicographically with Arrays.sort.
 *  - Let n = min(length of strs[0], length of last string).
 *  - For i from 0 to n-1, if strs[0].charAt(i) != last.charAt(i) return strs[0].substring(0, i).
 *  - Otherwise return strs[0].
 * Time: O(S log m), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Empty array returns ""; array containing an empty string also gives "".
 *  - Follow-up: many queries over the same dictionary - build a Trie, or use divide and conquer / binary search on prefix length.
 *  - Case sensitivity and unicode code points versus UTF-16 chars.
 */
public class LongestCommonPrefix {

    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        String prefix = strs[0];

        for (int i = 1; i < strs.length; i++) {
            String curr = strs[i];
            int minLen = Math.min(prefix.length(), curr.length());
            int j = 0;
            while (j < minLen && prefix.charAt(j) == curr.charAt(j)) {
                j++;
            }

            prefix = prefix.substring(0, j);
        }

        return prefix;
    }

    //When we sort the array ["flower","flow","flight"] lexicographically (dictionary order), it becomes:
    //["flight", "flow", "flower"]
    public String longestCommonPrefixSort(String[] strs) {
        if (strs.length == 1) {
            return strs[0];
        }
        Arrays.sort(strs);
        int n = Math.min(strs[0].length(), strs[strs.length - 1].length());
        for (int i = 0; i < n; i++) {
            if (strs[0].charAt(i) != strs[strs.length - 1].charAt(i)) {
                return strs[0].substring(0, i);
            }
        }

        return strs[0];
    }
}
