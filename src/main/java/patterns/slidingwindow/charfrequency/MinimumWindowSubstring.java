package patterns.slidingwindow.charfrequency;

import java.util.HashMap;
import java.util.Map;

/**
 * https://leetcode.com/problems/minimum-window-substring/
 */
/**
 * https://leetcode.com/problems/minimum-window-substring/
 *
 * Problem: Find the smallest substring of s that contains all characters of t (with multiplicity).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each start i from 0 to n-1, iterate end j from i to n-1.
 *  - Count the characters of s[i..j] and compare against the counts required by t.
 *  - Whenever the window covers t and j - i + 1 is smaller than the best, remember it.
 *  - Return the best substring or an empty string.
 * Time: O(n^2 * (n + m)) in the worst case, Space: O(m)
 * Why not enough: Re-validating every substring is cubic; the window can grow and shrink while updating counts incrementally.
 *
 * Approach 2: Sliding Window (frequency map + counter)
 * Algorithm:
 *  - Build map of char counts of t; counter = map.size().
 *  - Expand end: decrement map[c] for chars in t, counter-- when a count hits 0.
 *  - While counter == 0, restore s.charAt(begin) in map (counter++ if count > 0) and, if end - begin < len, store len and head = begin.
 *  - begin++ to shrink; at the end return s.substring(head, head + len), or "" if none found.
 * Time: O(n + m), Space: O(m)
 *
 * Follow-ups / Watch out:
 *  - t may contain duplicates (e.g. "AABC"); the window needs the right multiplicity, hence counts not a set.
 *  - t longer than s, or a char of t missing from s, returns "".
 *  - Several minimum windows tie: this code keeps the leftmost because it updates only on strictly smaller length.
 *  - Streaming s: you can keep the best window so far, but need all of the current window kept in memory.
 */
class MinimumWindowSubstring {

    public static void main(String[] args) {
        System.out.println(minWindow("AADOBECODEBANC", "ABC"));
        System.out.println(minWindow("abcdebdde", "bde"));
    }

    public static String minWindow(String s, String t) {
        if (t.length() > s.length()) {
            return "";
        }
        Map<Character, Integer> map = new HashMap<>();
        for (char c : t.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        int counter = map.size();

        int begin = 0, end = 0;
        int head = 0;
        int len = Integer.MAX_VALUE;

        while (end < s.length()) {
            char c = s.charAt(end);
            if (map.containsKey(c)) {
                map.put(c, map.get(c) - 1);
                if (map.get(c) == 0) {
                    counter--;
                }
            }
            end++;

            while (counter == 0) {
                char tempc = s.charAt(begin);
                if (map.containsKey(tempc)) {
                    map.put(tempc, map.get(tempc) + 1);
                    if (map.get(tempc) > 0) {
                        counter++;
                    }
                }
                //Then increments begin to try to shrink the window further while maintaining validity
                if (end - begin < len) {
                    len = end - begin;
                    head = begin;
                }
                begin++;
            }

        }
        if (len == Integer.MAX_VALUE) {
            return "";
        }
        return s.substring(head, head + len);
    }
}
