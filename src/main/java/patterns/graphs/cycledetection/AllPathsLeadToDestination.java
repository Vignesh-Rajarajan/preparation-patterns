package patterns.graphs.cycledetection;

import java.util.*;

/**
 * Problem: Check whether every path starting at source ends only at destination (no dead ends elsewhere, no infinite loops).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every path from source with plain DFS, without any visited memo.
 *  - If a path hits a node with no outgoing edges that is not destination, return false.
 *  - If a path revisits a node on the current path (cycle), return false.
 *  - Return true only if every path ends at destination.
 * Time: O(number of paths) exponential, Space: O(n)
 * Why not enough: re-explores shared subpaths; 3-state colouring verifies each node once
 *
 * Approach 2: DFS with 3-state colouring
 * Algorithm:
 *  - Build graph (node -> neighbors) from edges and set every entry of states[] to UNVISITED.
 *  - In dfs(), return false if states[node] == VISITING (cycle) and true if VERIFIED.
 *  - If node has no neighbors, return node == dest.
 *  - Mark node as VISITING, then require dfs() to be true for every neighbor.
 *  - Mark node VERIFIED and return true.
 * Time: O(n + E), Space: O(n + E)
 *
 * Follow-ups / Watch out:
 *  - Destination must have no outgoing edges, otherwise paths can continue past it or loop.
 *  - Self-loops and parallel edges count as cycles.
 *  - Source unconnected to destination: a dead end elsewhere returns false.
 *  - Disconnected nodes not reachable from source are irrelevant.
 */
public class AllPathsLeadToDestination {
    public boolean leadsToDestination(int n, int[][] edges, int source, int destination) {
        // 1. Build Graph (Adjacency List)
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int[] edge : edges) {
            graph.computeIfAbsent(edge[0], k -> new ArrayList<>()).add(edge[1]);
        }

        // 2. Initialize states
        State[] states = new State[n];
        Arrays.fill(states, State.UNVISITED);

        // 3. Start DFS
        return dfs(graph, source, destination, states);
    }

    private boolean dfs(Map<Integer, List<Integer>> graph, int node, int dest, State[] states) {
        // If we found a cycle (loop back to a node currently in the stack)
        if (states[node] == State.VISITING) return false;

        // If we already verified this node is safe, no need to check again
        if (states[node] == State.VERIFIED) return true;

        List<Integer> neighbors = graph.getOrDefault(node, new ArrayList<>());

        // CHECK 1: Leaf Node Check
        // If no outgoing edges, this MUST be the destination
        if (neighbors.isEmpty()) {
            return node == dest;
        }

        // Mark as currently visiting (for cycle detection)
        states[node] = State.VISITING;

        // CHECK 2: Traverse all paths
        for (int neighbor : neighbors) {
            if (!dfs(graph, neighbor, dest, states)) {
                return false; // One of the paths failed
            }
        }

        // Mark as verified safe (backtracking)
        states[node] = State.VERIFIED;
        return true;
    }

    // 0 = unvisited, 1 = visiting (cycle check), 2 = verified
    enum State {UNVISITED, VISITING, VERIFIED}

}
