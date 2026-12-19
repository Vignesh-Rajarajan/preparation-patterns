package patterns.arraymatrix.prefixsum;

import java.util.Arrays;

/**
 * TODO
 * https://leetcode.com/problems/count-submatrices-with-all-ones/
 */
/**
 * Problem: Count sub-matrices that contain all ones.
 * https://leetcode.com/problems/count-submatrices-with-all-ones/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every top-left corner (r1, c1) and every bottom-right corner (r2, c2).
 *  - Check every cell in the rectangle is 1.
 *  - Count the rectangle if all cells are ones.
 * Time: O((m*n)^2 * m*n) = O(m^3 * n^3) naive, Space: O(1)
 * Why not enough: far too slow; 2D prefix sums cut the check to O(1) and the row-run trick avoids enumerating corners.
 *
 * Approach 2: Row Consecutive-Ones Prefix + Downward Min Scan
 * Algorithm:
 *  - Build brr[i][j] = number of consecutive 1s ending at column j in row i.
 *  - For each cell (i, j), add brr[i][j] to ans (rectangles of height 1).
 *  - Walk down rows ii from i+1, keeping min = min(min, brr[ii][j]).
 *  - Add min to ans for each taller rectangle; return ans.
 * Time: O(n^2 * m), Space: O(n*m)
 *
 * Follow-ups / Watch out:
 *  - Optimisation: a monotonic stack over histogram heights per row gives O(n * m).
 *  - Each cell counts rectangles with that cell as the bottom-right corner; the min over rows going up bounds the width.
 *  - A 0 cell resets the run length (brr stays 0), so it contributes nothing.
 *  - Empty matrix would fail on arr[0].length; the method also prints brr rows, which is debug output.
 */
public class NumberOfSubMatrices {
    public static int numSubmat(int[][] arr) {
        int n = arr.length;
        int m = arr[0].length;
        int brr[][] = new int[n][m];

        // these are the loops for making a matrix brr[][]
        // where index brr[i][j] will contain continuous number of 1
        //starting from index j to n-1
        for (int i = 0; i < n; ++i) {
            brr[i][0] = arr[i][0];
            for (int j = 1; j < m; ++j) {
                if (arr[i][j] == 1) {
                    brr[i][j] = 1 + brr[i][j - 1];
                }
            }
        }
        // these are the loops for finding number of submatrices of all 1
        // starting from a particular fixed index (i,j) and adding it to answer
        // we do this step for all i,j

        for (int i = 0; i < n; ++i) {
            System.out.println(Arrays.toString(brr[i]));
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < m; ++j) {
                ans += brr[i][j];
                int min = brr[i][j];
                for (int ii = i + 1; ii < n; ++ii) {
                    min = Math.min(min, brr[ii][j]);
                    ans += min;
                }
            }
        }
        return ans;

    }

    public static void main(String[] args) {
        numSubmat(new int[][]{{1, 0, 1},
                              {1, 1, 0},
                              {1, 1, 0}});
    }
}
