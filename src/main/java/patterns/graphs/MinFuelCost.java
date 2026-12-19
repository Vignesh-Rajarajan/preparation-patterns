package patterns.graphs;

import java.util.ArrayList;
import java.util.List;

//https://leetcode.com/problems/minimum-fuel-cost-to-report-to-the-capital
/**
 * Problem: Minimum liters of fuel for all representatives (one per city) in a tree to reach capital 0, with cars of given seats.
 * Link: https://leetcode.com/problems/minimum-fuel-cost-to-report-to-the-capital
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each city, compute the path up to the capital by following parents.
 *  - Simulate the cars on each edge by counting how many people cross it.
 *  - Add ceil(people / seats) per edge and sum.
 * Time: O(n^2), Space: O(n)
 * Why not enough: recounting people per edge is slow; one DFS gives each subtree size.
 *
 * Approach 2: DFS with subtree passenger counts
 * Algorithm:
 *  - Build an undirected adjList from roads; n = roads.length + 1.
 *  - Run dfs(0, -1, adjList, result, seats) from the capital.
 *  - In dfs, for each child neigh (skipping parent) get p = dfs(neigh, node, ...) and add it to passengers.
 *  - Add ceil(p / seats) cars (1 liter each edge) to result[0] for the edge neigh -> node.
 *  - Return passengers + 1 (children plus the person at the current node).
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - It is a tree, so skip only the parent during DFS (no visited set).
 *  - Use long for the result, it can exceed int.
 *  - Cars can be shared across subtrees only at a meeting city, but ceil per edge is still optimal.
 *  - A very deep tree overflows the recursion stack; use iterative topological peeling from leaves.
 */
public class MinFuelCost {
    public long minimumFuelCost(int[][] roads, int seats) {
        int n = roads.length + 1;
        List<Integer>[] adjList = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adjList[i] = new ArrayList<>();
        }

        for (int[] node : roads) {
            adjList[node[0]].add(node[1]);
            adjList[node[1]].add(node[0]);
        }

        long[] result = new long[1];
        dfs(0, -1, adjList, result, seats);
        return result[0];
    }

    public int dfs(int node, int parent, List<Integer>[] adjList, long[] result, int seats) {
        // Initialize passengers from children
        int passengers = 0;

        for (int neigh : adjList[node]) {
            if (neigh == parent) continue;

            // Get passengers from the child node
            int p = dfs(neigh, node, adjList, result, seats);

            // Add valid passengers from subtree
            passengers += p;

            // Calculate fuel cost to bring 'p' people from 'neigh' to 'node'
            // Logic: 1 car can take 'seats' people.
            result[0] += Math.ceil((double) p / seats);
        }

        // IMPORTANT: Return total from children + 1 (the person at the current node)
        return passengers + 1;
    }
}
