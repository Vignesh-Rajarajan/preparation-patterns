package patterns.graphs.dijkstra;

import java.util.*;

//https://leetcode.com/problems/minimum-obstacle-removal-to-reach-corner/
/**
 * https://leetcode.com/problems/minimum-obstacle-removal-to-reach-corner/
 * Problem: Find the minimum number of obstacles (1s) to remove to reach the bottom-right from the top-left of a grid.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - DFS/backtrack over all paths from (0, 0) to (m-1, n-1).
 *  - Count the 1s along each path.
 *  - Return the minimum count.
 * Time: exponential, Space: O(m*n)
 * Why not enough: too many paths; the edge weights are only 0/1 so Dijkstra or 0-1 BFS finds the answer in one pass.
 *
 * Approach 2: Dijkstra (minimumObstacles)
 * Algorithm:
 *  - Keep minObstacles[][] initialised to MAX_VALUE and a min-heap on cost.
 *  - Poll {r, c, cost}; return cost at (m-1, n-1) and skip stale entries.
 *  - For each of 4 directions compute newCost = cost + grid[newRow][newCol].
 *  - If newCost < minObstacles[newRow][newCol], update it and offer to the heap.
 * Time: O(m*n log(m*n)), Space: O(m*n)
 *
 * Approach 3: 0-1 BFS (minimumObstaclesOptimised)
 * Algorithm:
 *  - Use a deque starting with {0, 0, 0} and minObstacles[0][0] = 0.
 *  - Poll from the front; return cost on reaching the target.
 *  - For each neighbour weight = grid[nr][nc] and newCost = cost + weight; relax if it improves.
 *  - Push to the front when weight == 0, to the back when weight == 1.
 * Time: O(m*n), Space: O(m*n)
 *
 * Follow-ups / Watch out:
 *  - Weights live on cells entered, not edges - the start cell is always empty (0).
 *  - Plain BFS is wrong because a path with more cells may have fewer obstacles.
 *  - 0-1 BFS requires a deque: push front for 0 cost, back for 1.
 *  - Variation: removing at most k obstacles for the shortest path needs the state (r, c, k).
 */
public class MinObstaclesToReachEnd {
    public int minimumObstacles(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        // 1. Distance array to track the best cost found so far
        int[][] minObstacles = new int[m][n];
        for (int[] row : minObstacles) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[2]));
        minHeap.offer(new int[]{0, 0, 0});
        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        while (!minHeap.isEmpty()) {
            int[] node = minHeap.poll();
            int r = node[0];
            int c = node[1];
            int cost = node[2];
            if (r == m - 1 && c == n - 1) {
                return cost;
            }
            if (cost > minObstacles[r][c]) {
                continue;
            }

            for (int[] d : dirs) {
                int newRow = r + d[0];
                int newCol = c + d[1];

                if (newRow < 0 || newCol < 0 || newRow >= m || newCol >= n) {
                    continue;
                }
                int newCost = cost + grid[newRow][newCol]; // 0 or 1

                // 3. Relaxation Step: Only add if this is a strictly better path
                if (newCost < minObstacles[newRow][newCol]) {
                    minObstacles[newRow][newCol] = newCost;
                    minHeap.offer(new int[]{newRow, newCol, newCost});
                }
            }

        }

        return -1;
    }


    public int minimumObstaclesOptimised(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        // 1. Distance array to keep track of the minimum cost to reach each cell
        int[][] minObstacles = new int[m][n];
        for (int[] row : minObstacles) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        minObstacles[0][0] = 0;

        // 2. Use Deque (ArrayDeque) instead of PriorityQueue
        Deque<int[]> deque = new ArrayDeque<>();
        // Store: {row, col, current_cost}
        deque.offerFirst(new int[]{0, 0, 0});

        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        while (!deque.isEmpty()) {
            // Always take from the FRONT
            int[] node = deque.pollFirst();
            int r = node[0];
            int c = node[1];
            int cost = node[2];

            // Since 0-1 BFS guarantees we process nodes in increasing order of cost,
            // the first time we hit the target, it is the optimal answer.
            if (r == m - 1 && c == n - 1) {
                return cost;
            }

            for (int[] d : dirs) {
                int nr = r + d[0];
                int nc = c + d[1];

                if (nr >= 0 && nc >= 0 && nr < m && nc < n) {
                    // The weight is simply the value in the grid (0 or 1)
                    int weight = grid[nr][nc];
                    int newCost = cost + weight;

                    // Relaxation Step: Only process if we found a shorter path
                    if (newCost < minObstacles[nr][nc]) {
                        minObstacles[nr][nc] = newCost;

                        // THE CORE OPTIMIZATION:
                        if (weight == 0) {
                            // Zero cost edge: "High Priority" -> Push to FRONT
                            // This ensures we explore all free paths before increasing cost
                            deque.offerFirst(new int[]{nr, nc, newCost});
                        } else {
                            // Cost + 1 edge: "Normal Priority" -> Push to BACK
                            // Process these only after current free moves are exhausted
                            deque.offerLast(new int[]{nr, nc, newCost});
                        }
                    }
                }
            }
        }
        return -1;
    }
}
