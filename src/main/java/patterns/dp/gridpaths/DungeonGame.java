package patterns.dp.gridpaths;

// https://leetcode.com/problems/dungeon-game/
// the trick here is to  go bottom up, start from the last cell,
// inorder to reach there he should have at-least 6 as health, so that
// when he reaches -5(energy is consumed) and he's left with +1 health
// likewise if we backtrack from end to start, we'll need +7 as min initial health to
// play the game
/**
 * Problem: Minimum initial health for a knight to travel from top-left to bottom-right (moving right/down) without health dropping below 1.
 * https://leetcode.com/problems/dungeon-game/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - From (0, 0) recursively move right or down while tracking the current health.
 *  - Health must stay at least 1 at all times; fail the path if it drops below.
 *  - Binary search or try increasing starting health values until a path survives (or take the minimum over all paths).
 * Time: O(2^(m+n)), Space: O(m + n)
 * Why not enough: going forward you need the full history; going backward only needs the requirement at the next cell.
 *
 * Method: calculateMinimumHP()   (Tabulation, bottom-up)
 * Algorithm:
 *  - State: dp[i][j] = min health needed when entering cell (i, j).
 *  - Base: dp[m-1][n-1] = max(1, 1 - dungeon[m-1][n-1]); fill last row/column from their single next cell.
 *  - Transition: dp[i][j] = max(1, min(dp[i+1][j], dp[i][j+1]) - dungeon[i][j]).
 *  - Answer: dp[0][0].
 * Time: O(m * n), Space: O(m * n)
 *
 * Method: calculateMinimumHPRecursion()   (Memoization)
 * Algorithm:
 *  - State: minHealth[i][j] = min health required at cell (i, j) to reach the end.
 *  - Base: end cell returns 1 or 1 - dungeon[i][j]; out of bounds returns MAX_VALUE.
 *  - Transition: need = min(right, bottom) - dungeon[i][j]; minHealth = need <= 0 ? 1 : need.
 *  - Answer: calculateMinHealth(0, 0, ...).
 * Time: O(m * n), Space: O(m * n)
 *
 * Follow-ups / Watch out:
 *  - Key insight: DP must run backwards from the princess because the forward minimum-sum path does not guarantee health stays above 0.
 *  - Pitfall: always take max(1, ...) so health never needs to be less than 1.
 *  - Space optimise to a single row of size n (O(n)).
 *  - Follow-up: reconstruct the path by moving to the neighbour with the smaller requirement.
 */
public class DungeonGame {

    public int calculateMinimumHP(int[][] dungeon) {

        int[][] dp = new int[dungeon.length][dungeon[0].length];

        int m = dungeon.length;
        int n = dungeon[0].length;

        dp[m - 1][n - 1] = Math.max(1, 1 - dungeon[m - 1][n - 1]);

        // Populate the last column
        for (int i = m - 2; i >= 0; i--) {
            dp[i][n - 1] = Math.max(1, dp[i + 1][n - 1] - dungeon[i][n - 1]);
        }

        // Populate the last row
        for (int i = n - 2; i >= 0; i--) {
            dp[m - 1][i] = Math.max(1, dp[m - 1][i + 1] - dungeon[m - 1][i]);
        }

        // to achieve the answer, we need to setup the last row and last column
        // we know to reach last cell we need 6 as energy, let's say that comes 
        // from cell above it, that cell's original val is +1, so we must have
        // 5 energy when we reach there and adding it up, it became 6
        // the reason to put 1 on last row is, the value in that cell is 30
        // so to reach last cell from that cell, we need only 6 energy(min)
        // to have 6 from +30, player should have health of -24 and player cannot
        // have neg val, so we put 1 as filler
        // |*     *   2 |
        // |*	  *   5 |
        // |1	  1	  6 |

        // Populate the rest by taking max of bottom and right (reverse of down and left)

        for (int i = m - 2; i >= 0; i--) {
            for (int j = n - 2; j >= 0; j--) {
                dp[i][j] = Math.max(1, Math.min(dp[i + 1][j], dp[i][j + 1]) - dungeon[i][j]);
            }
        }

        return dp[0][0];
    }

    /**
     * tricky
     */
    public int calculateMinimumHPRecursion(int[][] dungeon) {
        int height = dungeon.length;
        int width = dungeon[0].length;
        // minimal health required to reach this point
        Integer[][] minHealth = new Integer[height][width];

        return calculateMinHealth(0, 0, dungeon, minHealth);
    }

    private int calculateMinHealth(int i, int j, int[][] dungeon, Integer[][] minHealth) {
        if (i == (dungeon.length - 1) && j == (dungeon[0].length - 1)) {
            return dungeon[i][j] >= 0 ? 1 : (1 - dungeon[i][j]);
        }

        if (i == dungeon.length || j == dungeon[0].length) {
            return Integer.MAX_VALUE;
        }

        // check cache
        // min health requires at least 1
        if (minHealth[i][j] != null) {
            return minHealth[i][j];
        }

        int rightMinHealth = calculateMinHealth(i, j + 1, dungeon, minHealth);
        int bottomMinHealth = calculateMinHealth(i + 1, j, dungeon, minHealth);
        int currentRequiredHealth = Math.min(rightMinHealth, bottomMinHealth) - dungeon[i][j];
        // If currentRequiredHealth is positive: The knight needs that much HP to survive.
        // If currentRequiredHealth is zero or negative:
        // The knight has more than enough HP, so we just give them the minimum (1 HP).

        minHealth[i][j] = currentRequiredHealth <= 0 ? 1 : currentRequiredHealth;

        return minHealth[i][j];
    }
}