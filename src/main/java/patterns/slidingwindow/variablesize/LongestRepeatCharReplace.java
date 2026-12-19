package patterns.slidingwindow.variablesize;

/**
 * https://leetcode.com/problems/longest-repeating-character-replacement/
 * <p>
 * revise
 */
/**
 * https://leetcode.com/problems/longest-repeating-character-replacement/
 *
 * Problem: Longest substring that can be made of one repeated char with at most k replacements.
 *
 * Method: characterReplacementBruteForce()
 * Approach 1: Brute Force
 * Algorithm:
 *  - For each start i, create a fresh cache[26] and maxCharCount = 0.
 *  - Extend j from i, increment cache[currentChar - 'A'] and update maxCharCount.
 *  - If j - i + 1 - maxCharCount <= k, the substring is valid: result = Math.max(result, j - i + 1).
 * Time: O(n^2), Space: O(1)
 *
 * Method: characterReplacement()
 * Approach 2: Sliding Window
 * Algorithm:
 *  - For each right, increment freq[currentChar - 'A'] and update mostFreqLetter.
 *  - lettersToChange = (right - left + 1) - mostFreqLetter.
 *  - If lettersToChange > k, decrement freq of s.charAt(left), left++ and recompute mostFreqLetter over freq[26].
 *  - maxLength = Math.max(maxLength, right - left + 1).
 * Time: O(26 * n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Uppercase A-Z is assumed (freq[26]); lowercase or mixed input would index out of range.
 *  - mostFreqLetter does not need to decrease on shrink for the length answer, but this code recomputes it, costing O(26) per shrink.
 *  - k >= n returns n; k == 0 is the longest run of one character.
 *  - Streaming: window can be extended online; to return the substring track the window start of the best length.
 */
public class LongestRepeatCharReplace {

    public int characterReplacementBruteForce(String s, int k){
        int result =0;
        for(int i=0; i<s.length();i++){
            int[] cache = new int[26];
            int maxCharCount = 0 ;
            for (int j=i;j<s.length();j++){
                char currentChar = s.charAt(j);
                cache[currentChar-'A']++;
                 maxCharCount = Math.max(maxCharCount, cache[currentChar-'A']);
                if(j-i+1-maxCharCount<=k) {
                    result = Math.max(result, j - i + 1);
                }
            }
        }
        return result;
    }

    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int mostFreqLetter = 0;
        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {
            char currentChar = s.charAt(right);
            freq[currentChar - 'A']++;
            mostFreqLetter = Math.max(mostFreqLetter, freq[currentChar - 'A']);
            int lettersToChange = (right - left + 1) - mostFreqLetter;

            if (lettersToChange > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
                // Recalculate mostFreqLetter after adjusting the window
                mostFreqLetter = 0;
                for (int i = 0; i < 26; i++) {
                    mostFreqLetter = Math.max(mostFreqLetter, freq[i]);
                }
            }

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}