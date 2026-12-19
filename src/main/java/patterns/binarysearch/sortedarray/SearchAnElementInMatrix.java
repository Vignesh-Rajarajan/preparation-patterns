package patterns.binarysearch.sortedarray;

/**
 * https://www.youtube.com/watch?v=FOa55B9Ikfg
 * https://leetcode.com/problems/search-a-2d-matrix-ii/
 * https://leetcode.com/problems/search-a-2d-matrix/
 */

/**
 * https://leetcode.com/problems/search-a-2d-matrix/
 * https://leetcode.com/problems/search-a-2d-matrix-ii/
 * Problem: Search for a target in a sorted 2D matrix (fully sorted, then row/column sorted).
 *
 * Method: searchI()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate over every row i from 0 to m-1.
 *  - Iterate over every column j from 0 to n-1.
 *  - Return true if matrix[i][j] == target.
 *  - Return false after all cells are checked.
 * Time: O(m * n), Space: O(1)
 * Why not enough: it ignores the sorted order of the matrix.
 *
 * Approach 2: Binary Search on Flattened Matrix
 * Algorithm:
 *  - Treat the matrix as a sorted array with start = 0 and end = rows * cols - 1.
 *  - For mid, read matrix[mid / cols][mid % cols].
 *  - Return true on equality; if smaller than target start = mid + 1, else end = mid - 1.
 * Time: O(log(m * n)), Space: O(1)
 *
 * Method: searchII()
 * Approach 3: Staircase Search from Top-Right
 * Algorithm:
 *  - Start at i = 0, j = n - 1 (top-right corner).
 *  - If mat[i][j] == x return true.
 *  - If mat[i][j] > x move left with j--; otherwise move down with i++.
 *  - Return false when i == m (rows) or j < 0.
 * Time: O(m + n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - searchII (rows and columns sorted separately) cannot use the flattened search; why top-right or bottom-left is the correct staircase start.
 *  - Fixed: searchII now takes the row count from mat.length and the column count from mat[0].length (the n parameter is kept for the signature but no longer used for bounds), so m x n matrices work.
 *  - Empty matrix or empty row must return false; matrix[0].length can be 0.
 *  - Use long or avoid (start + end) overflow with start + (end - start) / 2 for huge matrices.
 */
public class SearchAnElementInMatrix {

    private static boolean searchII(int[][] mat, int n, int x) {

        int m = mat.length; // rows
        int i = 0;
        int j = mat[0].length - 1; // set indexes for top right element
        // we can start from  top right corner or bottom left corner, because from
        // these points only we have 2 paths one increasing one decreasing
        // if we start at 0,0 both ways are increasing order, so we cannot decide
        // same with n,n both ways are decreasing order.
        while (i < m && j >= 0) {
            if (mat[i][j] == x) {
                System.out.print("n Found at " + i + " " + j);
                return true;
            }
            if (mat[i][j] > x) {
                j--;
            } else // if mat[i][j] < x
            {
                i++;
            }
        }

        System.out.print("n Element not found");
        return false;

    }

    public static boolean searchI(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0) {
            return false;
        }
        int start = 0;
        int rows = matrix.length;
        int cols = matrix[0].length;
        int end = rows * cols - 1;
        while (start <= end) {
            int mid = (start + end) / 2;
            /**
             * Row calculation (mid / col):
             *
             * Think of it as "how many complete rows do we need to move down?"
             * Each row contains col number of elements
             * Integer division gives us the number of complete rows
             *
             *
             * Column calculation (mid % col):
             *
             * Think of it as "after moving down the rows, how many steps do we need to move right in the current row?"
             * The modulus operation gives us the remainder, which is the offset within the current row
             *
             * Imagine a bookshelf with 5 shelves (rows), each holding 10 books (columns). If you're told to get the 37th book:
             *
             * You'd move down 3 full shelves (37 / 10 = 3)
             * Then move 7 books to the right on the 4th shelf (37 % 10 = 7)
             */
            if (matrix[mid / cols][mid % cols] == target) {
                return true;
            }
            if (matrix[mid / cols][mid % cols] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] mat = {{10, 20, 30, 40}, {15, 25, 35, 45}, {27, 29, 37, 48}, {32, 33, 39, 50}};

        int[][] matI = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 50}};

        System.out.println(searchI(matI, 11));
        System.out.println(searchII(mat, 4, 33));

    }

}
