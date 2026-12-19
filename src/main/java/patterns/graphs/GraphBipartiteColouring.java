package patterns.graphs;

import java.util.List;

/**
 * Problem: Decide whether a graph can be colored with at most m colors so that no two adjacent vertices share a color (m-coloring).
 *
 * Approach 1: Brute Force (Backtracking)
 * Algorithm:
 *  - graphColoring() builds the adjacency matrix graph[v][v] from edges and a color[] array.
 *  - graphColoringUtil() tries each currentColor from 1 to maxColors for the current vertex.
 *  - isSafe() checks that no adjacent vertex already has currentColor.
 *  - If safe, assign color[vertex] and recurse to vertex + 1; return true when vertex == totalVertices.
 *  - If the recursion fails, reset color[vertex] = 0 (backtrack) and try the next color.
 * Time: O(m^V), Space: O(V)
 *
 * Follow-ups / Watch out:
 *  - This is the m-coloring decision problem, which is NP-complete for m >= 3; the exponential time is expected, mention pruning and vertex ordering (highest degree first).
 *  - For m == 2 it collapses to bipartite checking in O(V + E).
 *  - Adjacency matrix costs O(V^2) space; use adjacency lists for sparse graphs.
 *  - Duplicate edges and self loops: a self loop makes colouring impossible for any m.
 */
public class GraphBipartiteColouring {

    boolean isSafe(int vertex, int[][] graph, int[] color, int currentColor,
                   int totalVertices) {
        // Checking if the connected nodes to vertex have the same color as currentColor
        for (int i = 0; i < totalVertices; i++) {
            if (graph[vertex][i] == 1 && currentColor == color[i]) {
                return false; // Not safe if adjacent vertex has the same color
            }
        }
        return true; // Safe to color
    }

    boolean graphColoringUtil(int[][] graph, int maxColors, int[] color, int vertex,
                              int totalVertices) {
        if (vertex == totalVertices) {
            return true;
        }
        for (int currentColor = 1; currentColor <= maxColors; currentColor++) {
            if (isSafe(vertex, graph, color, currentColor, totalVertices)) {
                color[vertex] = currentColor;

                if (graphColoringUtil(graph, maxColors, color, vertex + 1,
                        totalVertices)) {
                    return true;
                }


                color[vertex] = 0;
            }
        }
        return false;
    }

    boolean graphColoring(int v, List<int[]> edges, int m) {
        int[][] graph = new int[v][v];
        for (int[] edge : edges) {
            graph[edge[0]][edge[1]] = 1;
            graph[edge[1]][edge[0]] = 1;
        }
        int[] color = new int[v]; // Array to store colors assigned to vertices
        return graphColoringUtil(graph, m, color, 0, v);
    }
}
