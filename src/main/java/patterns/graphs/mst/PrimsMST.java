package patterns.graphs.mst;

import java.util.*;

/**
 * Problem: Build the minimum spanning tree of a weighted undirected graph and report its edges and total weight.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every spanning tree of the graph.
 *  - Compute the weight of each.
 *  - Return the lightest.
 * Time: O(n^(n-2) * n), Space: O(n)
 * Why not enough: exponential; Prim's grows one tree by always adding the cheapest crossing edge.
 *
 * Approach 2: Prim's with PriorityQueue
 * Algorithm:
 *  - Build adjList for both directions and add {0, 0, 0} (weight, node, parent) to the min-heap queue.
 *  - Poll curNode and skip it if visited[node] is already true.
 *  - Mark visited, add {parent, node, weight} to mst (if parent != node) and add weight to sum.
 *  - Push {nextWeight, nextNode, node} for every unvisited neighbour; return mst as an array.
 * Time: O(E log V), Space: O(V + E)
 *
 * Follow-ups / Watch out:
 *  - Prim's requires a connected graph - for a disconnected graph run it from every unvisited node (spanning forest).
 *  - Dense graphs: the array-based O(V^2) Prim's beats the heap version.
 *  - Skip already visited nodes when polling (lazy deletion).
 *  - Directed edges do not work - Prim's assumes undirected graphs.
 */
public class PrimsMST {
    public static void main(String[] args) {
        PrimsMST primsMST = new PrimsMST();
        int[][] graph = new int[][]{
                {0, 3, 6},
                {0, 1, 2},
                {3, 1, 8},
                {1, 4, 5},
                {1, 2, 3},
                {4, 2, 7}
        };
        int[][] mst = primsMST.primsMST(graph, 5);
        for (int[] edge : mst) {
            System.out.println(edge[0] + " -> " + edge[1] + " : " + edge[2]);
        }

        int[][] graph1 = new int[][]{
                {4,3,9},
                {4,0,4},
                {0,3,1},
                {0,1,2},
                {3,1,3},
                {1,2,3},
                {3,2,5},
                {2,5,8},
                {1,5,7},
        };
        int[][] mst1 = primsMST.primsMST(graph1, 6);
        for (int[] edge : mst1) {
            System.out.println(edge[0]+1 + " -> " + ++edge[1] + " : " + edge[2]);
        }
    }

    public int[][] primsMST(int[][] graph, int n) {
        Map<Integer, List<int[]>> adjList = new HashMap<>();
        for (int[] e : graph) {
            adjList.computeIfAbsent(e[0], x -> new ArrayList<>()).add(new int[]{e[1], e[2]});
            adjList.computeIfAbsent(e[1], x -> new ArrayList<>()).add(new int[]{e[0], e[2]});
        }
        boolean[] visited = new boolean[n];
        int sum = 0;
        List<int[]> mst = new ArrayList<>();
        PriorityQueue<int[]> queue = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        queue.add(new int[]{0, 0, 0}); // weight, node, parent

        while (!queue.isEmpty()) {
            int[] curNode = queue.poll();
            int weight = curNode[0];
            int node = curNode[1];
            int parent = curNode[2];

            if (visited[node]) continue;
            visited[node] = true;
            if (parent != node) {
                mst.add(new int[]{parent, node, weight});
            }
            sum += weight;
            for (int[] neighbour : adjList.getOrDefault(node, new ArrayList<>())) {
                int nextNode = neighbour[0];
                int nextWeight = neighbour[1];
                if (!visited[nextNode]) {
                    queue.add(new int[]{nextWeight, nextNode, node});
                }
            }
        }
        System.out.println("Sum of MST: " + sum);
        return mst.toArray(new int[0][]);
    }
}
