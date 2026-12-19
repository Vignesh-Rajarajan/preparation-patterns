package patterns.heap.topk;

import java.util.*;

//* https://leetcode.com/problems/sort-characters-by-frequency/

/**
 * https://leetcode.com/problems/sort-characters-by-frequency/
 * Problem: Sort the characters of a string in decreasing order of frequency.
 *
 * Method: frequencySort()
 * Brute Force (not implemented here):
 *  - For each character count its occurrences by scanning the whole string (O(n) per char).
 *  - Sort the characters by that count descending and rebuild the string.
 * Time: O(n^2), Space: O(n)
 * Why not enough: recounts per character; a frequency map counts once in O(n).
 * Approach 1: Sort by Frequency
 * Algorithm:
 *  - Count each character in freqMap.
 *  - Copy freqMap.keySet() into the list chars.
 *  - Sort chars by freqMap.get(b) - freqMap.get(a) (descending).
 *  - Append each c to sb repeated freqMap.get(c) times.
 * Time: O(n + u log u) (u = unique chars), Space: O(u)
 *
 * Method: frequencySortEff()
 * Brute Force (not implemented here):
 *  - Count frequencies once in a map.
 *  - Repeatedly scan the map for the highest count, append that char count times and remove it.
 * Time: O(n + u^2), Space: O(u)
 * Why not enough: the heap picks the next char in O(log u) instead of O(u).
 * Approach 2: Max-Heap
 * Algorithm:
 *  - Count each character in map.
 *  - Add all map.entrySet() to the max-heap pq ordered by value.
 *  - Poll entries from pq until it is empty.
 *  - Append each entry's key repeated e.getValue() times to sb.
 * Time: O(n + u log u), Space: O(u)
 *
 * Follow-ups / Watch out:
 *  - Characters with equal frequency must stay grouped together (do not interleave), but their relative order is free.
 *  - Case sensitive: 'a' and 'A' are different keys; non-ASCII chars work because the map is keyed by Character.
 *  - Bucket sort by frequency (index = count) gives O(n) time.
 *  - Return the empty string for empty input; very large inputs make String repeat + StringBuilder the efficient way.
 */
public class FrequencySort {
    // this could be easily done with priority queue but this is ref for bucket sort
    public String frequencySort(String s) {
        // Count character frequencies
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char c : s.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        // Create a list of characters sorted by frequency
        List<Character> chars = new ArrayList<>(freqMap.keySet());
        chars.sort((a, b) -> freqMap.get(b) - freqMap.get(a));

        // Build the result string
        StringBuilder sb = new StringBuilder();
        for (char c : chars) {
            sb.append(String.valueOf(c).repeat(freqMap.get(c)));
        }

        return sb.toString();
    }

    public String frequencySortEff(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<Map.Entry<Character, Integer>> pq = new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());
        pq.addAll(map.entrySet());

        StringBuilder sb = new StringBuilder();
        while (!pq.isEmpty()) {
            Map.Entry<Character, Integer> e = pq.poll();
            sb.append(String.valueOf(e.getKey()).repeat(Math.max(0, e.getValue())));
        }

        return sb.toString();
    }
}