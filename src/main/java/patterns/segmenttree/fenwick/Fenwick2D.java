package patterns.segmenttree.fenwick;

/**
 * Problem: Support point updates and sub-rectangle sum queries on a 2D matrix.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Store the matrix as is.
 *  - update(row, col, val): overwrite matrix[row][col].
 *  - sumRegion: loop over rows row1..row2 and cols col1..col2 adding each cell.
 *  - Return the sum.
 * Time: O(1) update, O(m*n) query, Space: O(1) extra
 * Why not enough: query is too slow when there are many sumRegion calls; a 2D prefix sum fixes queries but makes updates O(m*n).
 *
 * Approach 2: 2D Fenwick Tree (Binary Indexed Tree)
 * Algorithm:
 *  - Build tree[m+1][n+1] by calling update(i, j, matrix[i][j]) for every cell.
 *  - update(): compute delta = val - oldVal, then for i = row+1 step i += i & -i and j = col+1 step j += j & -j add delta to tree[i][j].
 *  - sum(row, col): for i = row+1 step i -= i & -i and j = col+1 step j -= j & -j accumulate tree[i][j].
 *  - sumRegion(): use inclusion-exclusion sum(row2, col2) + sum(row1-1, col1-1) - sum(row1-1, col2) - sum(row2, col1-1).
 * Time: O(m*n*log m*log n) build, O(log m * log n) update/query, Space: O(m*n)
 *
 * Follow-ups / Watch out:
 *  - Follow-up: immutable matrix - a 2D prefix sum array gives O(1) queries (Range Sum Query 2D - Immutable).
 *  - Pitfall: Fenwick indices are 1-based, so use row + 1 and col + 1 and guard row1 - 1 / col1 - 1 when they are -1.
 *  - Edge: empty matrix, single cell, and updates that set the same value (delta 0).
 *  - Variation: range update + point query, or range update + range query needs multiple BITs.
 */
public class Fenwick2D {

    // Instance variables
    int[][] tree;   // bit tree, sumNums(0->i) will be stored at tree(i+1), tree is reference by Length
    int[][] nums;   // a deep clone of the input matrix. otherwise matrix might be updated by other process
    int m;          // num of rows
    int n;          // num of cols

    // Constructor initialization
    public Fenwick2D(int[][] matrix) {
        // input checks
        if (matrix.length == 0 || matrix[0].length == 0) {
            return;
        }
        // initialize variables
        m = matrix.length;
        n = matrix[0].length;
        tree = new int[m + 1][n + 1];
        // deep clone matrix for reference, to prevent other process change matrix
        nums = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // Another change that happens in the case of 2D bit is,
                // the partial sums that we store now are corresponding to
                // partial sum of the non-overlapping sub-rectangles or sub-matrix present in the matrix.
                update(i, j, matrix[i][j]);
            }
        }
    }

    // Function similar to Map.put(Key, Val), key is (row, col), new value is (val)
    public void update(int row, int col, int val) {
        // input validation: empty matrix || row col not in range
        if (m == 0 || n == 0 || row < 0 || row > m || col < 0 || col > n) {
            return;
        }
        // update cloned matrix: nums
        int oldVal = nums[row][col];
        nums[row][col] = val;
        // update bit tree with delta
        int delta = val - oldVal;
        for (int i = row + 1; i <= m; i += i & (-i)) {  // remember tree is indexed by rLen & cLen, off-by-one index
            for (int j = col + 1; j <= n; j += j & (-j)) {
                tree[i][j] += delta;
            }
        }
    }

    // Assume row1 <= row2 and col1 <= col2. both 0-base index and all input within range
    public int sumRegion(int row1, int col1, int row2, int col2) {
        // input validation: empty matrix || row col not in range
        if (m == 0 || n == 0 || row1 < 0 || row1 > m || col1 < 0 || col1 > n || row2 < 0 || row2 > m || col2 < 0 || col2 > n) {
            return 0;
        }
        // used 4 rectangle areas [(0, 0), (x, y)] to compute wanted area
        // think about cases where row1 || col1 might be 0
        return sum(row2, col2) + sum(row1 - 1, col1 - 1) - sum(row1 - 1, col2) - sum(row2, col1 - 1);
    }

    public int sum(int row, int col) {
        // remember tree is indexed by rLen & cLen, off-by-one index
        int rLen = row + 1;
        int cLen = col + 1;
        int sum = 0;
        for (int i = rLen; i > 0; i -= i & (-i)) {
            for (int j = cLen; j > 0; j -= j & (-j)) {
                sum += tree[i][j];
            }
        }
        return sum;
    }
}
