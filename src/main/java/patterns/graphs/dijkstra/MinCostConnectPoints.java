package patterns.graphs.dijkstra;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

//https://leetcode.com/problems/min-cost-to-connect-all-points/

/**
 * https://leetcode.com/problems/min-cost-to-connect-all-points/
 * Problem: Connect all points with minimum total Manhattan distance (minimum spanning tree).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate all possible spanning trees over the n points.
 *  - Compute the Manhattan cost of each tree.
 *  - Return the cheapest.
 * Time: O(n^(n-2) * n), Space: O(n)
 * Why not enough: the number of spanning trees is astronomical; Prim's/Kruskal's greedy gives the MST directly.
 *
 * Approach 2: Prim's with PriorityQueue (minCostConnectPoints)
 * Algorithm:
 *  - Offer {0, 0} (cost, node) into a min-heap and keep a cache[] of best known distance per node.
 *  - Poll {cost, u}; skip if visited[u], otherwise mark it and add cost to minCost.
 *  - For every unvisited v compute Manhattan dist to u.
 *  - If dist < cache[v], update cache[v] and offer {dist, v}.
 * Time: O(n^2 log n), Space: O(n)
 *
 * Approach 3: Prim's without PQ (minCostConnectPointsWithoutPQ)
 * Algorithm:
 *  - Start at node 0 with dist[] set to a large value.
 *  - Mark node visited and update dist[i] = min(dist[i], curDist) for every unvisited i.
 *  - Track nextNode as the unvisited node with the smallest dist.
 *  - Add dist[nextNode] to res, move to nextNode and repeat n - 1 times.
 * Time: O(n^2), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - The graph is complete (n^2 edges), so the heap-less O(n^2) Prim's beats Kruskal's for dense input.
 *  - Duplicate points have distance 0 and are fine.
 *  - Single point costs 0.
 *  - Manhattan distance is the metric; with Euclidean the same MST works but beware floating point.
 */
public class MinCostConnectPoints {

    // O(n^2 * log(n)) - time
    // O(n) - space
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        var pq = new PriorityQueue<int[]>(Comparator.comparingInt(a -> a[0]));
        var visited = new boolean[n];
        int minCost = 0;
        pq.offer(new int[]{0, 0});
        int[] cache = new int[n];
        Arrays.fill(cache, Integer.MAX_VALUE);
        while (!pq.isEmpty()) {
            int[] item = pq.poll();
            int cost = item[0];
            int u = item[1];

            if (visited[u]) {
                continue;
            }

            visited[u] = true;
            minCost += cost;

            for (int v = 0; v < n; v++) {
                if (visited[v]) {
                    continue;
                }

                int dist = Math.abs(points[u][0] - points[v][0]) + Math.abs(points[u][1] - points[v][1]);

                if (dist < cache[v]) {
                    cache[v] = dist;
                    pq.offer(new int[]{dist, v});
                }
            }
        }
        return minCost;
    }

    //O(n^2) - time
    //O(n) - space
    public int minCostConnectPointsWithoutPQ(int[][] points) {
        int n = points.length, node = 0;
        int[] dist = new int[n];
        boolean[] visit = new boolean[n];
        Arrays.fill(dist, 100000000);
        int edges = 0, res = 0;

        while (edges < n - 1) {
            visit[node] = true;
            int nextNode = -1;
            for (int i = 0; i < n; i++) {
                if (visit[i]) continue;
                int curDist = Math.abs(points[i][0] - points[node][0]) +
                        Math.abs(points[i][1] - points[node][1]);
                dist[i] = Math.min(dist[i], curDist);
                if (nextNode == -1 || dist[i] < dist[nextNode]) {
                    nextNode = i;
                }
            }
            res += dist[nextNode];
            node = nextNode;
            edges++;
        }
        return res;
    }
}
