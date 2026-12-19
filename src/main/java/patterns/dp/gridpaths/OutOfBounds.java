package patterns.dp.gridpaths;

/**
 * https://leetcode.com/problems/out-of-boundary-paths/
 */
/**
 * Problem: Count paths that move a ball out of an m x n grid in at most maxMove moves (mod 1e9+7).
 * https://leetcode.com/problems/out-of-boundary-paths/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - From the start cell recursively move in the 4 directions for maxMove steps.
 *  - If a move leaves the grid count it as 1 path.
 *  - If moves run out while inside the grid count 0, and sum over all directions (mod 1e9+7).
 * Time: O(4^maxMove), Space: O(maxMove)
 * Why not enough: the (row, col, moves left) states repeat.
 *
 * Approach 2: Memoization
 * Algorithm:
 *  - State: cache[startRow][startColumn][maxMove] = paths leaving the grid with maxMove moves left.
 *  - Base: outside the grid returns 1; maxMove == 0 returns 0.
 *  - Transition: sum recursionHelper(maxMove-1, row+dir[0], col+dir[1]) over the 4 dirs (mod).
 *  - Answer: recursionHelper(m, n, maxMove, startRow, startColumn).
 * Time: O(m * n * maxMove), Space: O(m * n * maxMove)
 *
 * Follow-ups / Watch out:
 *  - Bottom-up alternative: dp over move count with two m x n layers (O(m * n) space).
 *  - Pitfall: the modulo must be applied on every addition; the code mixes `a + b % mod`, which only works because result is reduced afterwards.
 *  - Follow-up: count paths that END inside the grid, or paths that leave exactly at maxMove.
 *  - Edge case: maxMove == 0 returns 0.
 */
public class OutOfBounds {
    int [][] dirs= new int[][]{{-1,0},{1,0},{0,-1},{0,1}};
    int mod = 1000000000 + 7;
    Integer[][][] cache;
    public int findPaths(int m, int n, int maxMove, int startRow, int startColumn) {
        cache= new Integer[m+1][n+1][maxMove+1];
        return recursionHelper(m,n,maxMove,startRow,startColumn);
    }

    public int recursionHelper(int m, int n, int maxMove, int startRow, int startColumn){

        if(startRow<0 || startRow>=m || startColumn<0 || startColumn>=n) return 1;
        if(maxMove==0) return 0;

        if(cache[startRow][startColumn][maxMove]!=null) return cache[startRow][startColumn][maxMove];

        int result=0;

        for(int[] dir:dirs){
            result= result+recursionHelper(m,n,maxMove-1,startRow+dir[0],startColumn+dir[1]) %mod;
            result%=mod;
        }

        return cache[startRow][startColumn][maxMove]= result;

    }
}
