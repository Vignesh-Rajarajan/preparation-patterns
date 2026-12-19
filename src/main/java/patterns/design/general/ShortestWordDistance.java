package patterns.design.general;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * https://leetcode.com/problems/shortest-word-distance-ii
 */
/**
 * https://leetcode.com/problems/shortest-word-distance-ii
 * Problem: Shortest distance between two words in a word list (variants II, III and I).
 *
 * Method: shortest() / constructor - HashMap of Word -> Sorted Index List + Two Pointers
 * Algorithm:
 *  - The constructor builds locations: word -> list of indices (naturally sorted).
 *  - shortest(word1, word2): get loc1 and loc2 and use pointers l1, l2 starting at 0.
 *  - Update minDiff = min(minDiff, |loc1[l1] - loc2[l2]|).
 *  - Advance the pointer with the smaller index and repeat until one list is exhausted.
 *  - Brute force: for each occurrence of word1, scan the whole list for word2 and keep the min distance (O(n^2)).
 * Time: O(a + b) per query, Space: O(n)
 *
 * Method: shortestWordDistance() - Single Pass with Two Pointers (words may be equal)
 * Algorithm:
 *  - Iterate i over words, tracking last positions p1 (word1) and p2 (word2); same = word1.equals(word2).
 *  - If words[i] equals word1: when same, first copy p2 = p1; then set p1 = i.
 *  - Else if words[i] equals word2, set p2 = i.
 *  - Whenever both p1 and p2 are set, update min = min(min, |p1 - p2|).
 *  - Brute force: for every pair (i, j) with words[i]==word1 and words[j]==word2 and i != j, update the min |i - j| (O(n^2)).
 * Time: O(n), Space: O(1)
 *
 * Method: shortestDistance() - Single Pass with Two Indices
 * Algorithm:
 *  - Iterate i over words, tracking index1 (word1) and index2 (word2), both starting at -1.
 *  - When words[i] equals word1, set index1 = i and, if index2 >= 0, update ret = min(ret, i - index2).
 *  - When words[i] equals word2, set index2 = i and, if index1 >= 0, update ret = min(ret, i - index1).
 *  - Return ret.
 *  - Brute force: for every pair (i, j) with words[i]==word1 and words[j]==word2, update the min |i - j| (O(n^2)).
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Repeated queries (variant II): precompute index lists once; merge with two pointers per query.
 *  - word1 == word2 requires distinct indices - that is the whole point of the same flag.
 *  - Words guaranteed present? Otherwise return a sentinel (-1 / MAX).
 *  - Many queries with huge lists: binary search the smaller list into the larger one.
 */
public class ShortestWordDistance {

    HashMap<String, ArrayList<Integer>> locations;

    public ShortestWordDistance(String[] words) {
        this.locations = new HashMap<>();

        // Prepare a mapping from a word to all it's locations (indices).
        for (int i = 0; i < words.length; i++) {
            ArrayList<Integer> loc = this.locations.getOrDefault(words[i], new ArrayList<>());
            loc.add(i);
            this.locations.put(words[i], loc);
        }
    }

    public int shortest(String word1, String word2) {
        ArrayList<Integer> loc1, loc2;

        // Location lists for both the words
        // the indices will be in SORTED order by default
        loc1 = this.locations.get(word1);
        loc2 = this.locations.get(word2);

        int l1 = 0, l2 = 0, minDiff = Integer.MAX_VALUE;
        while (l1 < loc1.size() && l2 < loc2.size()) {
            minDiff = Math.min(minDiff, Math.abs(loc1.get(l1) - loc2.get(l2)));
            if (loc1.get(l1) < loc2.get(l2)) {
                l1++;
            } else {
                l2++;
            }
        }

        return minDiff;
    }

    /**
     * https://leetcode.com/problems/shortest-word-distance-iii
     */
    public int shortestWordDistance(String[] words, String word1, String word2) {
        int min = Integer.MAX_VALUE;
        int p1 = -1;
        int p2 = -1;
        boolean same = word1.equals(word2);
        for (int i = 0; i < words.length; i++) {
            if (words[i].equals(word1)) {
                if (same) {
                    p2 = p1;  // Deal with another pointer too
                }
                p1 = i;
            } else if (words[i].equals(word2)) {
                p2 = i;
            }

            if (p1 != -1 && p2 != -1) {
                min = Math.min(min, Math.abs(p1 - p2));
            }
        }
        return min;
    }

    public int shortestDistance(String[] words, String word1, String word2) {
        int ret = Integer.MAX_VALUE, index1 = -1, index2 = -1;
        for (int i = 0; i < words.length; i++) {
            if (words[i].equals(word1)) {
                index1 = i;
                if (index2 >= 0) ret = Math.min(ret, i - index2);
            } else if (words[i].equals(word2)) {
                index2 = i;
                if (index1 >= 0) ret = Math.min(ret, i - index1);
            }
        }
        return ret;
    }
}
