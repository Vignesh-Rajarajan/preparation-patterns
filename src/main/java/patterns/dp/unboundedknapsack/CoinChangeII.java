package patterns.dp.unboundedknapsack;

// https://leetcode.com/problems/coin-change-2/
/**
 * https://leetcode.com/problems/coin-change-2/
 *
 * Problem: Count the number of combinations of coins that make up amount (unlimited coins of each kind).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recurse over coin index and the remaining amount.
 *  - Use the current coin (stay on the same coin, amount - coin) or skip it (move to the previous coin).
 *  - amount == 0 -> 1 way; amount < 0 or no coins left -> 0.
 *  - Return the sum of the two branches.
 * Time: O(2^(amount + n)), Space: O(amount) recursion stack
 * Why not enough: exponential; (coin, amount) states repeat.
 *
 * Approach 2: Memoization (change / recursionUtil)
 * Algorithm:
 *  - State: cache[idx][amount] = combinations using coins[0..idx] to make amount.
 *  - Base case: amount < 0 -> 0; idx < 0 -> 1 if amount == 0 else 0.
 *  - Transition: include = recursionUtil(idx, amount - coins[idx]) (stay on same coin) + exclude = recursionUtil(idx-1, amount).
 *  - Answer = recursionUtil(coins.length-1, amount).
 * Time: O(n * amount), Space: O(n * amount)
 *
 * Approach 3: Space-Optimised DP (changeOptimised)
 * Algorithm:
 *  - State: dp[a] = number of combinations that make amount a; base case dp[0] = 1.
 *  - Loop coins in the outer loop so each combination is counted once (no permutations).
 *  - For each coin and currentAmount >= coin: dp[currentAmount] += dp[currentAmount - coin].
 *  - Answer = dp[amount].
 * Time: O(n * amount), Space: O(amount)
 *
 * Follow-ups / Watch out:
 *  - Combinations vs permutations: coins in the outer loop counts each multiset once; amount outer loop counts ordered sequences (Combination Sum IV).
 *  - amount == 0 returns 1 (empty selection).
 *  - Counts can overflow int on large inputs; the problem usually guarantees fit.
 *  - Printing all combinations requires backtracking and is exponential.
 */
public class CoinChangeII {
    public int change(int amount, int[] coins) {
        Integer[][] cache = new Integer[coins.length][amount + 1];
        return recursionUtil(coins, coins.length - 1, amount, cache);
    }

    int recursionUtil(int[] coins, int idx, int amount, Integer[][] cache) {
        if (amount < 0) {
            return 0; // Need 0 coins to make amount 0
        }
        if (idx < 0) {
            return amount == 0 ? 1 : 0;
        }

        if (cache[idx][amount] != null) {
            return cache[idx][amount];
        }
        // Use current coin and stay at same index (since we can reuse)
        int include = recursionUtil(coins, idx, amount - coins[idx], cache);
        // Don't use current coin at all - move to next coin
        int exclude = recursionUtil(coins, idx - 1, amount, cache);

        return cache[idx][amount] = include + exclude;
    }

    public int changeOptimised(int amount, int[] coins) {
        int[] dp = new int[amount + 1];

        // Base case: 0 amount needs 0 coins
        dp[0] = 1;

        // we need to avoid counting the same combination multiple times. For example:
        //If amount = 5 and coins = [1,2]
        //We don't want to count [1,2,2] and [2,1,2] as different combinations
        //By processing one coin at a time completely, we ensure each combination is counted exactly once
        // Let's see a concrete example with amount = 3, coins = [1,2]:
        // wrong order:
        //amount = 1: check coin 1 → [1]
        //amount = 1: check coin 2 → can't use
        //amount = 2: check coin 1 → [1,1]
        //amount = 2: check coin 2 → [2]
        //amount = 3: check coin 1 → [1,1,1], [1,2]
        //amount = 3: check coin 2 → [2,1]  // Problem! [2,1] is same as [1,2]

        // correct order:
        // coin = 1:
        //  amount = 1 → [1]
        //  amount = 2 → [1,1]
        //  amount = 3 → [1,1,1]
        //
        //coin = 2:
        //  amount = 1 → can't use
        //  amount = 2 → [2]
        //  amount = 3 → [2,1]
        for (int coin : coins) {
            for (int currentAmount = 1; currentAmount <= amount; currentAmount++) {
                if (coin <= currentAmount) {
                    dp[currentAmount] += dp[currentAmount - coin];
                }
            }
        }

        return dp[amount];
    }
}
