package patterns.graphs.dijkstra;

import java.util.*;

/**
 * Problem: Find the shortest distance from a source to every node in an undirected graph with unit edge weights.
 *
 * Method: shortestPathToAllNodesWithUnitDistance()
 *   Brute force idea: Run a separate search per target node to find its distance from source.
 *   Brute force: Time: O(V * (V + E)), Space: O(V)
 * Approach 1: BFS
 * Algorithm:
 *  - Build an undirected adjList and set res[] to MAX_VALUE with res[source] = 0.
 *  - Offer {source, 0} into the queue.
 *  - Poll currNode and compute nextDistance = currNode[1] + 1.
 *  - For each neighbour with res[neighbour] > nextDistance, update res and offer it.
 * Time: O(V + E), Space: O(V + E)
 *
 * Method: shortestPathToAllNodesWithUnitDistanceDfs()
 * Approach 2: DFS with distance relaxation
 * Algorithm:
 *  - Build adjList and set res[] to MAX_VALUE.
 *  - For each node still at MAX_VALUE call dfs(i, 0, res, adjList).
 *  - dfs returns if result[node] <= distance, else sets result[node] = distance.
 *  - Recurse into every neighbour with distance + 1.
 * Time: O(V * E) worst case, Space: O(V + E)
 *
 * Follow-ups / Watch out:
 *  - Unit weights mean BFS is enough - Dijkstra would be unnecessary overhead.
 *  - Unreachable nodes stay at MAX_VALUE (or -1) - state your convention.
 *  - Disconnected graph: the DFS method loops over all nodes; BFS from a single source only reaches its own component.
 *  - The DFS version can re-visit nodes repeatedly and also blow the recursion stack; prefer BFS.
 */
public class ShortestPath {

    public static void main(String[] args) {
        ShortestPath sp = new ShortestPath();
        int[][] matrix = {{0, 1}, {0, 3}, {3, 4}, {4, 5}, {5, 6}, {1, 2}, {2, 6}, {6, 7}, {7, 8}, {6, 8}};
        int[] res = sp.shortestPathToAllNodesWithUnitDistanceDfs(matrix, 0, 9);
        System.out.println(Arrays.toString(res));
    }

    public int[] shortestPathToAllNodesWithUnitDistance(int[][] matrix, int source, int nodes) {
        List<List<Integer>> adjList = new ArrayList<>();
        for (int i = 0; i < nodes; i++) {
            adjList.add(new ArrayList<>());
        }

        for (int[] ints : matrix) {
            adjList.get(ints[0]).add(ints[1]);
            adjList.get(ints[1]).add(ints[0]);
        }
        int[] res = new int[nodes];
        Arrays.fill(res, Integer.MAX_VALUE);

        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{source, 0});
        res[source] = 0;

        while (!queue.isEmpty()) {
            int[] currNode = queue.poll();
            int nextDistance = currNode[1] + 1;
            for (int neighbour : adjList.get(currNode[0])) {
                if (res[neighbour] > nextDistance) {
                    res[neighbour] = nextDistance;
                    queue.offer(new int[]{neighbour, nextDistance});
                }
            }
        }
        return res;
    }

    //Unlike BFS that typically starts from one source, this DFS is potentially started from every node.
    // This is useful for finding shortest paths in graphs that might not be fully connected
    // It's important to note that while this DFS approach can find shortest paths in some cases,
    // it's not guaranteed to be as efficient or correct as BFS for all types of graphs, especially those with cycles
    public int[] shortestPathToAllNodesWithUnitDistanceDfs(int[][] matrix, int source, int nodes) {
        List<List<Integer>> adjList = new ArrayList<>();
        for (int i = 0; i < nodes; i++) {
            adjList.add(new ArrayList<>());
        }

        for (int[] ints : matrix) {
            adjList.get(ints[0]).add(ints[1]);
            adjList.get(ints[1]).add(ints[0]);
        }
        int[] res = new int[nodes];
        Arrays.fill(res, Integer.MAX_VALUE);

        for (int i = 0; i < nodes; i++) {
            //It calls DFS on each node that hasn't been visited yet (distance is still MAX_VALUE)
            if (res[i] == Integer.MAX_VALUE) {
                dfs(i, 0, res, adjList);
            }
        }

        return res;
    }

    public void dfs(int node, int distance, int[] result, List<List<Integer>> adjList) {
        if (result[node] <= distance) {
            return;
        }
        result[node] = distance;
        for (int neighbour : adjList.get(node)) {
            dfs(neighbour, distance + 1, result, adjList);
        }
    }
}
