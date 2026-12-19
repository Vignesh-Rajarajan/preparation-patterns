package patterns.dp;

/**
 * Time Complexity: O(m * n * x)
 * https://leetcode.com/problems/number-of-dice-rolls-with-target-sum
 */
/**
 * Problem: Count ways to roll d dice with f faces each so that the faces sum to target (mod 1e9+7).
 * https://leetcode.com/problems/number-of-dice-rolls-with-target-sum
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recursively try every face 1..f for the current die and reduce the target by that face.
 *  - Base: with no dice left the target must be exactly 0 (1 way), otherwise 0 ways.
 *  - Sum the ways over all faces (mod 1e9+7).
 * Time: O(f^d), Space: O(d) recursion stack
 * Why not enough: the same (dice left, remaining target) state is recomputed exponentially many times.
 *
 * Method: numRollsToTarget()   (Memoization)
 * Algorithm:
 *  - State: cache[d][target] = ways to reach target using d dice.
 *  - Base: if d <= 0 or target < 0 return target == 0 ? 1 : 0.
 *  - Transition: sum numRollsToTarget(d-1, f, target-i) for face i in 1..f (mod 1e9+7).
 *  - Answer: numRollsToTarget(d, f, target).
 * Time: O(d * target * f), Space: O(d * target)
 *
 * Method: numRollsToTargetBottomUp()   (Tabulation)
 * Algorithm:
 *  - State: dp[i][j] = ways to get sum j using i dice.
 *  - Base: dp[0][0] = 1.
 *  - Transition: dp[i][j] += dp[i-1][j-k] for each face k in 1..f with k <= j (mod 1e9+7).
 *  - Answer: dp[d][target].
 * Time: O(d * target * f), Space: O(d * target)
 *
 * Follow-ups / Watch out:
 *  - Space optimise the tabulation: dp[i] only depends on dp[i-1], so two rows (O(target)) are enough.
 *  - Speed up the inner loop over faces with prefix sums / sliding window to get O(d * target).
 *  - Always apply the modulo on every addition; the cache array is sized 31 x 1001 (d <= 30, target <= 1000) so larger constraints overflow it.
 *  - Pitfall: if target > d * f or target < d the answer is 0; early exit saves work.
 */
class DiceThrow {
    // f-> faces
    // d->dices
    // target->sum
    static Integer[][] cache = new Integer[31][1001];

    public static int numRollsToTarget(int d, int f, int target) {
        if (d <= 0 || target < 0) return target == 0 ? 1 : 0;
        if (cache[d][target] != null) return cache[d][target];
        int ways = 0;
        for (int i = 1; i <= f; i++) {
            ways += numRollsToTarget(d - 1, f, target - i);
            ways %= 1000000007;
        }

        return cache[d][target] = ways;
    }

    public int numRollsToTargetBottomUp(int d, int f, int target) {
        int[][] dp = new int[d + 1][target + 1];
        dp[0][0] = 1;
        for (int i = 1; i <= d; i++)
            for (int j = 1; j <= target; j++)
                for (int k = 1; k <= f; k++)
                    dp[i][j] = (dp[i][j] + (k <= j ? dp[i - 1][j - k] : 0)) % 1000000007;
        return dp[d][target];
    }

    public static void main(String[] args) {
        System.out.println(numRollsToTarget(6, 3, 6));
    }
}