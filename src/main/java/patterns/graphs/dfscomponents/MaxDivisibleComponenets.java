package patterns.graphs.dfscomponents;

import java.util.ArrayList;
import java.util.List;
//https://leetcode.com/problems/maximum-number-of-k-divisible-components/
/**
 * https://leetcode.com/problems/maximum-number-of-k-divisible-components/
 * Problem: Split a tree into the maximum number of connected components whose value sums are divisible by k.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every subset of edges to cut (2^(n-1) options).
 *  - For each subset, compute the sum of every resulting component.
 *  - Keep the subset with the most components where every sum is divisible by k.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: exponential; the greedy subtree-sum cut is O(n).
 *
 * Approach 2: DFS on tree with subtree sums
 * Algorithm:
 *  - Build the undirected adjacency list adj from edges.
 *  - Run dfs(0, -1, ...) accumulating sum = values[currentNode] + sums returned by children.
 *  - If sum % k == 0, increment componentCount and return 0 (cut the edge to the parent).
 *  - Otherwise return sum so the parent merges it into its own component.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - It is a tree (n-1 edges, connected), so no visited set beyond the parent check is needed.
 *  - Total sum is guaranteed divisible by k, which is why greedy cutting never leaves a bad remainder.
 *  - Use long for sums - values up to 1e9 times n overflows int.
 *  - Deep trees (skewed) may need an iterative DFS or topological peeling from the leaves.
 */
public class MaxDivisibleComponenets {
    private int componentCount = 0;

    public int maxKDivisibleComponents(int n, int[][] edges, int[] values, int k) {
        // 1. Build Adjacency List
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        // 2. Start DFS from the root (node 0)
        dfs(0, -1, adj, values, k);

        return componentCount;
    }

    private long dfs(int currentNode, int parentNode, List<List<Integer>> adj, int[] values, int k) {
        // Initialize sum with the current node's value
        long sum = values[currentNode];

        // Traverse neighbors
        for (int neighbor : adj.get(currentNode)) {
            if (neighbor != parentNode) {
                // Add the sum returned from the child subtree
                sum += dfs(neighbor, currentNode, adj, values, k);
            }
        }

        // 3. Check if the current subtree sum is divisible by k
        if (sum % k == 0) {
            componentCount++;
            return 0; // Cut the edge effectively by returning 0 to the parent
        }

        // If not divisible, pass the sum up to the parent to be combined
        return sum;
    }
}
