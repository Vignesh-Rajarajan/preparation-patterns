package patterns.slidingwindow.variablesize;

import java.util.HashMap;
import java.util.Map;


//Given a string s containing only a and b, find longest substring of s such that s does not contain more than two contiguous occurrences of a and b.
//
//        Example 1:
//
//        Input: "aabbaaaaabb"
//        Output: "aabbaa"
/**
 * Problem: Longest substring of a string of a/b with no more than two contiguous equal letters.
 *
 * Method: validLongestSubstring()
 * Approach 1: Two Pointers (run length tracking)
 * Algorithm:
 *  - Track current letter c and its consecutive count while end scans forward.
 *  - On a repeated letter with count == 2, update maxLen/start if end - cur + 1 is larger.
 *  - When count exceeds 2, move cur = end - 1 to start a new valid substring.
 *  - On a different letter, reset c and count = 1 and update maxLen/start; return s.substring(start, start + maxLen).
 * Time: O(n), Space: O(1)
 *  - Brute force (not implemented here): for each start i extend j tracking the current run length of equal letters, stop when a run reaches 3. Time: O(n^2), Space: O(1).
 *
 * Method: slidingWindowPattern()
 * Approach 2: Sliding Window (frequency map)
 * Algorithm:
 *  - Add s.charAt(left) to map; if its count >= 3, count++ (window is invalid).
 *  - While count > 0, shrink from right and reduce the character counts.
 *  - If left - right + 1 > result, store result, start = right, end = left.
 *  - left++ and return s.substring(start, start + result).
 * Time: O(n), Space: O(1)
 *  - Brute force (not implemented here): same start/extend scan with a run counter, recording the longest substring seen. Time: O(n^2), Space: O(1).
 *
 * Follow-ups / Watch out:
 *  - Only equal letters in a row matter (aaa), not total frequency; a plain frequency map is the wrong model here.
 *  - Generalize to at most m contiguous equal letters by comparing the run length to m.
 *  - Ties: the first longest substring is returned; strings shorter than 3 are returned as is.
 *  - Fixed: slidingWindowPattern used to look up map.getOrDefault(right, 1) with the int index instead of the character (rightchar); it now decrements the right character's count.
 */
public class LongestSubStringWithout3ContiguousLetter {

    public  String validLongestSubstring(String s) {
        if (s.length() < 3)
            return s;
        int cur = 0, // current starting pointer for current substring
            end = 1; // the look-ahead pointer that's at the end of substring
        char c = s.charAt(0);   // current character/letter
        int count = 1; // counter for same letter consecutive appearance
        int maxLen = 1; // result
        int start = 0; // anchor pointer for the result's starting index

        while (end < s.length()) {
            if (s.charAt(end) == c) { // saw the same letter again
                count ++;

                // valid enough to consider to be a part of the substring
                if (count == 2) {
                    if (end - cur + 1 > maxLen) {  // length of the current substring is greater than maxlen
                        maxLen = end - cur + 1; // the "+1" is to include the full substring length
                        start = cur;   // override to be the current maxlen's start index
                    }
                }
                else {
                    cur = end - 1; // count > 2 whenever we see 3 consec element, move the curr , therefore we need to start a new substring; reset curr
                }
            }
            else {
                c = s.charAt(end);  // diff char/letter found; reset current char
                count = 1; // reset same letter consecutive appearance counter
                if (end - cur + 1 > maxLen) {    // length of the current substring is greater than maxlen
                    maxLen = end - cur + 1;
                    start = cur;
                }
            }
            end ++;
        }
        return s.substring(start, start + maxLen);
    }

    public String slidingWindowPattern(String s){
        if(s==null) return null;
        Map<Character,Integer> map= new HashMap<>();
        int left=0;
        int right=0;
        int count=0;
        int start=0;
        int result=0;
        int end=0;
        while(left<s.length()){
            char temp= s.charAt(left);
            map.put(temp, map.getOrDefault(temp,0)+1);
            if(map.get(temp)>=3){
                count++;
            }

            while(count>0 ){
                char rightchar=s.charAt(right);
                map.put(rightchar,map.getOrDefault(rightchar,1)-1);
                if(map.get(temp)<=2) count--;
                right++;
                //count--;
            }

            if(result<left-right+1){
                result=left-right+1;
                start=right;
                end= left;
            }
            left++;
        }

        System.out.println("result "+ result);

        return s.substring(start, start+result);
    }

    public static void main(String[] args) {
        System.out.println( new LongestSubStringWithout3ContiguousLetter().validLongestSubstring("aabbaaaaabb"));
        System.out.println( new LongestSubStringWithout3ContiguousLetter().validLongestSubstring("aabbaabbaabbaa"));
        System.out.println( new LongestSubStringWithout3ContiguousLetter().validLongestSubstring("abbaabbaaabbaaa"));
        System.out.println("------------------------------------------");
        System.out.println( new LongestSubStringWithout3ContiguousLetter().slidingWindowPattern("aabbaaaaabb"));
        System.out.println( new LongestSubStringWithout3ContiguousLetter().slidingWindowPattern("aabbaabbaabbaa"));
        System.out.println( new LongestSubStringWithout3ContiguousLetter().slidingWindowPattern("abbaabbaaabbaaa"));
    }
}
