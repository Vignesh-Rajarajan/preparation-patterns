package patterns.dp.knapsack01;

// https://www.naukri.com/code360/problems/count-subsets-with-sum-k
/**
 * https://www.naukri.com/code360/problems/count-subsets-with-sum-k
 *
 * Problem: Count the subsets of arr whose elements sum to exactly sum.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recurse from the last (or first) index choosing to take or skip each element.
 *  - Taking an element reduces the remaining target by arr[index].
 *  - When the elements are exhausted, count 1 if target == 0 else 0.
 *  - Return the sum of both branches.
 * Time: O(2^n), Space: O(n) recursion stack
 * Why not enough: overlapping (index, target) subproblems; memoisation or a table makes it O(n * sum).
 *
 * Approach 2: Tabulation (findWays)
 * Algorithm:
 *  - State: dp[i][j] = number of subsets of arr[0..i] with sum j.
 *  - Base case: dp[0][0] = 1, dp[0][arr[0]] = 1 if arr[0] <= sum; dp[0][0] = 2 when arr[0] == 0.
 *  - Transition: dp[index][target] = (dp[index-1][target] + dp[index-1][target - arr[index]] if arr[index] <= target) % MOD.
 *  - Answer = dp[n-1][sum].
 * Time: O(n * sum), Space: O(n * sum)
 *
 * Approach 3: Memoization (countSubsets / solve)
 * Algorithm:
 *  - State: dp[index][target] = ways using arr[0..index] to make target.
 *  - Transition: notTake = solve(index-1, target); take = solve(index-1, target - arr[index]) if arr[index] <= target.
 *  - Base case: index < 0 -> 1 if target == 0 else 0.
 *  - Answer = solve(n-1, sum), modulo MOD.
 * Time: O(n * sum), Space: O(n * sum)
 *
 * Follow-ups / Watch out:
 *  - Zeros in arr: each zero doubles the count (take or skip, same sum) - handled by dp[0][0] = 2 when arr[0] == 0 and by the index < 0 base case.
 *  - Space optimisation: roll to a 1D array and iterate target from high to low so each element is used once.
 *  - Results are returned modulo 1e9+7; keep the addition in long before the modulo.
 *  - Large sum makes the table big; mention bitset or meet-in-the-middle only for decision (not counting) variants.
 */
public class CountSubsetSumEqualToK {

    public static int findWays(int[] arr, int sum) {
        int n = arr.length;
        final int MOD = 1000000007;

        // dp[i][j] represents number of subsets using elements from index 0 to i that sum to j
        int[][] dp = new int[n][sum + 1];

        // Initialize base case for first element (index 0)
        // If arr[0] is 0, there are two ways to make sum 0 - take it or leave it
        dp[0][0] = 1;
        if (arr[0] <= sum) {
            dp[0][arr[0]] = 1;
        }
        // Special case: if first element is 0, we have two ways to make sum 0
        if (arr[0] == 0) {
            dp[0][0] = 2;
        }

        // Fill the dp table
        for (int index = 1; index < n; index++) {
            for (int target = 0; target <= sum; target++) {
                // Don't take current element
                long notTake = dp[index - 1][target];

                // Take current element if possible
                long take = 0;
                if (arr[index] <= target) {
                    take = dp[index - 1][target - arr[index]];
                }

                // Store result with modulo
                dp[index][target] = (int) ((take + notTake) % MOD);
            }
        }

        return dp[n - 1][sum];
    }

    public static int countSubsets(int[] arr, int sum) {
        int n = arr.length;
        Integer[][] dp = new Integer[n][sum + 1];
        return solve(arr, n - 1, sum, dp);
    }

    private static int solve(int[] arr, int index, int target, Integer[][] dp) {
        final int MOD = 1000000007;
        if (index < 0) { // remember this condition tricky
            // Return 1 only if target is 0, meaning we found a valid subset
            return target == 0 ? 1 : 0;
        }

        // If already calculated, return from memo
        if (dp[index][target] != null) {
            return dp[index][target];
        }

        // Don't take current element
        long notTake = solve(arr, index - 1, target, dp);

        // Take current element if it doesn't exceed target
        long take = 0;
        if (arr[index] <= target) {
            take = solve(arr, index - 1, target - arr[index], dp);
        }
        return dp[index][target] = (int) ((take + notTake) % MOD);
    }

    public static void main(String[] args) {
        int[] num = {0, 1, 3};
        int k = 4;
        System.out.println(countSubsets(num, k));
    }
}
