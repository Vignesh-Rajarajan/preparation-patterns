package patterns.dp.gridpaths;

/*
https://leetcode.com/discuss/interview-question/383669/

// revision
*/

import java.util.Arrays;

/**
 * find the maximum score of a path starting at [0, 0] and ending at [r-1, c-1]. The score of a path is the minimum value in that path.
 * <p>
 * Input:
 * [[1, 2, 3]
 * [4, 5, 1]]
 * <p>
 * Output: 4
 * Explanation:
 * Possible paths:
 * 1-> 2 -> 3 -> 1
 * 1-> 2 -> 5 -> 1
 * 1-> 4 -> 5 -> 1
 * So min of all the paths = [2, 2, 4]. Note that we don't include the first and final entry.
 */
/**
 * Problem: Find the path from [0, 0] to [r-1, c-1] whose minimum value is maximised and return that score.
 * https://leetcode.com/discuss/interview-question/383669/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every right / down path from (0, 0) to (r-1, c-1) with recursion.
 *  - For each path compute the minimum value on it.
 *  - Return the maximum of those minimums over all paths.
 * Time: O(2^(r+c)), Space: O(r + c)
 * Why not enough: the exponential number of paths can be replaced by keeping the best bottleneck per cell.
 *
 * Approach 2: In-place Tabulation
 * Algorithm:
 *  - State: matrix[i][j] = best (max) of the path-minimums reaching (i, j).
 *  - Base: first row/column = running min of values along the edge.
 *  - Transition: matrix[i][j] = max(min(matrix[i-1][j], matrix[i][j]), min(matrix[i][j-1], matrix[i][j])).
 *  - Answer: matrix[r-1][c-1].
 * Time: O(r * c), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - The code mutates the input matrix; use a copy or a rolling row if the original must be preserved.
 *  - Follow-up (the 4-directional version, Path With Maximum Minimum Value): DP no longer works, use a max-heap Dijkstra or binary search + BFS / union find.
 *  - Pitfall: the start and end cell values count towards the minimum.
 *  - Edge case: a single cell returns its value.
 */
public class UniquePathMaximum {

    public static void main(String[] args) {
        int[][] matrix = { { 6, 7, 8 }, { 5, 4, 2 }, { 8, 7, 6 } };
        System.out.println(findMaximumOfUniquePath(matrix));
    }

    private static int findMaximumOfUniquePath(int[][] matrix) {
        for (int i = 1; i < matrix[0].length; i++) {
            matrix[0][i] = Math.min(matrix[0][i], matrix[0][i - 1]);
        }

        for (int j = 1; j < matrix.length; j++) {
            matrix[j][0] = Math.min(matrix[j][0], matrix[j - 1][0]);
        }

        for (int i = 1; i < matrix.length; i++) {
            for (int j = 1; j < matrix[i].length; j++) {
                matrix[i][j] = Math.max(Math.min(matrix[i - 1][j], matrix[i][j]),
                        Math.min(matrix[i][j - 1], matrix[i][j]));
            }
        }

        for (int[] ints : matrix) {
            System.out.println(Arrays.toString(ints));
        }
        return matrix[matrix.length - 1][matrix[0].length - 1];
    }
}