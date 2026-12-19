package patterns.arraymatrix.frequencymap;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * Problem: Rearrange the characters of S so no two adjacent characters are the same, or return "" if impossible.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate all permutations of S.
 *  - Return the first permutation with no two equal adjacent characters.
 *  - Return an empty string if none exists.
 * Time: O(n! * n), Space: O(n)
 * Why not enough: factorial; greedy picking from the most frequent character is O(n log k).
 *
 * Approach 2: Greedy with Max-Heap on Frequency
 * Algorithm:
 *  - Count characters into a map and push all entries into pq ordered by highest count.
 *  - Poll first; if sb is empty or first's key differs from the last char of sb, append it and decrement its count.
 *  - Otherwise poll second (return "" if none), append it, decrement it, and push first back.
 *  - Re-offer entries whose count is still non-zero; return sb when pq is empty.
 * Time: O(n log k), Space: O(k)
 *
 * Follow-ups / Watch out:
 *  - Feasible only if max frequency <= (n + 1) / 2; check it first for a quick empty-string answer.
 *  - O(n) alternative: place the most frequent character at even indexes, then fill the rest.
 *  - Variation: distance k apart (Task Scheduler style) needs a cooldown queue.
 */
public class RearrangeCharactersInString {

    public static String rearrangeString(String S) {
        if (S == null || S.length() == 0) {
            return "";
        }
        Map<Character, Integer> map = new HashMap<>();
        for (char c : S.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<Map.Entry<Character, Integer>> pq = new PriorityQueue<>((a, b) -> (b.getValue() - a.getValue()));
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            pq.offer(entry);
        }

        StringBuilder sb = new StringBuilder();
        while (!pq.isEmpty()) {
            Map.Entry<Character, Integer> first = pq.poll();

            if (sb.length() == 0 || first.getKey() != sb.charAt(sb.length() - 1)) {
                sb.append(first.getKey());
                first.setValue(first.getValue() - 1);

                if (first.getValue() != 0) {
                    pq.offer(first);
                }
            } else {
                Map.Entry<Character, Integer> second = pq.poll();
                // we do not have any other characters that different with current
                // string tail
                if (second == null) {
                    return "";
                }
                sb.append(second.getKey());
                second.setValue(second.getValue() - 1);

                if (second.getValue() != 0) {
                    pq.offer(second);
                }
                // DO NOT FORGET to push top frequency entry into queue as well
                pq.offer(first);
            }
        }
        return sb.toString();
    }

    public static void main(String args[]) {
        String str = "bbbaa";
        System.out.println(rearrangeString(str));
    }
}
