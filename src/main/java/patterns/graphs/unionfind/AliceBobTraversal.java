package patterns.graphs.unionfind;

import java.util.*;
// https://leetcode.com/problems/most-profitable-path-in-a-tree/
/**
 * https://leetcode.com/problems/most-profitable-path-in-a-tree/
 * Problem: Alice walks from root 0 to a leaf and Bob walks from node bob to 0; find Alice's maximum net income when gates are shared.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every root-to-leaf path for Alice.
 *  - For each path, simulate Bob's walk to 0 step by step and compute shared gate costs.
 *  - Return the maximum income over all of Alice's paths.
 * Time: O(L * n), Space: O(n) where L = number of leaves
 * Why not enough: Bob's path is recomputed for every leaf; computing Bob's arrival times once reduces it to O(n).
 *
 * Approach 2: DFS for Bob's path + BFS for Alice
 * Algorithm:
 *  - Build the undirected graph from edges.
 *  - Run findBobPath(bob, -1, 0, ...) to record Bob's arrival time at every node on his path to 0 in bobTimeline (backtracking off-path nodes).
 *  - BFS from {0, 0, 0} (node, time, income) for Alice; add amount[node] if Bob never came or Alice is earlier, half if equal time, nothing if later.
 *  - At a leaf (graph.get(node).size() == 1 and node != 0) update maxIncome, else push unvisited neighbours.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Bob's route to 0 is unique because the graph is a tree.
 *  - If both arrive at the same time, each pays/gets half of the amount.
 *  - Node amounts can be negative (gate costs) - maximum income can be negative.
 *  - A leaf is a non-root node with degree 1; the root being a leaf is special-cased (n == 1 or root with one child).
 */
public class AliceBobTraversal {
    // --- PART 1: Bob's Journey (DFS) ---
    // records the time Bob arrives at each node in the 'bobTimeline' map.
    private boolean findBobPath(int currNode, int parent, int time, Map<Integer, Integer> bobTimeline, List<List<Integer>> graph) {
        // Record Bob's arrival time
        bobTimeline.put(currNode, time);

        // If Bob reached home (Node 0), we found the path
        if (currNode == 0) {
            return true;
        }

        for (int neighbor : graph.get(currNode)) {
            // PREVENT CYCLE: Just check if the neighbor is where we came from
            if (neighbor != parent) {
                if (findBobPath(neighbor, currNode, time + 1, bobTimeline, graph)) {
                    return true;
                }
            }
        }

        // Backtrack
        bobTimeline.remove(currNode);
        return false;
    }

    // --- MAIN FUNCTION ---
    public int mostProfitablePath(int[][] edges, int bob, int[] amount) {
        int n = amount.length;

        // 1. Build the Map (Graph)
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        // 2. Create Bob's Timeline
        // We calculate exactly when Bob visits specific nodes.
        Map<Integer, Integer> bobTimeline = new HashMap<>();
        boolean[] visited = new boolean[n];
        findBobPath(bob, -1, 0, bobTimeline, graph);

        // 3. Alice's Adventure (BFS)
        // Queue stores int array: {node, time, income}
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{0, 0, 0}); // Alice starts at node 0, time 0, income 0

        // Reset visited array for Alice's turn
        Arrays.fill(visited, false);

        int maxIncome = Integer.MIN_VALUE;

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int node = curr[0];
            int time = curr[1];
            int income = curr[2];

            visited[node] = true;

            // --- INTERACTION LOGIC ---

            // Scenario 1: Bob never visited this node.
            if (!bobTimeline.containsKey(node)) {
                income += amount[node];
            }
            // Scenario 2: Alice arrived FIRST.
            else if (time < bobTimeline.get(node)) {
                income += amount[node];
            }
            // Scenario 3: They arrived at the SAME TIME.
            else if (time == bobTimeline.get(node)) {
                income += (amount[node] / 2);
            }
            // Scenario 4: Alice arrived LATE (time > bobTimeline).
            // Income doesn't change (+0) because the gate is already open.

            // --- CHECK IF LEAF NODE ---
            // A leaf has only 1 connection (the one we came from), unless it's the root (0) acting as a leaf.
            if (graph.get(node).size() == 1 && node != 0) {
                maxIncome = Math.max(maxIncome, income);
            }

            // --- CONTINUE EXPLORING ---
            for (int neighbor : graph.get(node)) {
                if (!visited[neighbor]) {
                    q.add(new int[]{neighbor, time + 1, income});
                }
            }
        }

        return maxIncome;
    }
}
