package patterns.dp.fibonacci;

import java.util.Arrays;
import java.util.HashMap;

// https://leetcode.com/problems/climbing-stairs/
/**
 * Problem: Count distinct ways to climb n stairs taking 1 or 2 steps at a time (Fibonacci pattern).
 * https://leetcode.com/problems/climbing-stairs/
 *
 * Method: fibonacciSeriesRecursive()   (Brute Force recursion)
 * Algorithm:
 *  - Base: n == 1 returns 2, n == 2 returns 3.
 *  - Transition: f(n) = f(n-1) + f(n-2).
 *  - Answer: f(n).
 * Time: O(2^n), Space: O(n)
 *
 * Method: fibonacciSeries()   (Space-Optimised iteration)
 * Algorithm:
 *  - Keep n1 = 0 and n2 = 1.
 *  - Repeat n times: sum = n1 + n2; n1 = n2; n2 = sum.
 *  - Answer: n2.
 * Time: O(n), Space: O(1)
 *
 * Method: climbStairsBottomUp()   (Tabulation)
 * Algorithm:
 *  - State: dp[stair] = ways to reach stair.
 *  - Base: dp[1] = 1, dp[2] = 2.
 *  - Transition: dp[stair] = dp[stair-1] + dp[stair-2].
 *  - Answer: dp[n].
 * Time: O(n), Space: O(n)
 *
 * Method: climbStairs()   (Memoization)
 * Algorithm:
 *  - State: cache[start] = ways to reach N from step start.
 *  - Base: start > N returns 0; start == N returns 1.
 *  - Transition: fibUtil(start+1) + fibUtil(start+2).
 *  - Answer: fibUtil(N, 0, cache).
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Pitfall: the base values differ between methods (fibonacciSeriesRecursive returns 2 for n == 1 and 3 for n == 2, others return 1 and 2), so the results are shifted.
 *  - For very large n use matrix exponentiation or fast doubling for O(log n), and watch int overflow (answer exceeds int past n = 46).
 *  - Follow-up: allow 1..k steps, or forbid some steps (broken stairs), which turns it into the general count-ways DP.
 *  - Edge cases: n == 0 and n == 1.
 */
public class FibonacciStaircaseWaysToCoverDist {


    public static void main(String args[]) {
        FibonacciStaircaseWaysToCoverDist fs = new FibonacciStaircaseWaysToCoverDist();
        System.out.println(fs.fibonacciSeries(4));
        System.out.println(fs.fibonacciSeriesRecursive(3));
    }

    public int fibonacciSeriesRecursive(int n) {
        if (n == 1)
            return 2;
        if (n == 2)
            return 3;
        return fibonacciSeriesRecursive(n - 1) + fibonacciSeriesRecursive(n - 2);
    }

    public int fibonacciSeries(int n) {
        int n1 = 0;
        int n2 = 1;
        int sum;

        if (n == n1 || n == n2) {
            return n;
        }

        for (int i = 1; i <= n; i++) {
            sum = n1 + n2;
            n1 = n2;
            n2 = sum;
        }
        return n2;
    }

    public int climbStairsBottomUp(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        dp[2] = 2;
        for (int stair = 3; stair <= n; ++stair) {
            dp[stair] += dp[stair - 1] + dp[stair - 2];
        }

        return dp[n];
    }

    public int climbStairs(int N) {
        int[] cache = new int[N + 1];
        Arrays.fill(cache, -1);
        return fibUtil(N, 0, cache);
    }

    public int fibUtil(int N, int start, int[] cache) {
        if (start > N) return 0;

        if (N == start) return 1;

        if (cache[start] != -1) return cache[start];

        cache[start] = fibUtil(N, start + 1, cache) + fibUtil(N, start + 2, cache);

        return cache[start];
    }
}


