package patterns.strings;

import java.util.*;


/**
 * https://leetcode.com/problems/count-unique-characters-of-all-substrings-of-a-given-string/
 * <p>
 * https://www.youtube.com/watch?v=JT1NDR-M_8A&t=1212s
 */
/**
 * https://leetcode.com/problems/count-unique-characters-of-all-substrings-of-a-given-string/
 * Problem: Sum the number of unique characters over all substrings of s.
 *
 * Method: uniqueLetterString()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Enumerate every substring with indices i and j.
 *  - For each substring count characters that occur exactly once.
 *  - Sum the counts over all substrings.
 * Time: O(n^3) naive, O(n^2) with incremental counts, Space: O(1)
 * Why not enough: n can be 10^5, so quadratic is too slow; counting each character's contribution is linear.
 * Approach 1: Position Lists per Character
 * Algorithm:
 *  - Build cache mapping each letter 0..25 to a list of positions, with -1 at the start and s.length() at the end.
 *  - Record every index i of s under cache.get(s.charAt(i) - 'A').
 *  - For each letter, for each middle occurrence j, take prev = list[j-1], curr = list[j], next = list[j+1].
 *  - Add (curr - prev) * (next - curr) to result.
 * Time: O(n), Space: O(n)
 *
 * Method: uniqueLetterStringOptimised()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Same substring enumeration with incremental frequency arrays.
 *  - Add the number of unique characters per extension.
 * Time: O(n^2), Space: O(1)
 * Why not enough: still quadratic.
 * Approach 2: Last Two Occurrences Array
 * Algorithm:
 *  - Keep index[26][2] with the last two occurrences of each character, initialised to -1.
 *  - For each i, add (i - index[c][1]) * (index[c][1] - index[c][0]) to res (mod 1e9+7).
 *  - Shift index[c][0] = index[c][1] and set index[c][1] = i.
 *  - Finally add (n - index[i][1]) * (index[i][1] - index[i][0]) for every letter.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Contribution technique: each occurrence contributes (curr - prev) * (next - curr) substrings.
 *  - Use long for the sum; the optimised version applies mod 1e9+7 - confirm if a modulus is required.
 *  - Duplicate substrings count separately (by position, not by distinct value).
 */
public class UniqueCharactersInSubString {

    public int uniqueLetterString(String s) {

        Map<Integer, List<Integer>> cache = new HashMap<>();

        for (int i = 0; i < 26; i++) {
            cache.putIfAbsent(i, new ArrayList<>());
            cache.get(i).add(-1);
        }

        for (int i = 0; i < s.length(); i++) {
            cache.get(s.charAt(i) - 'A').add(i);
        }

        for (int i = 0; i < 26; i++) {
            cache.get(i).add(s.length());
        }

        int result = 0;
        for (int i = 0; i < 26; i++) {
            for (int j = 1; j < cache.get(i).size() - 1; j++) {
                result += (cache.get(i).get(j) - cache.get(i).get(j - 1)) * (cache.get(i).get(j + 1) - cache.get(i).get(j));
            }
        }

        return result;

    }

    /**
     * In the first for loop, we initialize the index array to -1 to indicate that none of the characters have occurred yet.

     * In the second for loop, we iterate over the input string "ABC". For each character,
     * we calculate the contribution of all substrings that end with that character by using the last two occurrences of that character in the index array.
     * For example, when we process "A" (at index 0), the last two occurrences of "A" are both -1,
     * so the contribution of all substrings that end with "A" is (0 - (-1)) * ((-1) - (-1)) = 1. When we process "B" (at index 1),
     * the last two occurrences of "B" are -1 and -1, so the contribution of all substrings that end with "B" is (1 - (-1)) * ((-1) - (-1)) = 0.
     * When we process "C" (at index 2), the last two occurrences of "C" are both -1, so the contribution of all substrings that end with "C" is (2 - (-1)) * ((-1) - (-1)) = 0.
     * The total contribution of all substrings is 1 + 0 + 0 = 1, so res is updated to 1.

     * In the third for loop, we calculate the contribution of all substrings that end with a character that has not occurred twice yet (i.e., all remaining characters in the index array).
     * For example, for the character "D" (with index 3), the last two occurrences of "D" are both -1, so the contribution of all substrings that end with "D" is (3 - (-1)) * ((-1) - (-1)) = 0.
     * We do this for all characters that have not occurred twice yet.

     * Finally, we return the result res, which is the sum of the contributions of all substrings that end with each character in the input string. For the input string "ABC", the result should be 10.
     */
    public int uniqueLetterStringOptimised(String s) {
        int n = s.length();     // Get the length of the input string, n = 3 for "ABC"
        int res = 0;            // Initialize the result variable, res = 0
        int[][] index = new int[26][2];  // Create a 2D array of size 26x2 to store the last two occurrences of each character
        for (int i = 0; i < 26; i++) {
            Arrays.fill(index[i], -1);  // Initialize the array to -1 to indicate that the character has not occurred yet
        }
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'A';  // Get the index of the current character in the index array, c = 0 for "A", c = 1 for "B", c = 2 for "C"
            res = (res + (i - index[c][1]) * (index[c][1] - index[c][0]) % 1000000007) % 1000000007;  // Calculate the contribution of all substrings that end with the current character
            index[c][0] = index[c][1];  // Update the last occurrence of the current character to be the second last occurrence
            index[c][1] = i;            // Update the last occurrence of the current character to be the current index
        }
        for (int i = 0; i < 26; i++) {
            res = (res + (n - index[i][1]) * (index[i][1] - index[i][0]) % 1000000007) % 1000000007;  // Calculate the contribution of all substrings that end with the current character
        }
        return res;  // Return the result
    }


}
