package patterns.strings.anagram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * https://leetcode.com/problems/group-anagrams/
 * Problem: Group strings that are anagrams of each other.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Compare each string with every other unvisited string.
 *  - Two strings are anagrams if their sorted characters match or their counts match.
 *  - Put matching strings into the same group and mark them visited.
 *  - Return all groups.
 * Time: O(n^2 * k log k), Space: O(n * k)
 * Why not enough: quadratic in the number of strings; a canonical key lets a hash map group in one pass.
 *
 * Approach 2: Hash Map with Sorted Key
 * Algorithm:
 *  - For each string s, convert to char[] temp and sort it with Arrays.sort.
 *  - Build the key s1 = new String(temp).
 *  - Use map.putIfAbsent(s1, new ArrayList<>()) and add s to that list.
 *  - Return new ArrayList<>(map.values()).
 * Time: O(n * k log k), Space: O(n * k)
 *
 * Follow-ups / Watch out:
 *  - Faster key for lowercase-only input: a 26-count signature, giving O(n * k) instead of O(n * k log k).
 *  - Clarify case sensitivity and unicode.
 *  - Empty strings are anagrams of each other and form one group.
 *  - Output order of groups is usually unspecified.
 */
public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] temp = s.toCharArray();
            Arrays.sort(temp);
            String s1 = new String(temp);
            map.putIfAbsent(s1, new ArrayList<>());
            map.get(s1).add(s);
        }
        return new ArrayList<>(map.values());
    }
}