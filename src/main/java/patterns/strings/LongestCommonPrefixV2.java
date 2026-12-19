package patterns.strings;

import java.util.Arrays;

/**
 * Problem: Find the longest common prefix among an array of strings.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Take the first string as the candidate prefix.
 *  - For each other string, compare character by character with the candidate.
 *  - Shorten the candidate to the matching part.
 *  - Return the candidate when all strings are processed.
 * Time: O(S), Space: O(1)
 * Why not enough: this is already linear in total characters; sorting adds a log factor but gives simple first/last logic.
 *
 * Approach 2: Sort and Compare First/Last
 * Algorithm:
 *  - Return "" for null/empty input and strs[0] when there is only one string.
 *  - Sort strs so the most different strings end up at the first and last positions.
 *  - Convert strs[0] to first and the last string to last character arrays.
 *  - Loop i and j while both are in range, break when first[i] != last[j].
 *  - Append each matching character to a StringBuilder and return it.
 * Time: O(S log m), Space: O(L)
 *
 * Follow-ups / Watch out:
 *  - The loop uses two indices i and j - verify they move in lockstep; a single index is enough.
 *  - Null or empty input must return "".
 *  - Follow-up: a Trie answers repeated prefix queries cheaply.
 */
public class LongestCommonPrefixV2 {

    /**
     * The first thing to understand is that the longest common prefix can only be as long as the shortest string with a commo prefix in the array.
     * So, when we sort, the shortest string with a common prefix will be the first string (assuming ascending order).
     *
     * Then, we have to understand that the longest common prefix must apply for ALL array elements,
     * if there's an array element that does not have the longest common prefix you've found so far, then there is no prefix, it's empty string.
     * So, for example, if the first string is "aaa" and last string comes out to be "baa", then there is no common prefix.
     *
     * ["HAM",.........."HAMPER"]
     * So, here the first and only the last is compared because if all the middle starts with "HAM" and even the last one is "HAM ",
     * that means all the middle one would have had "HAM" in them.
     *
     * Arrays.Sort sorts the string in a lexicographical order. Which means that the order would be following:
     * AAA
     * AAAA
     * AAB
     * BAA
     */
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        if (strs.length == 1) return strs[0];

        StringBuilder sb = new StringBuilder();
        Arrays.sort(strs);
        char[] first = strs[0].toCharArray();
        char[] last = strs[strs.length - 1].toCharArray();
        for (int i = 0, j = 0; i < first.length && j < last.length; i++, j++) {
            if (first[i] != last[j]) break;
            sb.append(first[i]);
        }
        return sb.toString();
    }
}
