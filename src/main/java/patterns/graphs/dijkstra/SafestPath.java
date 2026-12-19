package patterns.graphs.dijkstra;

import java.util.*;

//https://leetcode.com/problems/find-the-safest-path-in-a-grid/
//https://neetcode.io/solutions/find-the-safest-path-in-a-grid
/**
 * https://leetcode.com/problems/find-the-safest-path-in-a-grid/
 * Problem: Find a path from (0, 0) to (n-1, n-1) maximising the minimum Manhattan distance to any thief.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every cell compute its Manhattan distance to the nearest thief by scanning all thieves.
 *  - DFS all paths from (0, 0) to (n-1, n-1), tracking the minimum safeness on the path.
 *  - Return the maximum of those minima.
 * Time: O(n^4) for distances plus exponential paths, Space: O(n^2)
 * Why not enough: both parts are slow; multi-source BFS gives distances in O(n^2) and a max-heap Dijkstra / binary search handles the path part.
 *
 * Approach 2: Multi-source BFS + Dijkstra (max heap)
 * Algorithm:
 *  - Offer every thief cell (value 1) into the queue with dist = 0 and run level-by-level BFS to fill dist[][] for all cells.
 *  - Offer {dist[0][0], 0, 0} into a max-heap.
 *  - Poll curr; return distance at (n-1, n-1).
 *  - For each unvisited neighbour mark visit and offer {min(distance, dist[r2][c2]), r2, c2}.
 * Time: O(n^2 log n), Space: O(n^2)
 *
 * Follow-ups / Watch out:
 *  - If (0, 0) or (n-1, n-1) holds a thief the answer is 0.
 *  - This is a maximin path: use min when carrying the safeness and a max-heap.
 *  - Alternative: binary search on safeness + BFS, or sort cells by distance with Union Find.
 *  - Distance is Manhattan (BFS in 4 directions on the empty grid gives exactly that).
 */
public class SafestPath {
    public int maximumSafenessFactor(List<List<Integer>> grid) {
        int n = grid.size();
        int[][] dist = new int[n][n];
        for (int[] a : dist) {
            Arrays.fill(a, -1);
        }
        Deque<int[]> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid.get(i).get(j) == 1) {
                    queue.offer(new int[]{i, j});
                    dist[i][j] = 0;
                }
            }
        }

        int level = 0;
        while (!queue.isEmpty()) {
            int size = queue.size(); // Capture size snapshot
            for (int i = 0; i < size; i++) {
                int[] co = queue.poll();
                int r = co[0];
                int c = co[1];

                for (int[] dir : new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
                    int r2 = r + dir[0], c2 = c + dir[1];
                    if (inBounds(r2, c2, n) && dist[r2][c2] == -1) {
                        dist[r2][c2] = level + 1;
                        queue.offer(new int[]{r2, c2});
                    }
                }

            }
            level++;
        }

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        maxHeap.offer(new int[]{dist[0][0], 0, 0});
        boolean[][] visit = new boolean[n][n];

        while (!maxHeap.isEmpty()) {
            int[] curr = maxHeap.poll();
            int distance = curr[0], r = curr[1], c = curr[2];
            if (r == n - 1 && c == n - 1) {
                return distance;
            }

            for (int[] dir : new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
                int r2 = r + dir[0], c2 = c + dir[1];
                if (inBounds(r2, c2, n) && !visit[r2][c2]) {
                    visit[r2][c2] = true;
                    int dist2 = Math.min(distance, dist[r2][c2]);
                    maxHeap.offer(new int[]{dist2, r2, c2});
                }
            }

        }

        return 0;
    }

    private boolean inBounds(int r, int c, int N) {
        return r >= 0 && c >= 0 && r < N && c < N;
    }
}
