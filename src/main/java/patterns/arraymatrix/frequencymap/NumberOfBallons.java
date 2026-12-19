package patterns.arraymatrix.frequencymap;

/**
 * https://leetcode.com/problems/maximum-number-of-balloons/discuss/382401/WithComments-StraightForward-Java-Simple-count-of-chars
 */
/**
 * https://leetcode.com/problems/maximum-number-of-balloons/
 * Problem: Return how many times the word "balloon" can be formed from the letters of text.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Convert text into a list of characters.
 *  - Repeat: try to remove one each of b, a, l, l, o, o, n from the list.
 *  - If every letter was found, increment the count; otherwise stop.
 * Time: O(n * answer), Space: O(n)
 * Why not enough: removing characters is slow; counting letters gives O(n).
 *
 * Method: maxNumberOfBalloons(String text)
 * Approach 2: Hard-coded Letter Counts
 * Algorithm:
 *  - Count every letter of text in chars[26].
 *  - Take min of chars for b, a and n (needed once each).
 *  - Take chars['l'] / 2 and chars['o'] / 2 (needed twice each).
 *  - Return the minimum.
 * Time: O(n), Space: O(1)
 *
 * Method: maxNumberOfBalloonsAnother(String text)
 * Approach 3: Generic Pattern Frequency Ratio
 * Algorithm:
 *  - Count letters of text in freqInText and of "balloon" in freqInPattern.
 *  - For each letter with freqInPattern[i] > 0, compute freqInText[i] / freqInPattern[i].
 *  - Keep the minimum ratio in answer and return it.
 * Time: O(n + m), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Generalise to any pattern string: take min over (freqInText / freqInPattern), as the second method does.
 *  - Remember l and o appear twice, so divide those counts by 2.
 *  - Characters other than a-z (upper case) need a larger array.
 */
public class NumberOfBallons {

    public static int maxNumberOfBalloons(String text) {
        int[] chars = new int[26]; //count all letters
        for (char c : text.toCharArray()) {
            chars[c - 'a']++;
        }
        int min = chars[1];//for b
        min = Math.min(min, chars[0]);//for a
        min = Math.min(min, chars[11] / 2);// for l /2
        min = Math.min(min, chars[14] / 2);//similarly for o/2
        min = Math.min(min, chars[13]);//for n
        return min;
    }

    private int findMaxNumberofPattern(String text, String pattern) {
        int n = text.length(), m = pattern.length(), answer = Integer.MAX_VALUE;
        int freqInText[] = new int[26];
        int freqInPattern[] = new int[26];

        // Frequency of characters in text.
        for (int i = 0; i < n; i++) {
            freqInText[text.charAt(i) - 'a']++;
        }
        // Frequency of characters in pattern.
        for (int i = 0; i < m; i++) {
            freqInPattern[pattern.charAt(i) - 'a']++;
        }

        // Compare the maximum string that can be produced
        // considering one character at a time.
        for (int i = 0; i < 26; i++) {
            // Do not divide by zero.
            if (freqInPattern[i] > 0) {
                answer = Math.min(answer, freqInText[i] / freqInPattern[i]);
            }
        }

        return answer;
    }

    public int maxNumberOfBalloonsAnother(String text) {
        // Any string made up of lowercase English letters.
        String pattern = "balloon";
        return findMaxNumberofPattern(text, pattern);
    }

    public static void main(String[] args) {
        maxNumberOfBalloons("llonbioan");
    }
}
