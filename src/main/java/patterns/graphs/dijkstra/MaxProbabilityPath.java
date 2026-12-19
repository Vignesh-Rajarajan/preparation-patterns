package patterns.graphs.dijkstra;

import patterns.graphs.Pair;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * https://leetcode.com/problems/path-with-maximum-probability
 */
/**
 * https://leetcode.com/problems/path-with-maximum-probability
 * Problem: Find the path from start to end in an undirected graph with the maximum success probability.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - DFS from start over all simple paths to end.
 *  - Multiply the edge probabilities along each path.
 *  - Return the maximum product found (0 if none).
 * Time: exponential, Space: O(V)
 * Why not enough: number of simple paths is huge; Dijkstra with a max heap works because probabilities <= 1 never increase along a path.
 *
 * Approach 2: Dijkstra with Max Heap
 * Algorithm:
 *  - Build a graph map of Pair(neighbor, probability) for both directions.
 *  - Offer (start, 1.0) into a PriorityQueue ordered by highest probability.
 *  - Remove the best temp; skip if costs[currNode] is already set, else store currProb and stop at end.
 *  - Push each unfinalised adjacent node with currProb * adjProb; return costs[end] or 0 if null.
 * Time: O(E log V), Space: O(V + E)
 *
 * Follow-ups / Watch out:
 *  - Works only because probabilities are in [0, 1] - products never grow, mirroring non-negative weights.
 *  - Alternative: Bellman-Ford with early exit, or Dijkstra on -log(p) weights.
 *  - Return 0 when end is unreachable.
 *  - Precision: multiply directly instead of summing logs unless numbers underflow.
 */
public class MaxProbabilityPath {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start, int end) {
        // Create the weighted undirected graph (adjacency list).
        Map<Integer, List<Pair<Integer, Double>>> graph = new HashMap<>();  // It's better to create a separate class instead of using Pair<> but this is leetcode.
        for (int i = 0; i < n; ++i) graph.put(i, new ArrayList<>());
        for (int i = 0; i < edges.length; ++i) {
            graph.get(edges[i][0]).add(new Pair<>(edges[i][1], succProb[i]));
            graph.get(edges[i][1]).add(new Pair<>(edges[i][0], succProb[i]));
        }
        // Dijkstra to find max probability path from start to end node.
        Double[] costs = new Double[n];
        // Order from greatest to lowest probability.
        PriorityQueue<Pair<Integer, Double>> queue = new PriorityQueue<>((a, b) -> Double.compare(b.value(), a.value()));
        queue.add(new Pair<>(start, 1.0));    // Initially we are at the start node with a probability of 1.
        while (!queue.isEmpty()) {
            Pair<Integer, Double> temp = queue.remove();
            int currNode = temp.key();
            double currProb = temp.value();

            if (costs[currNode] != null) continue;
            costs[currNode] = currProb;
            if (currNode == end) break;

            for (Pair<Integer, Double> adjacentNode : graph.get(currNode)) {
                int adjNode = adjacentNode.key();
                double adjProb = adjacentNode.value();
                if (costs[adjNode] == null) {
                    queue.add(new Pair<>(adjNode, currProb * adjProb));
                }
            }
        }
        return costs[end] == null ? 0 : costs[end];
    }
}
