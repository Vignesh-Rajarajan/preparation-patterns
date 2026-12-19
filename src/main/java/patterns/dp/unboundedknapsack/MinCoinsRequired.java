package patterns.dp.unboundedknapsack;


//https://leetcode.com/problems/coin-change

import java.util.Arrays;

/**
 * Problem: Fewest coins needed to make amount (unlimited coins), or -1 if impossible.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recurse on the remaining amount.
 *  - For each coin c <= amount compute 1 + solve(amount - c).
 *  - Return the minimum over all coins; amount == 0 -> 0.
 *  - Unreachable states return a large sentinel.
 * Time: O(coins^amount), Space: O(amount) recursion stack
 * Why not enough: exponential; amounts repeat so DP caches them.
 *
 * Approach 2: Memoization (coinChange / recursionUtil)
 * Algorithm:
 *  - State: cache[idx][amount] = min coins using coins[0..idx] to make amount.
 *  - Base case: amount == 0 -> 0; amount < 0 or idx < 0 -> Integer.MAX_VALUE - 1 (impossible).
 *  - Transition: min(1 + recursionUtil(idx, amount - coins[idx]), recursionUtil(idx-1, amount)).
 *  - Answer = result, or -1 if it equals MAX_VALUE - 1.
 * Time: O(n * amount), Space: O(n * amount)
 *
 * Approach 3: Tabulation (coinChangeTabulation)
 * Algorithm:
 *  - State: dp[i][j] = min coins using the first i coins to make j.
 *  - Base case: dp[0][0] = 0; dp[0][j] = amount + 1 (impossible).
 *  - Transition: dp[i][j] = min(dp[i-1][j], 1 + dp[i][j - coins[i-1]]) if j >= coins[i-1].
 *  - Answer = dp[coins.length][amount], or -1 if it equals amount + 1.
 * Time: O(n * amount), Space: O(n * amount)
 *
 * Approach 4: Space-Optimised DP (coinChangeSpaceOptimised)
 * Algorithm:
 *  - State: dp[a] = min coins to make a; filled with amount + 1, dp[0] = 0.
 *  - For each coin and currentAmount >= coin: dp[currentAmount] = min(dp[currentAmount], 1 + dp[currentAmount - coin]).
 *  - Answer = dp[amount], or -1 if dp[amount] > amount.
 * Time: O(n * amount), Space: O(amount)
 *
 * Follow-ups / Watch out:
 *  - Greedy (largest coin first) only works for special coin systems; DP is needed in general.
 *  - Sentinel overflow: using MAX_VALUE + 1 overflows; the code uses MAX_VALUE - 1 or amount + 1.
 *  - Return -1 when the amount is unreachable; amount == 0 returns 0.
 *  - Recover the actual coins by recording the choice at each amount; BFS over amounts is an alternative.
 */
public class MinCoinsRequired {

    public int coinChange(int[] coins, int amount) {
        Integer[][] cache = new Integer[coins.length][amount + 1];
        int result = recursionUtil(coins, coins.length - 1, amount, cache);
        return result == Integer.MAX_VALUE - 1 ? -1 : result;
    }

    int recursionUtil(int[] coins, int idx, int amount, Integer[][] cache) {
        if (amount == 0) {
            return 0; // Need 0 coins to make amount 0
        }
        if (amount < 0 || idx < 0) {
            return Integer.MAX_VALUE - 1; // Invalid/impossible case
        }

        if (cache[idx][amount] != null) {
            return cache[idx][amount];
        }
        // Use current coin and stay at same index (since we can reuse)
        int include = 1 + recursionUtil(coins, idx, amount - coins[idx], cache); // Add 1 for the coin we used
        // Don't use current coin at all - move to next coin
        int exclude = recursionUtil(coins, idx - 1, amount, cache);

        return cache[idx][amount] = Math.min(include, exclude);
    }

    //Initial dp array: coins = [1,2,5], amount = 5:
    //     0  1  2  3  4  5
    //0: [ 0, 6, 6, 6, 6, 6]
    //1: [ 0, 0, 0, 0, 0, 0]
    //2: [ 0, 0, 0, 0, 0, 0]
    //3: [ 0, 0, 0, 0, 0, 0]
    public int coinChangeTabulation(int[] coins, int amount) {
        int[][] dp = new int[coins.length + 1][amount + 1];

        // Initialize first row (except dp[0][0]) with impossible value
        // This represents the case when we have no coins but need some amount
        for (int j = 1; j <= amount; j++) {
            dp[0][j] = amount + 1;  // Using amount+1 as impossible value
        }

        for (int i = 1; i <= coins.length; i++) {
            for (int j = 1; j <= amount; j++) {

                // Don't take current coin
                int without = dp[i - 1][j];
                // Take current coin if possible
                int with = amount + 1;
                if (j - coins[i - 1] >= 0) {
                    with = 1 + dp[i][j - coins[i - 1]];
                }
                dp[i][j] = Math.min(with, without);
            }
        }

        return dp[coins.length][amount] == amount + 1 ? -1 : dp[coins.length][amount];

    }

    //coins = [1,2,5], amount = 11
    //Initial: [0, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12]
    //After processing amount = 1:
    //[0, 1, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12]
    //(used coin 1)
    //After amount = 2:
    //[0, 1, 1, 12, 12, 12, 12, 12, 12, 12, 12, 12]
    //(used coin 2)
    //After amount = 3:
    //[0, 1, 1, 2, 12, 12, 12, 12, 12, 12, 12, 12]
    //(used coin 1)
    // ...
    // Final array:
    //[0, 1, 1, 2, 2, 1, 2, 2, 3, 3, 2, 3]
    public int coinChangeSpaceOptimised(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        // Initialize with amount + 1 (impossible value as we need minimum)
        Arrays.fill(dp, amount + 1);
        // Base case: 0 amount needs 0 coins
        dp[0] = 0;
        // Try each coin
        for (int coin : coins) {
            // For each amount from 1 to target
            for (int currentAmount = 1; currentAmount <= amount; currentAmount++) {
                if (coin <= currentAmount) {
                    dp[currentAmount] = Math.min(dp[currentAmount],
                            1 + dp[currentAmount - coin]);
                }
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];
    }

}
