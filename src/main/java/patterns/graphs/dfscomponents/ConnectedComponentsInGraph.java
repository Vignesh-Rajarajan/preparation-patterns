package patterns.graphs.dfscomponents;

import java.util.ArrayList;
import java.util.List;

// https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph/
// Given n nodes labeled from 0 to n - 1 and a list of undirected edges (each edge is a pair of nodes), write a function to find the number of connected components in an undirected graph.
//
//Example 1:
//
//Input: n = 5 and edges = [[0, 1], [1, 2], [3, 4]]
//
//     0          3
//     |          |
//     1 --- 2    4
//
//Output: 2
//Example 2:
//
//Input: n = 5 and edges = [[0, 1], [1, 2], [2, 3], [3, 4]]
//
//     0           4
//     |           |
//     1 --- 2 --- 3
//
//Output:  1
/**
 * Problem: Count the number of connected components in an undirected graph of n nodes.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Keep a label[] array where label[i] = i initially.
 *  - For every edge (u, v), relabel every node having label[u] to label[v] by scanning all n nodes.
 *  - After all edges, count the distinct labels.
 * Time: O(e * n), Space: O(n)
 * Why not enough: each edge triggers an O(n) relabel scan; DFS or Union Find handles it in near linear time.
 *
 * Approach 2: DFS (countComponentsDFS)
 * Algorithm:
 *  - Build adjList with both directions for every edge.
 *  - Loop i from 0 to n-1; if visited[i] is false, increment count.
 *  - Call dfs(i, adjList, visited) to mark every node reachable from i.
 *  - Return count.
 * Time: O(n + e), Space: O(n + e)
 *
 * Approach 3: Union Find (countComponents)
 * Algorithm:
 *  - Initialise roots[i] = i for every node.
 *  - For each edge find the roots r1 and r2 of both endpoints.
 *  - If r1 != r2, set roots[r1] = r2 and decrement n (one fewer component).
 *  - Return n.
 * Time: O(e * n) worst case (no path compression), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Graph is undirected: add both directions when building the adjacency list.
 *  - Isolated nodes (no edges) are components of their own.
 *  - Duplicate edges and self-loops must not change the answer.
 *  - If edges arrive as a stream, Union Find is the right choice; DFS needs the full graph.
 */
public class ConnectedComponentsInGraph {

    public int countComponentsDFS(int n, int[][] edges) {
        List<List<Integer>> adjList = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adjList.get(edge[0]).add(edge[1]);
            adjList.get(edge[1]).add(edge[0]); // Add this line for undirected graphs
        }

        boolean[] visited = new boolean[n];
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                count++;
                dfs(i, adjList, visited);
            }
        }
        return count;
    }

    private void dfs(int vertex, List<List<Integer>> adjList, boolean[] visited) {
        visited[vertex] = true;
        for (int neighbor : adjList.get(vertex)) {
            if (!visited[neighbor]) {
                dfs(neighbor, adjList, visited);
            }
        }
    }

    public int countComponents(int n, int[][] edges) {
        int[] roots = new int[n];

        for (int i = 0; i < n; i++) {
            roots[i] = i;
        }

        for (int[] edge : edges) {
            int r1 = find(roots, edge[0]);
            int r2 = find(roots, edge[1]);

            if (r1 != r2) {
                roots[r1] = r2;
                n--;
            }
        }

        return n;
    }

    private int find(int[] roots, int key) {
        while (roots[key] != key) {
            key = roots[key];
        }

        return key;
    }
}
