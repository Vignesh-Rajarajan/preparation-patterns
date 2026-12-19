package patterns.slidingwindow.variablesize;

import java.util.HashMap;
import java.util.Map;

/**
 * https://leetcode.com/problems/longest-substring-without-repeating-characters/
 */

/**
 * https://leetcode.com/problems/longest-substring-without-repeating-characters/
 *
 * Problem: Length of the longest substring without repeating characters.
 *
 * Method: lengthOfLongestSubstring()
 * Approach 1: Sliding Window (frequency map + duplicate counter)
 * Algorithm:
 *  - Increment map count of s.charAt(end); if it exceeds 1, counter++ (a duplicate exists).
 *  - While counter > 0, decrement the count of s.charAt(begin) (counter-- if it was > 1) and begin++.
 *  - result = Math.max(result, end - begin + 1); end++.
 * Time: O(n), Space: O(k)
 *  - Brute force (not implemented here): for each start i extend j adding chars to a set until a duplicate appears, tracking the longest. Time: O(n^2), Space: O(min(n, charset)).
 *
 * Method: lengthOfLongestSubstringOpt()
 * Approach 2: Sliding Window (last seen index array)
 * Algorithm:
 *  - arr[ch] stores the index + 1 where ch was last seen.
 *  - startIndex = Math.max(startIndex, arr[s.charAt(curr)]) skips past the previous occurrence.
 *  - res = Math.max(res, curr - startIndex + 1).
 *  - Set arr[s.charAt(curr)] = curr + 1.
 * Time: O(n), Space: O(1)
 *  - Brute force (not implemented here): check every substring for duplicates with a set (or sort). Time: O(n^3), Space: O(min(n, charset)).
 *
 * Follow-ups / Watch out:
 *  - The optimized version uses arr[256]; characters beyond the extended ASCII range would crash.
 *  - Empty string returns 0; all same characters return 1.
 *  - Return the substring itself by remembering startIndex of the best length.
 *  - Streaming: the last-seen index map works online; the window start only moves forward via Math.max.
 */
public class LongestUniqueSubstring {

    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int begin = 0;
        int end = 0;
        int counter = 0;
        int result = 0;

        while (end < s.length()) {
            char c = s.charAt(end);
            map.put(c, map.getOrDefault(c, 0) + 1);
            if (map.get(c) > 1) {
                counter++;
            }

            while (counter > 0) {
                char charTemp = s.charAt(begin);
                if (map.get(charTemp) > 1) {
                    counter--;
                }
                map.put(charTemp, map.get(charTemp) - 1);
                begin++;
            }
            result = Math.max(result, end - begin + 1);
            end++;
        }
        return result;
    }

    // tricky
    public static int lengthOfLongestSubstringOpt(String s) {
        int res = 0, n = s.length();
        //it's an array that acts as a character position map.
        int[] arr = new int[256];
        int startIndex = 0;
        for (int curr = 0; curr < n; curr++) {
            //This is where we check for duplicates.
            //If this is greater than 0, it means we've seen s.charAt(curr) before.
            //The value will be the index +1 where the previous occurrence was seen
            //If we have already seen a character we will update the startindex
            //to the next index of that character that was previously seen
            startIndex = Math.max(startIndex, arr[s.charAt(curr)]);

            res = Math.max(res, curr - startIndex + 1);
            // store curr+1=> next index, so that we can start from here
            //"If I see this character again,
            // start checking for uniqueness after this index."
            arr[s.charAt(curr)] = curr + 1;
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstringOpt("pwwkew"));
    }
}