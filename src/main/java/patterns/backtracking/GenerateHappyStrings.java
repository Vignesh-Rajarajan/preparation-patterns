package patterns.backtracking;

import java.util.ArrayList;
import java.util.List;

//https://leetcode.com/problems/the-k-th-lexicographical-string-of-all-happy-strings-of-length-n/
/**
 * https://leetcode.com/problems/the-k-th-lexicographical-string-of-all-happy-strings-of-length-n/
 * Problem: Return the k-th lexicographically smallest happy string (letters a/b/c, no equal adjacent letters) of length n.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate every string of length n over {a, b, c}: 3^n strings.
 *  - Filter out any string with two equal adjacent characters.
 *  - Sort the remaining strings lexicographically.
 *  - Return the k-th one, or "" if there are fewer than k.
 * Time: O(n * 3^n), Space: O(n * 3^n)
 * Why not enough: it builds and tests 3^n strings, while backtracking only builds the 3 * 2^(n-1) valid ones already in sorted order.
 *
 * Approach 2: Generate All with Backtracking
 * Algorithm:
 *  - generateHappyStrings(n, currentString) adds currentString to happyStrings when its length is n.
 *  - For currentChar from 'a' to 'c', skip it if it equals the last character of currentString.
 *  - Recurse with currentString + currentChar (generated in lexicographic order).
 *  - Return happyStrings.get(k - 1), or "" if fewer than k strings exist.
 * Time: O(n * 3 * 2^(n-1)), Space: O(n * 2^n)
 *
 * Follow-ups / Watch out:
 *  - Only the k-th string is needed: no need to generate all; count 2^(n-1) strings per first letter and pick digits directly in O(n).
 *  - k larger than 3 * 2^(n-1) must return "".
 *  - Stop the recursion as soon as the k-th string is generated (early exit) to avoid building the rest.
 *  - Appending with String concatenation creates O(n) copies per step; use a StringBuilder if n is large.
 */
public class GenerateHappyStrings {
    List<String> happyStrings = new ArrayList<>();

    public String getHappyString(int n, int k) {
        String currentString = "";
        // Generate all happy strings of length n
        generateHappyStrings(n, currentString);

        // Check if there are at least k happy strings
        if (happyStrings.size() < k) return "";

        return happyStrings.get(k - 1);
    }

    protected void generateHappyStrings(int n, String currentString) {
        // If the current string has reached the desired length, add it to the
        // list
        if (currentString.length() == n) {
            happyStrings.add(currentString);
            return;
        }

        // Try adding each character ('a', 'b', 'c') to the current string
        for (char currentChar = 'a'; currentChar <= 'c'; currentChar++) {
            // Skip if the current character is the same as the last character
            if (!currentString.isEmpty() &&currentString.charAt(currentString.length() - 1) == currentChar) continue;

            // Recursively generate the next character
            generateHappyStrings(n, currentString + currentChar);
        }
    }
}
