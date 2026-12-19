package patterns.graphs.dfscomponents;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Problem: Find the maximum number of bombs that can be detonated by triggering a single bomb (chain reaction by radius).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every bomb i, simulate the explosion with a recursive search.
 *  - To find the bombs triggered by a bomb, scan all other bombs and test the squared distance against radius^2 without prebuilding a graph.
 *  - Count the bombs reached and keep the maximum.
 * Time: O(n^3), Space: O(n)
 * Why not enough: same cubic time, but recomputes distances repeatedly; prebuilt graph here makes each DFS cheaper to follow.
 *
 * Approach 2: Directed Graph + DFS from every node
 * Algorithm:
 *  - Build graph where edge i -> j exists if distanceSq(i, j) <= radiusSq of bomb i.
 *  - For each bomb i run performDFS(i, n, graph) with a stack and a visited array.
 *  - Each popped node increments count; unvisited neighbours are marked and pushed.
 *  - Track maxDetonated across all start nodes and return it.
 * Time: O(n^3), Space: O(n^2)
 *
 * Follow-ups / Watch out:
 *  - The graph is directed: bomb A may trigger B while B cannot trigger A.
 *  - Use long (or squared distance in long) - coordinates and radii up to 1e5 overflow int.
 *  - Compare dx*dx + dy*dy <= r*r to avoid sqrt and floating point errors.
 *  - Because of directed edges, one DFS from any single node is not enough; you must try every start.
 */
public class MaxBombDetonation {
    public int maximumDetonation(int[][] bombs) {
        int n = bombs.length;
        // Adjacency list for the directed graph
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        // 1. Build the Graph O(N^2)
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) continue;

                long xi = bombs[i][0], yi = bombs[i][1], ri = bombs[i][2];
                long xj = bombs[j][0], yj = bombs[j][1];

                // Calculate Euclidean distance squared: (x1-x2)^2 + (y1-y2)^2
                long distanceSq = (xi - xj) * (xi - xj) + (yi - yj) * (yi - yj);
                long radiusSq = ri * ri;

                // If distance is within radius, i detonates j
                if (distanceSq <= radiusSq) {
                    graph.get(i).add(j);
                }
            }
        }

        int maxDetonated = 0;

        // 2. Perform DFS/BFS from every node to find reachability
        // Total Complexity: O(N * (N + E)) -> Worst case O(N^3)
        for (int i = 0; i < n; i++) {
            int count = performDFS(i, n, graph);
            maxDetonated = Math.max(maxDetonated, count);
        }

        return maxDetonated;
    }

    private int performDFS(int startNode, int n, List<List<Integer>> graph) {
        boolean[] visited = new boolean[n];
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);
        visited[startNode] = true;
        int count = 0;

        while (!stack.isEmpty()) {
            int curr = stack.pop();
            count++;

            for (int neighbor : graph.get(curr)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    stack.push(neighbor);
                }
            }
        }
        return count;
    }
}
