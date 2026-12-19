package patterns.dp.wordbreak;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

// https://leetcode.com/problems/word-break/
/**
 * https://leetcode.com/problems/word-break/
 *
 * Problem: Check whether string s can be segmented into words from wordDict.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recurse on the start index.
 *  - Try every end index i: if s[start..i) is in the dictionary and the rest can be broken, return true.
 *  - Base case: start == s.length() -> true.
 *  - Return false if no split works.
 * Time: O(2^n), Space: O(n) recursion stack
 * Why not enough: strings like 'aaaa...b' fail after exploring exponentially many splits; memoising by start index fixes it.
 *
 * Approach 2: Tabulation (wordBreak)
 * Algorithm:
 *  - Put wordDict into a HashSet set; state dp[i] = true if s[0..i-1] can be segmented; base case dp[0] = true.
 *  - For each i from 1 to n, try split points j < i.
 *  - dp[i] = dp[j] && set.contains(s.substring(j, i)); break on the first true.
 *  - Answer = dp[s.length()].
 * Time: O(n^2) (plus substring cost), Space: O(n)
 *
 * Approach 3: Memoization (wordBreakRec / helper)
 * Algorithm:
 *  - State: canBreak[startIdx] = can s[startIdx..] be segmented.
 *  - Base case: startIdx == s.length() -> true.
 *  - Try each end i from startIdx + 1 to n; if wordSet contains s.substring(startIdx, i) and helper(i) is true, res = true and stop.
 *  - Cache canBreak[startIdx] = res; answer = helper(s, 0).
 * Time: O(n^2) (plus substring cost), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Word Break II (return all sentences) needs backtracking and can be exponential in output size.
 *  - Limit inner loops to the maximum dictionary word length, or use a Trie, to avoid O(n^2) substring work.
 *  - Use a HashSet for O(1) lookups; substring creation costs O(L).
 *  - Empty string is breakable; dictionary may contain repeated words.
 */
class WordBreak {

/**
|T| | | |T| | | |T|
 0 1 2 3 4 5 6 7 8
*/
    public boolean wordBreak(String s, List<String> wordDict) {
        if (s == null) {
            return false;
        }
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        Set<String> set = new HashSet<>(wordDict);

        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                dp[i] = dp[j] && set.contains(s.substring(j, i));
                if (dp[i]) {
                    break;
                }
            }
        }

        return dp[s.length()];
    }

    public boolean wordBreakRec(String s, List<String> wordDict) {
        // create the memoization array to save results and avoid repeat computations
        Boolean[] canBreak = new Boolean[s.length()];

        // convert the list into set for faster lookup
        Set<String> wordSet = new HashSet<>(wordDict);

        // recursion with memoization
        return helper(s, 0, wordSet, canBreak);
    }

    private boolean helper(String s, int startIdx, Set<String> wordSet, Boolean[] canBreak) {
        // in case we've reached the end of string, return true
        if (startIdx == s.length()) return true;
        // else if we've already computed on current substring before
        if (canBreak[startIdx] != null) return canBreak[startIdx]; // auto-unboxing

        boolean res = false;
        // iterate through all indices after startIdx, explore every possible word
        for (int i = startIdx + 1; i <= s.length(); i++) {
            // We need to check substrings up to and including the last character
            //The substring() method's endIndex is exclusive,
            // so to include the last character we need to go up to length
            String currWord = s.substring(startIdx, i);
            // skip if this is not a word in the input dictionary
            // recursively call upon the rest of string
            if (wordSet.contains(currWord) && helper(s, i, wordSet, canBreak)) {
                res = true;
                break; // we don't need to check other words from wordDict for that position
            }
        }
        // add result to memo and return the result
        canBreak[startIdx] = res;
        return res;
    }
}