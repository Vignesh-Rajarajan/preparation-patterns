package patterns.dp.gridpaths;

/*https://www.geeksforgeeks.org/count-possible-paths-top-left-bottom-right-nxm-matrix/*/
/**
 * Problem: Count paths from top-left to bottom-right of an m x n matrix moving only right or down.
 * https://www.geeksforgeeks.org/count-possible-paths-top-left-bottom-right-nxm-matrix/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - From (0, 0) recursively move right or down.
 *  - Reaching the last row or column leaves a single straight path, so count 1.
 *  - Return numberOfPaths(m-1, n) + numberOfPaths(m, n-1).
 * Time: O(2^(m+n)), Space: O(m + n)
 * Why not enough: the same cell is reached through many routes.
 *
 * Approach 2: Tabulation
 * Algorithm:
 *  - State: count[i][j] = number of paths to cell (i, j).
 *  - Base: count[i][0] = 1 and count[0][j] = 1.
 *  - Transition: count[i][j] = count[i-1][j] + count[i][j-1].
 *  - Answer: count[m-1][n-1].
 * Time: O(m * n), Space: O(m * n)
 *
 * Follow-ups / Watch out:
 *  - Closed form: C(m+n-2, m-1) in O(min(m, n)) time and O(1) space.
 *  - Space optimise to a single row of size n.
 *  - Follow-up: add obstacles (Unique Paths II), allow diagonal moves (Delannoy numbers), or print all paths.
 *  - Watch overflow for large m, n; compute the binomial iteratively as result = result * (n+i) / (i+1).
 */
class CountAllPathsFrom2DMatrix {
    static int numberOfPaths(int m, int n) {

        int[][] count = new int[m][n];
        for (int i = 0; i < m; i++)
            count[i][0] = 1;

        for (int j = 0; j < n; j++)
            count[0][j] = 1;


        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++)
                count[i][j] = count[i - 1][j] + count[i][j - 1]; //+ count[i-1][j-1];
        }
        return count[m - 1][n - 1];
    }

    // Driver program to test above function
    public static void main(String args[]) {
        System.out.println(numberOfPaths(3, 3));
    }
}
