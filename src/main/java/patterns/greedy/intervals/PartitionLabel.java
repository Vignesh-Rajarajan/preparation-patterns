package patterns.greedy.intervals;

import java.util.ArrayList;
import java.util.List;

/**
 * https://leetcode.com/problems/partition-labels/
 * A string S of lowercase English letters is given.
 * We want to partition this string into as many parts as possible
 * so that each letter appears in at most one part, and return a list of integers representing the size of these parts.
 *
 * Input: S = "ababcbacadefegdehijhklij"
 * Output: [9,7,8]
 * Explanation:
 * The partition is "ababcbaca", "defegde", "hijhklij".
 * This is a partition so that each letter appears in at most one part.
 * A partition like "ababcbacadefegde", "hijhklij" is incorrect, because it splits S into less parts.
 */
/**
 * https://leetcode.com/problems/partition-labels/
 * Problem: Partition a string into as many parts as possible so each letter appears in at most one part.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try every way to cut the string (2^(n-1) cut sets).
 *  - For each cut set, verify no letter appears in two parts.
 *  - Pick the valid cut set with the most parts.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: exponential; last-occurrence greedy finds it in one pass.
 *
 * Approach 2: Last Occurrence + Greedy
 * Algorithm:
 *  - Record last[c] = last index of each character in str.
 *  - Scan i, maintaining j = max(j, last[str.charAt(i) - 'a']) as the current part's end.
 *  - When i == j the part is closed: add length i - anchor + 1 to ans.
 *  - Set anchor = i + 1 for the next part.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Why greedy cut at i == j? The part must extend to the last occurrence of every letter inside it, so cutting earlier is invalid and later is wasteful.
 *  - The answer is unique and equals the finest partition.
 *  - Edge cases: single character, all same letter (one part), all distinct.
 *  - Array of size 26 assumes lowercase letters; use 128/256 or a map otherwise.
 */
class PartitionLabel {

    public List<Integer> partitionLabels(String str) {

        int[] last = new int[26];
        for (int i = 0; i < str.length(); ++i)
            // find last appearance of the char
            last[str.charAt(i) - 'a'] = i;

        int j = 0;
        int anchor = 0;
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < str.length(); ++i) {
            // find the max of j and last appearance of str[i]
            j = Math.max(j, last[str.charAt(i) - 'a']);
            if (i == j) {
                // it is (1+i-anchor)
                int length = i - anchor + 1;
                ans.add(length);
                anchor = i + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        String S = "ababcbacadefegdehijhklij";
        PartitionLabel partition = new PartitionLabel();
        System.out.println(partition.partitionLabels(S));

    }
}