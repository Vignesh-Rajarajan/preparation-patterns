package patterns.graphs.dfscomponents;

import java.util.*;

//https://leetcode.com/problems/reorder-routes-to-make-all-paths-lead-to-the-city-zero/
// yet to fully understand
/**
 * https://leetcode.com/problems/reorder-routes-to-make-all-paths-lead-to-the-city-zero/
 * Problem: Find the minimum number of road directions to reverse so every city can reach city 0.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Repeatedly check, for each city, whether it can reach city 0 following directed roads (DFS).
 *  - If not, flip one road on its path and re-check.
 *  - Count the flips needed.
 * Time: O(n^2) or worse, Space: O(n)
 * Why not enough: searching which road to flip is wasteful; treating roads as an undirected tree and counting edges pointing away from 0 solves it in one pass.
 *
 * Approach 2: DFS on undirected graph
 * Algorithm:
 *  - Store each directed connection "a,b" in the edges set and add both a and b to each other's neighbors list.
 *  - DFS from city 0 using the visited array.
 *  - For each unvisited neighbor, if edges does not contain "neighbor,city" the road points away from 0, so increment changes[0].
 *  - Recurse into neighbor and return changes[0].
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - The network is a tree (n-1 roads), so every edge appears exactly once and the answer is just the count of edges pointing away from 0.
 *  - Storing edges as strings is slower; storing a direction flag in the adjacency list (cost 1 or 0) is cleaner.
 *  - Deep trees need an iterative DFS/BFS to avoid a stack overflow.
 *  - Variation: if the graph is not a tree, the problem changes completely (Eulerian/min cut reasoning).
 */
public class ReorderRoutes {

    public int minReorder(int n, int[][] connections) {
        Set<String> edges = new HashSet<>();
        Map<Integer, List<Integer>> neighbors = new HashMap<>();
        boolean[] visited = new boolean[n];
        int[] changes = {0};

        for (int[] conn : connections) {
            int a = conn[0], b = conn[1];
            edges.add(a + "," + b);
            neighbors.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
            neighbors.computeIfAbsent(b, k -> new ArrayList<>()).add(a);
        }

        dfs(0, changes, edges, neighbors, visited);
        return changes[0];
    }

    private void dfs(int city, int[] changes, Set<String> edges, Map<Integer, List<Integer>> neighbors, boolean[] visited) {
        visited[city] = true;
        for (int neighbor : neighbors.get(city)) {
            if (visited[neighbor]) continue;
            if (!edges.contains(neighbor + "," + city)) {
                changes[0]++;
            }
            dfs(neighbor, changes, edges, neighbors, visited);
        }
    }
}
