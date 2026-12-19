package patterns.dp.knapsack01;

/**
 * https://leetcode.com/problems/ones-and-zeroes/
 *
 * Problem: Find the largest subset of binary strings that uses at most m zeros and n ones.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each string count its zeros and ones.
 *  - Recurse over the strings with the remaining m zeros and n ones.
 *  - Choose to skip the string, or take it if m >= zeros and n >= ones (count 1 plus the rest).
 *  - Return the maximum of the two choices.
 * Time: O(2^len), Space: O(len) recursion stack
 * Why not enough: exponential; (index, m, n) states repeat.
 *
 * Approach 2: Memoization (findMaxForm / findMaxFormFrom)
 * Algorithm:
 *  - State: memo[m][n][si] = max strings pickable from strs[si..] with m zeros and n ones left.
 *  - Count zeros = countZeros(strs[si]) and ones = length - zeros.
 *  - Include: if m >= zeros && n >= ones, cntIncludeStr = 1 + solve(m - zeros, n - ones, si + 1); exclude: cntExcludeStr = solve(m, n, si + 1).
 *  - Base case: si == strs.length or m == 0 && n == 0 -> 0.
 *  - Answer = max(include, exclude) from (m, n, 0).
 * Time: O(len * m * n), Space: O(len * m * n)
 *
 * Follow-ups / Watch out:
 *  - Reduce the 3D memo to a 2D dp[m+1][n+1], iterating m and n downwards for each string (0/1 knapsack with two capacities).
 *  - memo uses 0 as 'not computed', so states whose true answer is 0 are recomputed; use Integer or -1.
 *  - Count zeros once per string instead of in every recursive call.
 *  - Return the chosen strings by backtracking, or generalise to k resource dimensions.
 */
public class OnesAndZeroes {
    private int[][][] memo;

    public int findMaxForm(String[] strs, int m, int n) {
        memo = new int[m + 1][n + 1][strs.length];
        return findMaxFormFrom(strs, m, n, 0);
    }

    private int findMaxFormFrom(String[] strs, int m, int n, int si) {
        if (si == strs.length || (m == 0 && n == 0)) {
            return 0;
        }
        if (memo[m][n][si] > 0) {
            return memo[m][n][si];
        }
        int cntIncludeStr = 0;
        int zeros = countZeros(strs[si]);
        int ones = strs[si].length() - zeros;
        //for each string, we count the zeroes in it by countZeroesIn(String str) and see if there are enough 0s and 1s for it.
        // If so, we accumulate that string and proceed with the remaining strings, 0s and 1s by means of the following code:
        if (m >= zeros && n >= ones) {
            cntIncludeStr = 1 + findMaxFormFrom(strs, m - zeros, n - ones, si + 1);
        }
        //We also take the other route, which simply skips the string and does not use any 0s and 1s.
        int cntExcludeStr = findMaxFormFrom(strs, m, n, si + 1);
        //Whichever is bigger, is that the result.
        memo[m][n][si] = Math.max(cntIncludeStr, cntExcludeStr);
        return memo[m][n][si];
    }

    private int countZeros(String s) {
        int cntZero = 0;
        for (char c : s.toCharArray()) {
            if (c == '0') {
                cntZero++;
            }
        }
        return cntZero;
    }
}
