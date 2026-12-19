package patterns.graphs.dijkstra;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.PriorityQueue;

/**
 * Problem: Find the minimum cost to reach the bottom-right cell where each cell has an arrow direction (1-4) and changing direction costs 1.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - DFS/backtrack over all paths from (0, 0) to the bottom-right.
 *  - At each cell try following its arrow (cost 0) or any other direction (cost 1).
 *  - Return the minimum total cost.
 * Time: exponential, Space: O(m*n)
 * Why not enough: revisits cells with exponentially many paths; Dijkstra / 0-1 BFS finalises each cell once.
 *
 * Approach 2: Dijkstra (minCost)
 * Algorithm:
 *  - Keep minCost[][] set to MAX_VALUE and a min-heap pq of [cost, row, col] starting at [0, 0, 0].
 *  - Poll curr and skip if minCost[row][col] != cost.
 *  - For dir = 1..4 compute newCost = cost + (dir != grid[row][col] ? 1 : 0).
 *  - If minCost[newRow][newCol] > newCost, update it and offer to pq; return minCost[last][last].
 * Time: O(m*n log(m*n)), Space: O(m*n)
 *
 * Approach 3: 0-1 BFS (minCostOptimised)
 * Algorithm:
 *  - Start with deque {0, 0} and minCost[0][0] = 0.
 *  - Poll from the front and try dir 0..3 with cost = (grid[row][col] != dir + 1) ? 1 : 0.
 *  - If minCost[row][col] + cost improves minCost[newRow][newCol], update it.
 *  - offerLast when cost == 1, offerFirst when cost == 0.
 * Time: O(m*n), Space: O(m*n)
 *
 * Follow-ups / Watch out:
 *  - Cost is 0 only when moving in the arrow's direction; changing the arrow costs 1 regardless of which new direction.
 *  - Cells can be visited more than once through different directions only if cost drops; the minCost check handles it.
 *  - Directions 1-4 map to right, left, down, up - verify the mapping when converting to 0-based.
 *  - Also solves problems like 'minimum cost to make a valid path in a grid'.
 */
public class MinObstaclesToReachEndII {
    // Direction vectors: right, left, down, up (matching grid values 1,2,3,4)
    int[][] dirs = new int[][]{{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

    public int minCost(int[][] grid) {
        int numRows = grid.length, numCols = grid[0].length;

        // Min-heap ordered by cost. Each element is [cost, row, col]
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[]{0, 0, 0});

        // Track minimum cost to reach each cell
        int[][] minCost = new int[numRows][numCols];
        for (int row = 0; row < numRows; row++) {
            Arrays.fill(minCost[row], Integer.MAX_VALUE);
        }
        minCost[0][0] = 0;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int cost = curr[0], row = curr[1], col = curr[2];

            // Skip if we've found a better path to this cell
            if (minCost[row][col] != cost) continue;

            // Try all four directions
            for (int dir = 1; dir <= 4; dir++) {
                int newRow = row + dirs[dir - 1][0];
                int newCol = col + dirs[dir - 1][1];

                // Check if new position is valid
                if (
                        newRow >= 0 &&
                                newRow < numRows &&
                                newCol >= 0 &&
                                newCol < numCols
                ) {
                    // Add cost=1 if we need to change direction
                    int newCost = cost + (dir != (grid[row][col]) ? 1 : 0);

                    // Update if we found a better path
                    if (minCost[newRow][newCol] > newCost) {
                        minCost[newRow][newCol] = newCost;
                        pq.offer(new int[]{newCost, newRow, newCol});
                    }
                }
            }
        }

        return minCost[numRows - 1][numCols - 1];
    }


    public int minCostOptimised(int[][] grid) {
        int numRows = grid.length, numCols = grid[0].length;

        // Track minimum cost to reach each cell
        int[][] minCost = new int[numRows][numCols];
        for (int[] row : minCost) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        // Use deque for 0-1 BFS - add zero cost moves to front, cost=1 to back
        Deque<int[]> deque = new ArrayDeque<>();
        deque.offerFirst(new int[]{0, 0});
        minCost[0][0] = 0;

        while (!deque.isEmpty()) {
            int[] curr = deque.pollFirst();
            int row = curr[0], col = curr[1];

            // Try all four directions
            for (int dir = 0; dir < 4; dir++) {
                int newRow = row + dirs[dir][0];
                int newCol = col + dirs[dir][1];
                int cost = (grid[row][col] != (dir + 1)) ? 1 : 0;

                // If position is valid and we found a better path
                if (isValid(newRow, newCol, numRows, numCols) && minCost[row][col] + cost < minCost[newRow][newCol]
                ) {
                    minCost[newRow][newCol] = minCost[row][col] + cost;

                    // Add to back if cost=1, front if cost=0
                    if (cost == 1) {
                        deque.offerLast(new int[]{newRow, newCol});
                    } else {
                        deque.offerFirst(new int[]{newRow, newCol});
                    }
                }
            }
        }

        return minCost[numRows - 1][numCols - 1];
    }

    // Check if coordinates are within grid bounds
    private boolean isValid(int row, int col, int numRows, int numCols) {
        return row >= 0 && row < numRows && col >= 0 && col < numCols;
    }
}
