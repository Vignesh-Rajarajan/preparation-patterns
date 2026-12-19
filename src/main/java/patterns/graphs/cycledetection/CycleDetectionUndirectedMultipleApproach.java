package patterns.graphs.cycledetection;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * Problem: Detect whether an undirected graph given as edge lists contains a cycle.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every edge (u, v), temporarily remove it.
 *  - Check with DFS/BFS whether u can still reach v.
 *  - If yes, the edge lies on a cycle, so return true; otherwise restore it and continue.
 * Time: O(E * (V + E)), Space: O(V + E)
 * Why not enough: one traversal per edge; one DFS/BFS with parent tracking is O(V + E)
 *
 * Method: isCycleExists() - Approach 2: BFS with parent tracking
 * Algorithm:
 *  - Build adjList by adding each edge in both directions.
 *  - For each unvisited i, offer {i, -1} into queue and mark visited[i].
 *  - Poll {node, parent} and scan adjList.get(node).
 *  - If neighbor is unvisited, mark it visited and offer {neighbor, node}.
 *  - If neighbor is visited and neighbor != parent, return true; otherwise return false at the end.
 * Time: O(V + E), Space: O(V + E)
 *
 * Method: isCycleExistsDFS() - Approach 3: DFS with parent tracking
 * Algorithm:
 *  - Build adjList the same way and keep visited[].
 *  - For each unvisited vertex, call dfs(i, adjList, visited, -1).
 *  - In dfs(), mark vertex visited and loop over its neighbors, recursing into unvisited ones with vertex as parent.
 *  - A neighbor != parent signals a cycle and returns true.
 *  - Return false if no component reports a cycle.
 * Time: O(V + E), Space: O(V + E)
 *
 * Follow-ups / Watch out:
 *  - Undirected: the parent is a legitimate visited neighbor; skipping it by node breaks with parallel edges (use edge id).
 *  - Disconnected graph: start from every unvisited vertex.
 *  - Self-loops count as cycles.
 *  - Union-Find is a good alternative, especially when edges arrive incrementally.
 */
public class CycleDetectionUndirectedMultipleApproach {
    public boolean isCycleExists(int[][] graph) {
        int n = graph.length;
        boolean[] visited = new boolean[n];
        List<List<Integer>> adjList = new ArrayList<>();

        // Build adjacency list
        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
            for (int j : graph[i]) {
                adjList.get(i).add(j);
                adjList.get(j).add(i); // Add this line for undirected graphs
            }
        }

        Queue<int[]> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (visited[i]) {
                continue;
            }
            queue.offer(new int[]{i, -1});
            visited[i] = true;

            while (!queue.isEmpty()) {
                int[] current = queue.poll();
                int node = current[0];
                int parent = current[1];
                // 0 - 1
                // |   |
                // 2 - 3
                // queue = [[0, -1]]
                //visited = [true, false, false, false]
                // after first iteration
                // queue = [[1, 0], [2, 0]]
                // visited = [true, true, true, false
                // after second iteration
                // queue = [[2, 0], [3, 1]]
                //visited = [true, true, true, true]
                // Dequeue node 2 and check its neighbors (0 and 3).
                //Neighbor 0 is already visited but is the parent of node 2, so no cycle is detected.
                //Neighbor 3 is already visited and is not the parent of node 2, indicating a cycle.
                for (int neighbor : adjList.get(node)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.offer(new int[]{neighbor, node});
                    } else if (neighbor != parent) {
                        return true;
                    }
                }
            }

        }
        return false;
    }

    public boolean isCycleExistsDFS(int[][] graph) {
        int n = graph.length;
        boolean[] visited = new boolean[n];
        List<List<Integer>> adjList = new ArrayList<>();

        // Build adjacency list
        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
            for (int j : graph[i]) {
                adjList.get(i).add(j);
                adjList.get(j).add(i); // Add this line for undirected graphs
            }
        }

        for (int i = 0; i < graph.length; i++) {
            if (!visited[i] && dfs(i, adjList, visited, -1)) {
                return true;
            }
        }
        return false;
    }

    private boolean dfs(int vertex, List<List<Integer>> adjList, boolean[] visited, int parent) {
        visited[vertex] = true;
        for (int neighbor : adjList.get(vertex)) {
            if (!visited[neighbor] && dfs(neighbor, adjList, visited, vertex)) {
                return true;
            }
            if (neighbor != parent) {
                return true;
            }
        }
        return false;
    }
}
