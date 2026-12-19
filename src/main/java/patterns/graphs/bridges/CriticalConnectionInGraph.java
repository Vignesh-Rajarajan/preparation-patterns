package patterns.graphs.bridges;

import java.util.*;

/**
 * https://leetcode.com/problems/critical-connections-in-a-network/
 * Tarjan's algorithm for finding critical connections (or bridges) in a graph
 * Lowest Reachable Discovery Time:
 * For each node, we keep track of the lowest discovery time it can reach. This includes:
 * i)  Its own discovery time
 * ii) The discovery time of any node it can reach through its neighbors
 * Critical Connection:
 * Check all neighbors (except the parent you came from).
 * If a node can't reach any node numbered earlier than itself (except through its parent), then the connection to its parent is critical.
 * <p>
 * A connection is critical if it's the only way to reach a part of the graph. In our maze analogy,
 * it's like a bridge that, if removed, would disconnect part of the maze.
 * <p>
 * Complexity:
 * Time = O(|E| + |V|)
 * Space = O(|V| + |E|)
 */
/**
 * https://leetcode.com/problems/critical-connections-in-a-network/
 * Problem: Find all edges (bridges) whose removal disconnects the network.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each edge, remove it from the graph.
 *  - Run DFS/BFS from any node and count the reachable nodes.
 *  - If fewer than n nodes are reachable, the removed edge is a bridge.
 *  - Restore the edge and continue.
 * Time: O(E * (V + E)), Space: O(V + E)
 * Why not enough: one traversal per edge; Tarjan finds all bridges in one DFS
 *
 * Approach 2: Tarjan's DFS (lowest discovery time)
 * Algorithm:
 *  - Build adjList (undirected) from connections.
 *  - DFS from server 0, stamping visitedAt[server] = startTime++ on first visit.
 *  - For each neighbor except parent, recurse and track minVisitedAtOfAllNeighbors.
 *  - If visitedAt[server] <= minVisitedAtOfAllNeighbors and parent != -1, edge (parent, server) is critical.
 *  - Return min(visitedAt[server], minVisitedAtOfAllNeighbors) to the caller.
 * Time: O(V + E), Space: O(V + E)
 *
 * Follow-ups / Watch out:
 *  - The graph is undirected; for directed graphs use strongly connected components instead.
 *  - Parallel edges: an edge with a duplicate is never a bridge, so skip by edge id rather than parent node.
 *  - Disconnected graph: run DFS from every unvisited node.
 *  - Deep recursion on 10^5 nodes can overflow the stack; mention an iterative DFS.
 *  - Articulation points use a similar low-link with a slightly different condition.
 */
public class CriticalConnectionInGraph {
    int startTime = 1;

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        if (connections == null) {
            return Collections.emptyList();
        }
        Map<Integer, List<Integer>> adjList = new HashMap<>();

        for (List<Integer> edge : connections) {
            adjList.computeIfAbsent(edge.get(0), x -> new ArrayList<>()).add(edge.get(1));
            adjList.computeIfAbsent(edge.get(1), x -> new ArrayList<>()).add(edge.get(0));
        }


        List<List<Integer>> criticalConns = new ArrayList<>();
        dfs(adjList, new int[n], 0, -1, criticalConns); // -1 is a dummy parent of the server 0
        return criticalConns;
    }

    private int dfs(Map<Integer, List<Integer>> graph, int[] visitedAt, int server, int parent, List<List<Integer>> criticalConnections) {
        if (visitedAt[server] > 0) { // return immediately if a node has been visited before
            return visitedAt[server];
        }

        visitedAt[server] = startTime++;

        int minVisitedAtOfAllNeighbors = Integer.MAX_VALUE;
        for (int neighbor : graph.getOrDefault(server, new ArrayList<>())) {
            if (neighbor == parent) { // skip parent as we only want to explore down, not up
                continue;
            }

            int neighborVisitedAt = dfs(graph, visitedAt, neighbor, server, criticalConnections);
            minVisitedAtOfAllNeighbors = Math.min(minVisitedAtOfAllNeighbors, neighborVisitedAt);
        }

        // discovery time of the current node is less than the lowest discovery time that can be reached from this node through its neighbors
        // it means that the current node cannot reach any node with a lower discovery time than itself through its neighbors
        // If a node can't reach any earlier-discovered node except through its parent,
        // it means the edge to its parent is the only way to connect this node
        // We're essentially saying: "The connection between this node and the node that led us here (its parent in the DFS tree) is critical."
        if (visitedAt[server] <= minVisitedAtOfAllNeighbors && parent != -1) { // parent != 1 to avoid creating invalid critical connection, e.g., [-1, 0]
            criticalConnections.add(Arrays.asList(parent, server));
        }

        return Math.min(visitedAt[server], minVisitedAtOfAllNeighbors);
    }
}
