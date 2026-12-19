package patterns.dp.gridpaths;

/**
 * Problem: Area of the largest square containing only '1's in a binary matrix.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every cell containing '1' treat it as the top-left corner.
 *  - Grow the side length k while the whole k x k block stays all '1' (checking each new row and column).
 *  - Track the largest k and return k squared.
 * Time: O((m * n) * min(m, n)^2) in a naive check, Space: O(1)
 * Why not enough: re-checking blocks repeatedly; the DP reuses the smaller squares around each cell.
 *
 * Method: maximalSquare()   (Tabulation)
 * Algorithm:
 *  - State: dp[i][j] = side of the largest all-'1' square ending at (i, j).
 *  - Base: first row and column dp = 1 if '1' else 0.
 *  - Transition: if matrix[i][j] == '1', dp[i][j] = 1 + min(dp[i-1][j], dp[i-1][j-1], dp[i][j-1]).
 *  - Answer: result * result where result is the max dp value.
 * Time: O(m * n), Space: O(m * n)
 *
 * Method: maximalSquareRecursion()   (Memoization)
 * Algorithm:
 *  - State: cache[i][j] = largest square side starting at (i, j) extending down/right.
 *  - Base: out of bounds or '0' returns 0.
 *  - Transition: 1 + min(dfs(i+1, j), dfs(i+1, j+1), dfs(i, j+1)).
 *  - Answer: max dfs over all '1' cells, squared.
 * Time: O(m * n), Space: O(m * n)
 *
 * Follow-ups / Watch out:
 *  - Space optimise to a single row plus a saved diagonal value (O(n) space).
 *  - Pitfall: the answer is the AREA (side squared), not the side length; an empty matrix needs a guard.
 *  - Follow-up: Count Squares (sum of dp values), or Maximal Rectangle (histogram stack approach).
 *  - Input is a char matrix, so compare with '1', not 1.
 */
class MaximumSquareDP {
    public int maximalSquare(char[][] matrix) {
        int[][] dp = new int[matrix.length][matrix[0].length];
        int result = 0;
        for (int i = 0; i < matrix[0].length; i++) {
            dp[0][i] = matrix[0][i] == '1' ? 1 : 0;
            result = Math.max(result, dp[0][i]);
        }
        for (int i = 0; i < matrix.length; i++) {
            dp[i][0] = matrix[i][0] == '1' ? 1 : 0;
            result = Math.max(result, dp[i][0]);
        }

        for (int i = 1; i < matrix.length; i++) {
            for (int j = 1; j < matrix[0].length; j++) {
                if (matrix[i][j] == '0') continue;

                dp[i][j] = 1 + Math.min(dp[i - 1][j], Math.min(dp[i - 1][j - 1], dp[i][j - 1]));
                result = Math.max(result, dp[i][j]);
            }
        }

        return result * result;
    }

    public int maximalSquareRecursion(char[][] matrix) {
        Integer[][] cache = new Integer[matrix.length][matrix[0].length];
        int result = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == '1') {
                    result = Math.max(result, dfs(matrix, cache, i, j));
                }
            }
        }

        return result * result;
    }

    public int dfs(char[][] matrix, Integer[][] cache, int i, int j) {
        if (i >= matrix.length || j >= matrix[0].length || i < 0 || j < 0 || matrix[i][j] == '0') return 0;

        if (cache[i][j] != null) return cache[i][j];

        cache[i][j] = 1 + Math.min(dfs(matrix, cache, i + 1, j), Math.min(dfs(matrix, cache, i + 1, j + 1), dfs(matrix, cache, i, j + 1)));
        return cache[i][j];
    }
}

