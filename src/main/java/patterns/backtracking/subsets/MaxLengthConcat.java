package patterns.backtracking.subsets;

import java.util.List;

//https://leetcode.com/problems/maximum-length-of-a-concatenated-string-with-unique-characters
/**
 * https://leetcode.com/problems/maximum-length-of-a-concatenated-string-with-unique-characters
 * Problem: Find the maximum length of a concatenation of a subsequence of arr that has all unique characters.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate all 2^n subsets of arr.
 *  - Concatenate the strings of each subset.
 *  - Check that the combined string has all distinct characters.
 *  - Track the maximum length.
 * Time: O(2^n * L), Space: O(L)
 * Why not enough: it builds invalid concatenations to the end; the DFS stops extending once a duplicate letter appears, and words that already contain duplicates can be filtered out first.
 *
 * Approach 2: Backtracking (DFS over include/skip choices)
 * Algorithm:
 *  - dfs(arr, index, concatenatStr) first updates max if concatenatStr has unique characters.
 *  - Stop if index == arr.size() or concatenatStr is not unique (prune).
 *  - For i from index to arr.size()-1, recurse with concatenatStr + arr.get(i) and start i + 1.
 *  - isUnique counts letters in a 26-size array and fails if any count > 1.
 * Time: O(2^n * L), Space: O(n * L)
 *
 * Follow-ups / Watch out:
 *  - Words with repeated letters can never be used; filter them out up front.
 *  - Use a 26-bit mask per word: conflict check is mask1 & mask2 in O(1).
 *  - Total length above 26 is impossible; this bounds the search.
 *  - Empty list or no valid word returns 0.
 */
public class MaxLengthConcat {
    private int max = 0;

    public int maxLength(List<String> arr) {
        dfs(arr, 0, "");
        return max;
    }

    public void dfs(List<String> arr, int index, String concatenatStr) {
        if (isUnique(concatenatStr)) max = Math.max(max, concatenatStr.length());
        if (index == arr.size() || !isUnique(concatenatStr)) return;
        for (int i = index; i < arr.size(); i++) {
            dfs(arr, i + 1, concatenatStr + arr.get(i));
        }
    }

    public boolean isUnique(String s) {
        int[] alpha = new int[26];
        for (int i = 0; i < s.length(); i++) alpha[s.charAt(i) - 'a']++;
        for (int i = 0; i < alpha.length; i++) if (alpha[i] > 1) return false;
        return true;
    }
}
