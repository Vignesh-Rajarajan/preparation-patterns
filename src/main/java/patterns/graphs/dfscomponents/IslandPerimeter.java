package patterns.graphs.dfscomponents;

//https://leetcode.com/problems/island-perimeter
/**
 * https://leetcode.com/problems/island-perimeter
 * Problem: Compute the perimeter of the island formed by land cells (1) in a grid.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Treat the problem as tracing the island boundary using a DFS from any land cell.
 *  - For every visited land cell, count each neighbour that is water or outside the grid.
 *  - Keep a visited matrix to avoid recounting.
 * Time: O(m*n), Space: O(m*n)
 * Why not enough: same time but needs extra visited memory; the plain cell scan in this file needs none.
 *
 * Approach 2: Cell-by-cell edge counting
 * Algorithm:
 *  - Loop over every cell (i, j) and skip water cells.
 *  - For land, check the 4 neighbours: up (i-1), down (i+1), left (j-1), right (j+1).
 *  - Each neighbour that is outside the grid or is water (0) contributes 1 to perimeter.
 *  - Return perimeter after the scan.
 * Time: O(n*m), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - The problem guarantees exactly one island and no lakes; with lakes, inner edges would be counted as well.
 *  - Alternative formula: 4 * land - 2 * (adjacent land pairs) counting only right/down neighbours.
 *  - With multiple islands this scan returns the total perimeter, not per island.
 *  - Diagonal land cells do not share an edge and add no reduction.
 */
public class IslandPerimeter {

    public int islandPerimeter(int[][] grid) {
        int perimeter = 0;
        int n = grid.length;
        int m = grid[0].length;
        for(int i=0; i<n; i++)
            for(int j=0; j<m; j++) {
                if(grid[i][j]==0)
                    continue;
                if(i==0 || grid[i-1][j]==0) perimeter++;
                if(i==n-1 || grid[i+1][j]==0) perimeter++;
                if(j==0 || grid[i][j-1]==0) perimeter++;
                if(j==m-1 || grid[i][j+1]==0) perimeter++;
            }
        return perimeter;
    }

    // this is for dfs
    // if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length) {return 1;}
    //        if (grid[i][j] == 0) {
    //            return 1;
    //        }
    //        if (grid[i][j] == -1) return 0;
    //
    //        int count = 0;
    //        grid[i][j] = -1;
}
