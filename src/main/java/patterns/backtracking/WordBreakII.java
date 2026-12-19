package patterns.backtracking;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * https://leetcode.com/problems/word-break-ii/
 * tricky WordBreak
 */
/**
 * https://leetcode.com/problems/word-break-ii/
 * Problem: Return all sentences formed by inserting spaces in s so every word is in the dictionary.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Insert a space or not between each pair of adjacent characters (2^(n-1) splits).
 *  - Split the string into words for each choice.
 *  - Check that every word is in the dictionary.
 *  - Collect the sentences that pass.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: it validates complete splits; recursion only extends with dictionary words, and memoization on index would avoid recomputation.
 *
 * Approach 2: Backtracking
 * Algorithm:
 *  - Put wordDict into the HashSet wordSet and call backtrack(s, 0, cur).
 *  - When i == s.length(), add String.join(" ", cur) to res.
 *  - For j from i to s.length()-1, take w = s.substring(i, j + 1).
 *  - If wordSet contains w, add it to cur, recurse with j + 1, and removeLast().
 * Time: O(2^n * n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Exponential output case: s = "aaaa...a" with dict {a, aa, aaa}; add memoization (index -> sentences) or first run WordBreak I as a feasibility check.
 *  - Words may be reused; dictionary duplicates are removed by the HashSet.
 *  - No valid split returns an empty list (not [""]).
 *  - Limit the inner loop to the maximum dictionary word length to avoid useless substrings.
 */
public class WordBreakII {
    private Set<String> wordSet;
    private List<String> res;

    public List<String> wordBreak(String s, List<String> wordDict) {
        wordSet = new HashSet<>(wordDict);
        res = new ArrayList<>();
        List<String> cur = new ArrayList<>();
        backtrack(s, 0, cur);
        return res;
    }

    private void backtrack(String s, int i, List<String> cur) {
        if (i == s.length()) {
            res.add(String.join(" ", cur));
            return;
        }

        //int j = i: This says, "Start looking at the string exactly where the last word ended."
        //If you just finished the word "cat," your next search starts at the very next letter.
        for (int j = i; j < s.length(); j++) {
            //String w = s.substring(i, j + 1): This is the "slicing" action.
            // It grabs a chunk of the string starting from your current position i up to the current letter j.
            String w = s.substring(i, j + 1);
            if (wordSet.contains(w)) {
                cur.add(w);
                backtrack(s, j + 1, cur);
                cur.removeLast();
            }
        }
    }
}