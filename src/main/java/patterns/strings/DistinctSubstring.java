package patterns.strings;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Problem: Find all distinct substrings of length k that contain no repeated characters.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate start index i from 0 to n-k.
 *  - Take the substring s[i..i+k-1].
 *  - Check whether all its characters are distinct using a set or counts.
 *  - Add it to a result set to drop duplicate substrings.
 * Time: O(n * k), Space: O(k)
 * Why not enough: it re-checks every window from scratch; the sliding window reuses state, which matters when k is large.
 *
 * Approach 2: Sliding Window with Set
 * Algorithm:
 *  - Keep a window set of characters, with start and end pointers over s.
 *  - For each end, while window contains s.charAt(end), remove s.charAt(start) and advance start.
 *  - Add s.charAt(end) to window.
 *  - When window.size() == k, add s.substring(start, end+1) to result, then drop s.charAt(start) and advance start.
 *  - Return result (a LinkedHashSet, so duplicates are removed) as a list.
 * Time: O(n * k), Space: O(k)
 *
 * Follow-ups / Watch out:
 *  - Clarify whether duplicate substrings should be reported once (set) or once per position.
 *  - If k > n or k > alphabet size no answer exists - return empty early.
 *  - Case sensitivity and unicode: a 26-slot array only works for lowercase ASCII.
 */
public class DistinctSubstring {

    public static List<String> kSubstring(String s, int k) {
        Set<Character> window = new LinkedHashSet<>();
        Set<String> result = new LinkedHashSet<>();
        for (int start = 0, end = 0; end < s.length(); end++) {
            while (window.contains(s.charAt(end))) {
                window.remove(s.charAt(start));
                start++;
            }

            window.add(s.charAt(end));

            if (window.size() == k) {
                result.add(s.substring(start, end + 1));
                window.remove(s.charAt(start));
                start++;
            }
        }
        return new ArrayList<>(result);
    }

    public static void main(String[] args) {
        System.out.println(kSubstring("awaglknagawunagwkwagl", 4));
    }
}