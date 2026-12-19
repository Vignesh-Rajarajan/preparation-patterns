package patterns.graphs;

import java.util.Arrays;

/**
 * Problem: Compute all-pairs shortest paths of a weighted directed graph given as an adjacency matrix.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every pair (i, j), find the shortest path by running Dijkstra or Bellman Ford from i.
 *  - Collect distances into an n x n matrix.
 * Time: O(V * E log V) with Dijkstra (non-negative weights), Space: O(V^2)
 * Why not enough: fine for sparse graphs, but Floyd Warshall is simpler and handles negative edges in O(V^3).
 *
 * Approach 2: Floyd Warshall
 * Algorithm:
 *  - For each intermediate vertex k from 0 to graph.length-1.
 *  - For each pair (i, j) with i, j, k all different.
 *  - Relax: graph[i][j] = min(graph[i][j], graph[i][k] + graph[k][j]).
 *  - Print the final distance matrix row by row.
 * Time: O(V^3), Space: O(1) extra (in place)
 *
 * Follow-ups / Watch out:
 *  - Negative edges are fine, negative cycles are not: after the run a negative graph[i][i] reveals one (here the diagonal is skipped, so check it separately).
 *  - INF = 100000 must exceed any real path length and INF + INF must not overflow; with large weights use a bigger sentinel or skip INF values.
 *  - Loop order matters: the intermediate vertex k must be the outermost loop.
 *  - To print the actual path keep a next[i][j] matrix.
 */
public class FloydWarshall {

    private static int INF = 100000;

    public static void main(String[] args) {
        int[][] graph = {{0, 3, INF, 7}, {8, 0, 2, INF}, {5, INF, 0, 1}, {2, INF, INF, 0}};
        FloydWarshall floyd = new FloydWarshall();
        floyd.shortestPath(graph);
    }

    private void shortestPath(int[][] graph) {
        for (int k = 0; k < graph.length; k++) {
            for (int i = 0; i < graph.length; i++) {
                for (int j = 0; j < graph[i].length; j++) {
                    if (i != k && j != k && i != j) {
                        graph[i][j] = Math.min(graph[i][j], graph[i][k] + graph[k][j]);
                    }
                }
            }
        }

        for (int[] ints : graph) {
            System.out.println(Arrays.toString(ints));
        }
    }
}
