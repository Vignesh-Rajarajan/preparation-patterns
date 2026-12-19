package patterns.backtracking;

import java.util.HashSet;
import java.util.Set;

/**
 * https://leetcode.com/problems/split-a-string-into-the-max-number-of-unique-substrings/
 * Problem: Split a string into the maximum number of unique non-empty substrings.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate all 2^(n-1) ways to place cuts between characters.
 *  - For each split put the pieces in a HashSet.
 *  - If the set size equals the number of pieces they are all unique; record the count.
 *  - Return the maximum.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: same as MaxUniqueSplit it expands every split; adding the bound set.size() + remaining <= max prunes it (see MaxUniqueSplit).
 *
 * Approach 2: Backtracking
 * Algorithm:
 *  - recursionHelper(s, index, cache, result) updates result[0] = max(result[0], cache.size()) when index == s.length().
 *  - For i from index, take temp = s.substring(index, i + 1).
 *  - Skip it if cache contains temp; otherwise add it and recurse with i + 1.
 *  - Remove temp from cache to backtrack.
 * Time: O(2^n * n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Without the pruning bound this version is the plain backtracking baseline for MaxUniqueSplit.
 *  - Substring creation costs O(n) per step; a rolling hash or trie could reduce that.
 *  - The doc comment inside the class is a pasted alternative, not a second implementation.
 *  - n <= 16 in the original problem; larger inputs need heuristics since the problem is NP-hard.
 */
public class SplitUniqueSubstring {
    public int maxUniqueSplit(String s) {
        int[] result= new int[]{0};
        recursionHelper(s, 0, new HashSet<>(), result);
        return result[0];
    }

    /**
     *   if(start == s.length()) {
     *             max = Math.max(max, h.size());
     *         }
     *         String res = "";
     *
     *         for(int i = start;i < s.length();i++) {
     *             res += s.charAt(i);
     *             if(h.contains(res)) continue;
     *             h.add(res);
     *             backtrack(s, i+1, h);
     *             h.remove(res);
     *         }
     *     }
     */
    public void recursionHelper(String s, int index, Set<String> cache, int[] result){
        if(index==s.length()) {
            result[0]=Math.max(result[0],cache.size());
            return;
        }

        for(int i= index;i<s.length();i++){
            String temp = s.substring(index,i+1);
            if(cache.contains(temp)) continue;
            cache.add(temp);
            recursionHelper(s,i+1,cache,result);
            cache.remove(temp);
        }
    }
}
