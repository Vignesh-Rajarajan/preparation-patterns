package patterns.dp;

import java.util.HashMap;
import java.util.Map;

/**
 * https://leetcode.com/problems/knight-dialer/
 */
/**
 * Problem: Count distinct phone numbers of length n a chess knight can dial on a keypad (mod 1e9+7).
 * https://leetcode.com/problems/knight-dialer/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - From each of the 10 digits recursively try all knight moves for the remaining n-1 hops.
 *  - Count a path when exactly n digits have been dialled.
 *  - Sum the counts of all starting digits (mod 1e9+7).
 * Time: O(10 * 3^n) roughly (each digit has at most 3 moves), Space: O(n)
 * Why not enough: the same (digit, hops left) state is recomputed over and over.
 *
 * Approach 2: Memoization (recursion)
 * Algorithm:
 *  - State: cache[(i, j, n)] = ways to dial n digits starting at keypad cell (i, j).
 *  - Base: invalid cell (out of 4x3 or the bottom corners) returns 0; n == 1 returns 1.
 *  - Transition: sum recursionHelper(n-1, i+p[0], j+p[1]) over the 8 knight moves in pos.
 *  - Answer: sum over all cells of recursionHelper(n, i, j) in knightDialer().
 * Time: O(n), Space: O(n)
 *
 * Approach 3: Tabulation
 * Algorithm:
 *  - State: dp[i][j] = ways to end at digit j after i digits.
 *  - Base: dp[1][j] = 1 for every digit.
 *  - Transition: dp[i][j] = sum of dp[i-1][p] for each p in paths[j] (digits the knight can come from).
 *  - Answer: sum of dp[n][j] over all digits (mod 1e9+7).
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Space optimise: dp[i] only needs dp[i-1], so 10 variables / a size-10 array suffice (O(1) space).
 *  - For huge n (e.g. 10^9) use matrix exponentiation on the 10x10 transition matrix for O(log n).
 *  - Pitfall: sum must be accumulated with long and reduced by mod; the main method also prints debug rows.
 *  - Digit 5 has no moves (empty paths[5]) and the bottom corners of the keypad are invalid; n == 1 returns 10.
 */
public class KnightDialer {
    int[][] pos = new int[][]{{2, -1}, {2, 1}, {1, -2}, {1, 2}, {-1, 2}, {-1, -2}, {-2, -1}, {-2, 1}};
    int max = (int) Math.pow(10, 9) + 7;
    Map<String, Integer> cache = new HashMap<>();

    public int knightDialer(int n) {
        long s = 0;
        //do n hops from every i, j index (the very requirement of the problem)
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) {
                s = (s + recursionHelper(n, i, j)) % max;
            }
        }
        return (int) s;
    }

    public int recursionHelper(int n, int i, int j) {
        if (i < 0 || j < 0 || i >= 4 || j >= 3 || (i == 3 && j != 1)) return 0;

        if (1 == n) return 1;
        String key = i + "" + j + "" + n;
        if (cache.containsKey(key)) return cache.get(key);

        int res = 0;
        for (int[] p : pos) {
            res += recursionHelper(n - 1, i + p[0], j + p[1]);
            res %= max;
        }
        cache.put(key, res);
        return cache.get(key);
    }

    public static int knightDialerBottomUp(int n) {
        int MOD = 1000000007;
        int[][] paths = {{4, 6}, {6, 8}, {7, 9}, {4, 8}, {0, 3, 9}, {}, {0, 1, 7}, {2, 6}, {1, 3}, {2, 4}}; // Previous moves of knight-> For instance, if a knight is at 0, it reached from either 4 or 6. Similarly if it is at 1, it is reached from 7 or 9  & so on
        int[][] dp = new int[n + 1][10]; // rows -> no of steps taken to reach row i      cols-> no of digits
        for (int j = 0; j < 10; j++)
            dp[1][j] = 1; //populate the base case for n =1

        for (int i = 2; i <=n ; i++) { // no of steps taken by knight to reach i
            for (int j = 0; j < 10; j++) { // no of digits
                for (int p : paths[j]) { // Previous move of knight in order to reach digit j
                    dp[i][j] += dp[i - 1][p]; // cumulatively add from the previous knight move. For instance., F(2, 0) -> F(1,4) +  F(1,6) F(2,6) -> F(1,0) + F(1,1) + F(1,7)
                }
                dp[i][j] %= MOD;
            }
        }

        for (int i = 0; i <=n ; i++) { // no of steps taken by knight to reach i
            for (int j = 0; j < 10; j++) {
                System.out.print(dp[i][j] +" ");
            }
            System.out.println();
        }

        double sum = 0d;
        for (int j = 0; j < 10; j++)
            sum += dp[n][j];
        return (int) (sum % MOD);
    }

    public static void main(String[] args) {
        System.out.println(knightDialerBottomUp(3));
    }
}
