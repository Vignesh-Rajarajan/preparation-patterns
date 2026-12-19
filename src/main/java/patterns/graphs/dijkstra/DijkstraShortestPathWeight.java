package patterns.graphs.dijkstra;

import java.util.*;

// For directed acyclic graphs (DAGs) and weighted graphs: code is implementing Dijkstra's algorithm, which uses  priority queue.
// This choice is not because the graph is directed, but because it's weighted.
//In a DAG or any weighted graph, this property is crucial for finding the shortest paths efficiently.
/**
 * Problem: Compute the shortest weighted distance from src to every node in a directed weighted graph.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Run a DFS/BFS from src that explores all paths without a priority order.
 *  - Whenever a node is reached with a smaller distance, update res[node] and re-explore from it.
 *  - Continue until no update happens (label-correcting).
 * Time: O(V * E) worst case (exponential for naive DFS), Space: O(V)
 * Why not enough: nodes can be re-processed many times; the min-heap finalises each node once.
 *
 * Approach 2: Dijkstra with PriorityQueue
 * Algorithm:
 *  - Build graph as adjacency lists of {node, weight} and set res[] to MAX_VALUE with res[src] = 0.
 *  - Offer {src, 0} into a min-heap ordered by distance.
 *  - Poll currNode; for each neighbour check if res[nextNode] > distance + weight.
 *  - If so, relax res[nextNode] and offer {nextNode, distance + weight}.
 * Time: O(E log V), Space: O(V + E)
 *
 * Follow-ups / Watch out:
 *  - Dijkstra requires non-negative weights; for negative edges use Bellman-Ford.
 *  - Unreachable nodes stay at MAX_VALUE - do not add to it (overflow).
 *  - Skip stale heap entries (distance greater than res[node]) to keep the log factor tight.
 *  - If a path (not just the weight) is needed, store a parent[] array and rebuild it.
 *  - For a single target you can stop when the target is polled.
 */
public class DijkstraShortestPathWeight {

    public static void main(String[] args) {
        DijkstraShortestPathWeight sp = new DijkstraShortestPathWeight();
        int[][] matrix = {{0, 1, 2}, {0, 4, 1}, {4, 5, 4}, {4, 2, 2}, {1, 2, 3}, {2, 3, 6}, {5, 3, 1}};
        int[] res = sp.shortestPathDAG(matrix, 0, 6);
        System.out.println(Arrays.toString(res));
    }

    public int[] shortestPathDAG(int[][] matrix, int src, int nodes) {
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < nodes; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : matrix) {
            graph.get(edge[0]).add(new int[]{edge[1], edge[2]});
        }

        PriorityQueue<int[]> queue = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        queue.offer(new int[]{src, 0});
        int[] res = new int[nodes];
        Arrays.fill(res, Integer.MAX_VALUE);
        res[src] = 0;
        while (!queue.isEmpty()) {
            int[] currNode = queue.poll();
            int distance = currNode[1];
            for (int[] neighbour : graph.get(currNode[0])) {
                int nextNode = neighbour[0];
                int weight = neighbour[1];
                if (res[nextNode] > distance + weight) {
                    res[nextNode] = distance + weight;
                    queue.offer(new int[]{nextNode, distance + weight});
                }
            }
        }
        return res;
    }
}
