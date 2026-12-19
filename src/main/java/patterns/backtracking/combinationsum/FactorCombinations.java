package patterns.backtracking.combinationsum;

import java.util.ArrayList;
import java.util.List;

/**
 * https://leetcode.com/problems/factor-combinations
 */
/**
 * https://leetcode.com/problems/factor-combinations
 * Problem: Return all combinations of factors (2..n-1) whose product equals n.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try every number i from 2 to n-1 as a factor.
 *  - For each factor that divides n, recurse on n / i the same way and collect factor lists.
 *  - Sort each list and add it to a set to remove permutations of the same factors.
 *  - Return the set as a list.
 * Time: exponential in the number of divisors, Space: O(log n) depth plus the set
 * Why not enough: it generates permutations of the same factor multiset and needs a set to dedupe; passing the start factor keeps factors non-decreasing and avoids that.
 *
 * Approach 2: Backtracking
 * Algorithm:
 *  - Call helper(result, item, n, 2) with an empty item list.
 *  - If n <= 1 and item.size() > 1, add a copy of item to result.
 *  - For i from start to n, if n % i == 0 add i to item and recurse with n / i and start i (keeps factors non-decreasing).
 *  - Remove the last element of item to backtrack.
 * Time: O(n log n) approx (number of factor lists), Space: O(log n)
 *
 * Follow-ups / Watch out:
 *  - n <= 3 returns an empty list because n itself is excluded (n = 1 and prime n have no factorisation).
 *  - Looping start up to sqrt(n) instead of n is a large speed-up (see Factoring).
 *  - Only the count is needed: memoize on (n, start) or use DP over divisors.
 *  - Returning n itself as a one-element list is excluded by the item.size() > 1 check.
 */
public class FactorCombinations {

    public List<List<Integer>> getFactors(int n) {
        List<List<Integer>> result = new ArrayList<>();
        helper(result, new ArrayList<Integer>(), n, 2);
        return result;
    }

    public void helper(List<List<Integer>> result, List<Integer> item, int n, int start) {
        if (n <= 1) {
            if (item.size() > 1) {
                result.add(new ArrayList<>(item));
            }
            return;
        }

        for (int i = start; i <= n; ++i) {
            if (n % i == 0) {
                item.add(i);
                helper(result, item, n / i, i);
                item.remove(item.size() - 1);
            }
        }
    }
}
