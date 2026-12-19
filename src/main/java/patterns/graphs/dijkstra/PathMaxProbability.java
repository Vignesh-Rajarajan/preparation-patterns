package patterns.graphs.dijkstra;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

//https://leetcode.com/problems/path-with-maximum-probability/
/**
 * https://leetcode.com/problems/path-with-maximum-probability/
 * Problem: Find the maximum success probability path between start_node and end_node in an undirected graph.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - DFS over all simple paths from start_node to end_node.
 *  - Multiply edge probabilities along each path.
 *  - Return the best product or 0.
 * Time: exponential, Space: O(V)
 * Why not enough: path enumeration is exponential; a max-heap Dijkstra settles each node once.
 *
 * Approach 2: Dijkstra with Max Heap
 * Algorithm:
 *  - Build graph of Pair(node, probability) for both directions; maxProb[start_node] = 1.0.
 *  - Offer Pair(start_node, 1.0) into a max-heap ordered by probability.
 *  - Poll curr; return curProb if u == end_node, skip if curProb < maxProb[u].
 *  - If curProb * edgeProb > maxProb[v], update maxProb[v] and offer; finally return maxProb[end_node].
 * Time: O(E log V), Space: O(V + E)
 *
 * Follow-ups / Watch out:
 *  - Probabilities are in [0, 1], which is what makes the greedy Dijkstra valid.
 *  - Bellman-Ford style relaxation (n-1 rounds) also works and is simpler for small graphs.
 *  - Return 0 if unreachable.
 *  - A 0-probability edge is effectively no edge.
 */
public class PathMaxProbability {

    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        // 1. Build Adjacency List
        List<List<Pair>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            double p = succProb[i];
            // Undirected graph
            graph.get(u).add(new Pair(v, p));
            graph.get(v).add(new Pair(u, p));
        }

        // 2. Initialize Probabilities
        double[] maxProb = new double[n];
        maxProb[start_node] = 1.0;

        // 3. Priority Queue (Max Heap)
        // Orders elements by probability descending (Largest first)
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Double.compare(b.probability, a.probability));
        pq.offer(new Pair(start_node, 1.0));

        // 4. Dijkstra Loop
        while (!pq.isEmpty()) {
            Pair curr = pq.poll();
            int u = curr.node;
            double curProb = curr.probability;

            // Optimization: If we extracted the target, this is the best path
            if (u == end_node) {
                return curProb;
            }

            // Optimization: If current path is worse than what we already found for u, skip
            if (curProb < maxProb[u]) {
                continue;
            }

            for (Pair neighbor : graph.get(u)) {
                int v = neighbor.node;
                double edgeProb = neighbor.probability;

                // Relaxation step: If new path is better (higher probability)
                if (curProb * edgeProb > maxProb[v]) {
                    maxProb[v] = curProb * edgeProb;
                    pq.offer(new Pair(v, maxProb[v]));
                }
            }
        }

        // If end_node is unreachable, maxProb[end_node] will remain 0.0
        return maxProb[end_node];
    }

    // Helper class to store node and its probability from start
    static class Pair {
        int node;
        double probability;

        Pair(int node, double probability) {
            this.node = node;
            this.probability = probability;
        }
    }

}
