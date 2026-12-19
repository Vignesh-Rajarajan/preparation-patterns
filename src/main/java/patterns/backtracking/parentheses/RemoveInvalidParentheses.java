package patterns.backtracking.parentheses;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * https://leetcode.com/problems/remove-invalid-parentheses/
 * Problem: Remove the minimum number of invalid parentheses to make the string valid; return all unique results.
 *
 * Method: removeInvalidParentheses()
 * Approach 1: Brute Force: all subsequences (not implemented here)
 * Algorithm:
 *  - Generate every subsequence of s by deciding for each parenthesis whether to keep or remove it (2^n).
 *  - Check each candidate with a balance counter.
 *  - Track the maximum length among valid candidates (equals minimum removals).
 *  - Return the distinct valid candidates of that maximum length.
 * Time: O(n * 2^n), Space: O(2^n)
 * Why not enough: it enumerates all subsequences even after a valid one is found; BFS stops at the first level containing a valid string and DFS removes only what is provably extra.
 *
 * Approach 2: BFS
 * Algorithm:
 *  - Start with s in the queue and in the visited set.
 *  - Poll a string; if isValid(s), add it to res and set found = true.
 *  - Once found, stop generating new strings (continue), but finish processing the rest of the current level.
 *  - Otherwise remove each '(' or ')' at index i to build t and enqueue it if not visited.
 * Time: O(n * 2^n), Space: O(2^n)
 *
 * Method: removeInvalidParenthesesDFS()
 * Approach 3: DFS with Minimal Removals
 * Algorithm:
 *  - Scan s counting numOpenParen and numClosedParen; the first time closed > open, an extra ')' exists.
 *  - Try removing each ')' from jStart to i (skipping consecutive duplicates) and recurse with iStart = i, jStart = j.
 *  - If no extra ')' is found, reverse the string and repeat with the roles of '(' and ')' swapped.
 *  - After the second pass, add the re-reversed string to output.
 * Time: O(2^n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Letters must be preserved; only parentheses are removed.
 *  - Return all unique strings at the minimum removal count; an already valid string returns itself, and a string with no valid result returns [""].
 *  - BFS visited set is essential to avoid regenerating the same string via different removal orders.
 *  - DFS variant avoids the exponential string explosion by removing only the first unmatched ')' each pass; reversing handles the unmatched '('.
 */
public class RemoveInvalidParentheses {
    public List<String> removeInvalidParentheses(String s) {
        List<String> res = new ArrayList<>();

        // sanity check
        if (s == null) return res;

        Set<String> visited = new HashSet<>();
        Deque<String> queue = new ArrayDeque<>();

        // initialize
        queue.add(s);
        visited.add(s);

        boolean found = false;

        while (!queue.isEmpty()) {
            s = queue.poll();

            if (isValid(s)) {
                // found an answer, add to the result
                res.add(s);
                found = true;
            }
            /**
             * this ensures once we've found a valid parentheses pattern,
             * we don't do any further bfs using items pending in the queue since any further bfs would only yield strings of smaller length.
             * However the items already in queue need to be processed since there could be other solutions of the same length.
             * great solution.
             */
            if (found) continue;

            // generate all possible states
            for (int i = 0; i < s.length(); i++) {
                // we only try to remove left or right paren
                if (s.charAt(i) != '(' && s.charAt(i) != ')') continue;

                String t = s.substring(0, i) + s.substring(i + 1);

                if (!visited.contains(t)) {
                    // for each state, if it's not visited, add it to the queue
                    queue.add(t);
                    visited.add(t);
                }
            }
        }

        return res;
    }

    // helper function checks if string s contains valid parentheses
    boolean isValid(String s) {
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') count++;
            if (c == ')' && count-- == 0) return false;
        }

        return count == 0;
    }


    public List<String> removeInvalidParenthesesDFS(String s) {
        List<String> output = new ArrayList<>();
        removeHelper(s, output, 0, 0, '(', ')');
        return output;
    }

    public void removeHelper(String s, List<String> output, int iStart, int jStart, char openParen, char closedParen) {
        int numOpenParen = 0, numClosedParen = 0;
        for (int i = iStart; i < s.length(); i++) {
            if (s.charAt(i) == openParen) numOpenParen++;
            if (s.charAt(i) == closedParen) numClosedParen++;
            if (numClosedParen > numOpenParen) { // We have an extra closed paren we need to remove
                for (int j = jStart; j <= i; j++) // Try removing one at each position, skipping duplicates
                    if (s.charAt(j) == closedParen && (j == jStart || s.charAt(j - 1) != closedParen))
                        // Recursion: iStart = i since we now have valid # closed parenthesis thru i. jStart = j prevents duplicates
                        removeHelper(s.substring(0, j) + s.substring(j + 1, s.length()), output, i, j, openParen, closedParen);
                return; // Stop here. The recursive calls handle the rest of the string.
            }
        }
        // No invalid closed parenthesis detected. Now check opposite direction, or reverse back to original direction.
        String reversed = new StringBuilder(s).reverse().toString();
        if (openParen == '(')
            removeHelper(reversed, output, 0, 0, ')', '(');
        else
            output.add(reversed);
    }
}
