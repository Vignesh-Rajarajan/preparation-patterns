package patterns.graphs.unionfind;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// https://leetcode.com/problems/number-of-islands-ii/
// https://takeuforward.org/graph/number-of-islands-ii-online-queries-dsu-g-51/
/**
 * https://leetcode.com/problems/number-of-islands-ii/
 * Problem: After each query that turns a water cell into land, report the current number of islands.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - After every query, flip the cell to land.
 *  - Run a full BFS/DFS flood fill over the entire grid to count the islands.
 *  - Append that count to the result.
 * Time: O(Q * m * n), Space: O(m * n)
 * Why not enough: recomputes everything for each query; Union Find updates the count incrementally in near O(1) per query.
 *
 * Approach 2: Union Find (online queries)
 * Algorithm:
 *  - Create DisjointSetBySize(m * n) and a visited matrix; keep a running count.
 *  - For each query, if already visited append count and continue; otherwise mark it visited and count++.
 *  - For each of the 4 dirs, if the neighbour is in bounds and visited compare ds.findParent(nodeNum) with ds.findParent(newNodeNum).
 *  - If different, call ds.unionByRank and count--; append count to result.
 * Time: O(Q * alpha(m*n)), Space: O(m*n)
 *
 * Follow-ups / Watch out:
 *  - Duplicate queries on the same cell must not increase the count.
 *  - Land cells only merge, never split, which is why Union Find fits (no deletions).
 *  - Convert (r, c) to r * n + c for the index.
 *  - With removal operations, Union Find does not work directly (offline reverse or other techniques).
 */
public class NoOfIslandsII {

    public static void main(String[] args) {
        NoOfIslandsII noOfIslandsII = new NoOfIslandsII();
        int m = 3;
        int n = 3;
        int[][] queries = new int[][]{{0, 0}, {0, 0}, {1, 1}, {1, 0}, {0, 1}, {0, 3}, {1, 3}, {0, 4}, {3, 2}, {2, 2}, {1, 2}, {0, 2}};
        System.out.println(Arrays.toString(noOfIslandsII.noOfIslands(4, 5, queries)));
    }

    public int[] noOfIslands(int m, int n, int[][] queries) {
        int[][] dirs = new int[][]{{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        DisjointSetBySize ds = new DisjointSetBySize(m * n);
        boolean[][] visited = new boolean[m][n];
        List<Integer> result = new ArrayList<>();
        int count = 0;
        for (int[] query : queries) {
            int row = query[0];
            int col = query[1];

            if (visited[row][col]) {
                result.add(count);
                continue;
            }
            visited[row][col] = true;
            count++;
            for (int[] dir : dirs) {
                int newRow = row + dir[0];
                int newCol = col + dir[1];
                if (newRow >= 0 && newRow < m && newCol >= 0 && newCol < n && visited[newRow][newCol]) {
                    int nodeNum = row * n + col;
                    int newNodeNum = newRow * n + newCol;
                    if (ds.findParent(nodeNum) != ds.findParent(newNodeNum)) {
                        ds.unionByRank(nodeNum, newNodeNum);
                        count--;
                    }
                }
            }
            result.add(count);
        }

        return result.stream().mapToInt(i -> i).toArray();
    }
}
