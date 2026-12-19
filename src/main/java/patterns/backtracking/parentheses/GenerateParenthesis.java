package patterns.backtracking.parentheses;

import java.util.ArrayList;
import java.util.List;

/**
 * https://leetcode.com/problems/generate-parentheses/
 */
/**
 * https://leetcode.com/problems/generate-parentheses/
 * Problem: Generate all combinations of n pairs of well-formed parentheses.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate all 2^(2n) strings of '(' and ')'.
 *  - For each, scan with a balance counter.
 *  - Keep strings where the balance never goes negative and ends at 0.
 * Time: O(2^(2n) * n), Space: O(n)
 * Why not enough: it builds 4^n strings, but only Catalan(n) are valid; the open/close counters let DFS generate only valid prefixes.
 *
 * Approach 2: Backtracking with open/close counters
 * Algorithm:
 *  - Start generateUtil with an empty StringBuilder paran and open = close = 0.
 *  - If close == n, add paran to result (n valid pairs built).
 *  - If close < open, append ")" and recurse with close + 1, then deleteCharAt the last char.
 *  - If open < n, append "(" and recurse with open + 1, then deleteCharAt the last char.
 * Time: O(4^n / sqrt(n)), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Count only: Catalan number C(2n, n) / (n + 1), or DP over splits.
 *  - n = 0 returns [""] in some definitions; n = 1 returns ["()"].
 *  - Several bracket types (), [], {}: need a stack or per-type counters while generating.
 *  - Iterative version: build by levels (insert a pair into every position) but duplicates then need a set.
 */
class GenerateParenthesis {

    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        if (n == 0)
            return result;
        // initially we send empty string and target number of pairs needed
        generateUtil(n, new StringBuilder(), 0, 0, result);

        return result;
    }

    public void generateUtil(int n, StringBuilder paran, int open, int close, List<String> result) {
        if (close == n) { // when close reaches n, we know n pairs have been created
            result.add(paran.toString());
            return;
        }

        if (close < open) { // when close is less than open we add a close and proceed
            paran.append(")");
            generateUtil(n, paran, open, close + 1, result);
            paran.deleteCharAt(paran.length() - 1); // backtracking to remove the last seen
        }
        if (open < n) {
            paran.append("(");
            generateUtil(n, paran, open + 1, close, result);
            paran.deleteCharAt(paran.length() - 1);

        }

    }

}