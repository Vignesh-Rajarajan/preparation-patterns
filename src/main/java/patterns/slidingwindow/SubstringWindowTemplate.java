package patterns.slidingwindow;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/*https://leetcode.com/problems/find-all-anagrams-in-a-string/discuss/92007/Sliding-Window-algorithm-template-to-solve-all-the-Leetcode-substring-search-problem*/
/**
 * https://leetcode.com/problems/find-all-anagrams-in-a-string/discuss/92007/Sliding-Window-algorithm-template-to-solve-all-the-Leetcode-substring-search-problem
 *
 * Problem: Generic template for substring search problems (shown with find-all-anagrams): maintain a window over s that covers all chars of t.
 *
 * Approach 1: Sliding Window (frequency map + counter)
 * Algorithm:
 *  - Build map of char frequencies of t and set counter = map.size().
 *  - Move end over s; for each char c in map decrement map[c], and when it hits 0 do counter--.
 *  - While counter == 0 (window valid), take tempc = s.charAt(begin), restore map[tempc]++ and counter++ if it goes above 0.
 *  - Record/update the result inside this inner loop, then begin++ to shrink the window.
 * Time: O(n), Space: O(k)
 *
 * Follow-ups / Watch out:
 *  - counter is initialised with map.size() (distinct chars), not the string length, because t may have duplicates.
 *  - Undo the character at begin when shrinking, not the one at end.
 *  - Fill in the result collection inside the inner while loop; the template itself leaves it blank.
 *  - t longer than s returns an empty result immediately.
 */
public class SubstringWindowTemplate {

    public static List<Integer> slidingWindowTemplateByHarryChaoyangHe(String s, String t) {
        //init a collection or int value to save the result according the question.
        List<Integer> result = new LinkedList<>();
        if (t.length() > s.length()) return result;

        //create a hashmap to save the Characters of the target substring.
        //(K, V) = (Character, Frequence of the Characters)
        Map<Character, Integer> map = new HashMap<>();
        for (char c : t.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        //maintain a counter to check whether match the target string.
        int counter = map.size();//must be the map size, NOT the string size because the char may be duplicate.

        //Two Pointers: begin - left pointer of the window; end - right pointer of the window
        int begin = 0;
        int end = 0;

        //loop at the begining of the source string
        while (end < s.length()) {

            char c = s.charAt(end);//get a character

            if (map.containsKey(c)) {
                map.put(c, map.get(c) - 1);// plus or minus one
                if (map.get(c) == 0) counter--;//modify the counter according the requirement(different condition).
            }
            end++;

            //increase begin pointer to make it invalid/valid again
            while (counter == 0 /* counter condition. different question may have different condition */) {

                char tempc = s.charAt(begin);//***be careful here: choose the char at begin pointer, NOT the end pointer
                if (map.containsKey(tempc)) {
                    map.put(tempc, map.get(tempc) + 1);//plus or minus one
                    if (map.get(tempc) > 0)
                        counter++;//modify the counter according the requirement(different condition).
                }

                /* save / update(min/max) the result if find a target*/
                // result collections or result int value

                begin++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(slidingWindowTemplateByHarryChaoyangHe("ADOBECODEBANC", "ABC"));
    }
}
