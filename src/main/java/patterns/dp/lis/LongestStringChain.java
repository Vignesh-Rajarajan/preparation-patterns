package patterns.dp.lis;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/**
 * https://leetcode.com/problems/longest-string-chain/
 *
 * Problem: Find the longest chain of words where each word is the previous one with exactly one letter added.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each word, recursively try every other word that is one letter longer.
 *  - Move to it if the current word is a predecessor (one character deleted gives the current word).
 *  - Take the longest chain starting at each word and return the best.
 * Time: O(n^2 * L) per start without memo, exponential overall
 * Why not enough: re-explores the same chains; sorting by length plus a hash map gives O(n * L^2).
 *
 * Approach 2: Sort + DP with HashMap
 * Algorithm:
 *  - Sort words by length; state dp[word] = longest chain ending at word.
 *  - For each word, set currLength = 1 and try deleting each character i to form prevWord.
 *  - currLength = max(currLength, dp.getOrDefault(prevWord, 0) + 1).
 *  - Store dp.put(word, currLength) and track maxPath; answer = maxPath.
 * Time: O(n * L^2) (plus sort), Space: O(n * L)
 *
 * Follow-ups / Watch out:
 *  - Sort by length so that every predecessor is processed before the word.
 *  - Generate predecessors by deleting each character (L candidates) instead of comparing with every other word.
 *  - Return the actual chain by remembering the best predecessor per word.
 *  - Duplicate words are overwritten in the map; clarify if repeats exist.
 */
public class LongestStringChain {
    public int longestStrChain(String[] words) {
        Arrays.sort(words, Comparator.comparingInt(String::length)); // sort by length
        Map<String, Integer> dp = new HashMap<>();

        int maxPath = 1;
        // same idea behind the previous approach but performed iteratively.
        for (String word : words) {
            int currLength = 1;
            StringBuilder sb = new StringBuilder(word);
            for (int i = 0; i < word.length(); i++) {
                sb.deleteCharAt(i);
                String prevWord = sb.toString();
                currLength = Math.max(currLength, dp.getOrDefault(prevWord, 0) + 1);
                sb.insert(i, word.charAt(i));
            }
            dp.put(word, currLength);
            maxPath = Math.max(maxPath, currLength);
        }

        return maxPath;
    }
}
