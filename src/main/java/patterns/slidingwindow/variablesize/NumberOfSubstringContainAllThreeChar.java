package patterns.slidingwindow.variablesize;

//https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/
// tricky
/**
 * https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/
 *
 * Problem: Count substrings of s containing at least one each of a, b and c.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each start i from 0 to n-1, keep counts of a, b and c.
 *  - Extend j from i, updating the counts.
 *  - Once all three counts are positive, every longer end also works: add n - j and break.
 *  - Return the total.
 * Time: O(n^2), Space: O(1)
 * Why not enough: Quadratic; the answer can be computed in one pass by shrinking while valid.
 *
 * Approach 2: Sliding Window (count suffix substrings)
 * Algorithm:
 *  - Increment freq[curr - 'a'] for the char at right.
 *  - While hasAllChars(freq), every substring from this window to the end is valid: total += len - right.
 *  - Decrement freq of s.charAt(left) and left++ to find the next smaller valid window.
 *  - right++ and repeat; return total.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Only a, b, c are allowed; other characters would index outside freq[3].
 *  - Strings shorter than 3 return 0.
 *  - Result can reach n^2 / 2; use long for very long strings.
 *  - Alternative: for each right add 1 + min(lastA, lastB, lastC) using last seen positions.
 */
public class NumberOfSubstringContainAllThreeChar {

    public int numberOfSubstrings(String s) {
        int len = s.length();
        int left = 0, right = 0;
        // Track frequency of a, b, c
        int[] freq = new int[3];
        int total = 0;

        while (right < len) {
            // Add character at right pointer to frequency array
            char curr = s.charAt(right);
            freq[curr - 'a']++;

            // While we have all required characters
            while (hasAllChars(freq)) {
                // All substrings from current window to end are valid
                // Add count of these substrings to result
                total += len - right;

                // Remove leftmost character and move left pointer
                char leftChar = s.charAt(left);
                freq[leftChar - 'a']--;
                left++;
            }

            right++;
        }

        return total;
    }

    private boolean hasAllChars(int[] freq) {
        // Check if we have at least one of each character
        return freq[0] > 0 && freq[1] > 0 && freq[2] > 0;
    }
}
