package patterns.backtracking.permutations;

/**
 * https://leetcode.com/problems/beautiful-arrangement
 */
/**
 * https://leetcode.com/problems/beautiful-arrangement
 * Problem: Count permutations of 1..n where perm[i] is divisible by i or i is divisible by perm[i] (1-indexed).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate all n! permutations of 1..n.
 *  - For each, check every position i that perm[i] % i == 0 or i % perm[i] == 0.
 *  - Count the permutations that pass.
 * Time: O(n! * n), Space: O(n)
 * Why not enough: it completes each permutation before checking; backtracking rejects a number the moment it violates the divisibility rule at its position.
 *
 * Approach 2: Backtracking
 * Algorithm:
 *  - Fill positions from index = n down to 1; visited[i] marks numbers already used.
 *  - For each number i in 1..n that is unvisited and satisfies index % i == 0 or i % index == 0, mark it visited.
 *  - Recurse to index - 1 and add the returned count.
 *  - Unmark visited[i]; when index == 0 return 1 (a full valid arrangement).
 * Time: O(k) where k is the number of valid partial permutations (at most O(n!)), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - n <= 15 hints at bitmask DP: dp[mask] counts ways to fill positions in order, O(n * 2^n).
 *  - Filling positions from n down to 1 prunes faster because large positions have few valid numbers.
 *  - The result for each n is constant; precomputing a table is a valid trick for repeated queries.
 *  - n = 1 returns 1.
 */
public class BeautifulArrangements {
    public int countArrangement(int n) {
        boolean[] visited = new boolean[n + 1];
        return count(visited, n, n);
    }

    private int count(boolean[] visited, int index, int n) {
        if (index == 0) {
            return 1;
        }
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if ((index % i == 0 || i % index == 0) && !visited[i]) {
                visited[i] = true;
                count += count(visited, index - 1, n);
                visited[i] = false;
            }
        }
        return count;
    }
}
