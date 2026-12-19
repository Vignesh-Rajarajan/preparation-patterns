package patterns.graphs.topologicalsort;

import java.util.*;

/**
 * Problem: Return a valid topological ordering of n nodes given dependency edges (empty list if a cycle exists).
 *
 * Method: topologicalSort()
 *   Brute force idea: Try all permutations of the nodes and return the first respecting every edge.
 *   Brute force: Time: O(V! * E), Space: O(V)
 * Approach 1: Kahn's BFS
 * Algorithm:
 *  - Build inDegree and topoMap (prev -> children) from edges.
 *  - Add all nodes with inDegree 0 to zeroInDegree.
 *  - Poll key, append it to res and decrement inDegree of each child, enqueueing those that reach 0.
 *  - If base != n a cycle exists, return an empty list; otherwise return res.
 * Time: O(V + E), Space: O(V + E)
 *
 * Method: topologicalSortDFS()
 * Approach 2: DFS post-order with stack
 * Algorithm:
 *  - Build adj with edge[1] -> edge[0].
 *  - For each unvisited node call dfs, which visits all neighbours first and then pushes node onto stack.
 *  - Pop the stack into res to get the order.
 * Time: O(V + E), Space: O(V + E)
 *
 * Follow-ups / Watch out:
 *  - Only DAGs have a topological order; always say how a cycle is reported.
 *  - The order is usually not unique - ask whether lexicographically smallest is required (use a min-heap instead of a queue).
 *  - Edge direction conventions differ (prev -> next vs next -> prev) - confirm the input format.
 *  - Disconnected graphs: start from every unvisited node / all zero in-degree nodes.
 */
public class TopologicalSortTemplate {
    public List<Integer> topologicalSort(int n, int[][] adjMat) {

        Map<Integer, Integer> inDegree = new HashMap<>();
        List<List<Integer>> topoMap = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            inDegree.put(i, 0);
            topoMap.add(new ArrayList<>());
        }

        for (int[] edge : adjMat) {
            // An edge from node A to node B means B depends on A
            int curr = edge[0];
            int prev = edge[1];
            inDegree.put(curr, inDegree.get(curr) + 1);
            topoMap.get(prev).add(curr);
        }
        int[] res = new int[n];
        int base = 0;
        Queue<Integer> zeroInDegree = new LinkedList<>();
        for (int key : inDegree.keySet()) {
            if (inDegree.get(key) == 0) {
                zeroInDegree.add(key);
            }
        }

        while (!zeroInDegree.isEmpty()) {
            int key = zeroInDegree.poll();
            res[base++] = key;
            List<Integer> children = topoMap.get(key);
            for (int child : children) {
                inDegree.put(child, inDegree.get(child) - 1);
                if (inDegree.get(child) == 0) {
                    zeroInDegree.add(child);
                }
            }
            inDegree.remove(key);
        }

        if (base != n) {
            return new ArrayList<>();
        }
        return Arrays.stream(res).collect(ArrayList::new, List::add, List::addAll);
    }

    public List<Integer> topologicalSortDFS(int n, int[][] adjMat) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : adjMat) {
            adj.get(edge[1]).add(edge[0]);
        }
        boolean[] visited = new boolean[n];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(i, adj, visited, stack);
            }
        }
        List<Integer> res = new ArrayList<>();
        while (!stack.isEmpty()) {
            res.add(stack.pop());
        }
        return res;
    }

    public void dfs(int node, List<List<Integer>> adjList, boolean[] visited, Stack<Integer> stack) {
        visited[node] = true;
        for (int neighbor : adjList.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, adjList, visited, stack);
            }
        }
        stack.push(node);
    }

}
