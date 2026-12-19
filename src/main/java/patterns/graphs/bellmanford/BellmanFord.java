package patterns.graphs.bellmanford;

import java.util.Arrays;

/**
 * Problem: Find shortest distances from a start vertex in a weighted graph that may have negative edges, and detect negative cycles.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every simple path from start to each vertex v using DFS with a visited set (backtracking).
 *  - Sum the edge weights along each path and keep the minimum per vertex.
 *  - Negative cycles cannot be detected this way because simple paths never repeat a vertex.
 * Time: O(V!) in the worst case, Space: O(V)
 * Why not enough: exponential path enumeration, and it cannot report negative cycles.
 *
 * Approach 2: Bellman-Ford
 * Algorithm:
 *  - Initialize dist[] with Integer.MAX_VALUE and set dist[start] = 0.
 *  - Repeat edges - 1 times: for each edge {u, v, weight} in graph, relax it.
 *  - Relax: if dist[u] is reachable and dist[u] + weight < dist[v], set dist[v] = dist[u] + weight.
 *  - Run one more pass over all edges; if any edge can still be relaxed, a negative cycle exists, so return an empty array.
 *  - Otherwise return dist.
 * Time: O(V * E), Space: O(V)
 *
 * Follow-ups / Watch out:
 *  - Directed vs undirected: an undirected negative edge is itself a negative cycle, so treat each undirected edge as two directed ones only with non-negative weights.
 *  - Only negative cycles reachable from start matter; unreachable ones are skipped by the MAX_VALUE guard.
 *  - Guard dist[u] != MAX_VALUE before adding weight to avoid integer overflow.
 *  - Return the path: keep a parent[] array updated on each relaxation; on a negative cycle walk parent V times to land inside the cycle.
 */
public class BellmanFord {

    public static void main(String[] args) {
        BellmanFord bellmanFord = new BellmanFord();
        int[][] graph = new int[][]{
                {3, 2, 6},
                {5, 3, 1},
                {0, 1, 5},
                {1, 5, -3},
                {1, 2, -2},
                {3, 4, -2},
                {2, 4, 3}
        };
        System.out.println(Arrays.toString(bellmanFord.shortestPath(graph, 6, 0)));
    }

    private int[] shortestPath(int[][] graph, int edges, int start) {
        int[] dist = new int[edges];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[start] = 0;

        for (int i = 0; i < edges - 1; i++) {
            for (int[] edge : graph) {
                int u = edge[0];
                int v = edge[1];
                int weight = edge[2];
                if (dist[u] != Integer.MAX_VALUE && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                }
            }
        }
        // code to find negative cycle
        for (int[] edge : graph) {
            int u = edge[0];
            int v = edge[1];
            int weight = edge[2];
            if (dist[u] != Integer.MAX_VALUE && dist[u] + weight < dist[v]) {
                System.out.println("Graph contains negative cycle");
                return new int[0];
            }
        }
        return dist;
    }

}
