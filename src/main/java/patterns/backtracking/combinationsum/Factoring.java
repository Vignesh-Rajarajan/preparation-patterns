package patterns.backtracking.combinationsum;

import java.util.ArrayList;
import java.util.List;

// https://leetcode.ca/2016-08-10-254-Factor-Combinations/
/**
 * https://leetcode.ca/2016-08-10-254-Factor-Combinations/
 * Problem: Return all ways to write n as a product of factors greater than 1 (excluding n itself).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try every i from 2 to n-1; if i divides n, record [i, n / i].
 *  - Recurse on n / i to split it further, prepending i to each result.
 *  - Sort each list and put it in a set to remove duplicates.
 *  - Return the set as a list.
 * Time: O(n * number of factorizations), Space: O(log n) plus the set
 * Why not enough: scanning up to n and deduping with a set is wasteful; limiting i to i * i <= target with a non-decreasing start factor generates each factorization once.
 *
 * Approach 2: Backtracking up to sqrt
 * Algorithm:
 *  - Call backtrack(n, 2, currentPath, results) starting with factor 2.
 *  - For i from startFactor while i * i <= target, check target % i == 0.
 *  - Add i to currentPath, save currentPath + (target / i) as one combination in results.
 *  - Recurse with backtrack(target / i, i, ...) to split further, then removeLast().
 * Time: O(n^(1/2) * number of factorizations), Space: O(log n)
 *
 * Follow-ups / Watch out:
 *  - Prime n or n < 4 returns an empty list.
 *  - Overflow: i * i can overflow int for n near 2^31; use i <= target / i.
 *  - Perfect squares: i == target / i must be allowed once (e.g. 16 = 4 * 4).
 *  - Same problem as FactorCombinations; the sqrt bound is the only difference.
 */
public class Factoring {
    public List<List<Integer>> getFactors(int n) {
        List<List<Integer>> results = new ArrayList<>();
        // Start the recursion with an empty path and the first possible factor (2)
        backtrack(n, 2, new ArrayList<>(), results);
        return results;
    }

    private void backtrack(int target, int startFactor, List<Integer> currentPath, List<List<Integer>> results) {
        // Look for factors from startFactor up to sqrt(target)
        for (int i = startFactor; i * i <= target; i++) {
            if (target % i == 0) {
                //currentPath.add(2); Path is now [2]
                //List<Integer> combination = new ArrayList<>(currentPath); [2]
                //combination.add(12 / 2) [2, 6]
                //results.add(combination); // Result [2, 6] is saved!
                currentPath.add(i);
                List<Integer> combination = new ArrayList<>(currentPath);
                combination.add(target / i);
                results.add(combination);

                //Now we ask the code: "Hey, can you factorize 6, using factors no smaller than 2?"
                // Inside this new call, it finds $i = 2$ again (because $6 \div 2 = 3$).
                // It adds 2 to the path: currentPath is now [2, 2].It adds the "Stop Here" result: [2, 2, 3].
                // It tries to go deeper into 3, but $i \times i \le 3$ fails (since $2 \times 2 > 3$), so that branch ends.
                backtrack(target / i, i, currentPath, results);

                // 4. Backtrack: remove the last factor to try the next 'i'
                //Once we've exhausted all possibilities for the number 6,
                // we need to go back and try different factors for our original 12 (like 3).
                //If we didn't "erase" the scratchpad, when we moved on to factor 3,
                //our list would still have the old 2s in it!
                currentPath.removeLast();
            }
        }
    }
}
