package patterns.graphs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/**
 * https://leetcode.com/discuss/interview-question/867806/q3-online-microsoft-interview-finding-rome
 */
/**
 * Problem: Given directed roads A[i] -> B[i], find the city "Rome" that has only incoming roads (all other cities lead to it), or -1.
 * Link: https://leetcode.com/discuss/interview-question/867806/q3-online-microsoft-interview-finding-rome
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every city, compute whether it has outgoing roads and whether every other city can reach it.
 *  - Run a BFS/DFS from each city on the reversed graph to check that all cities are reached.
 *  - Return the one city that satisfies both, else -1.
 * Time: O(n * (n + E)), Space: O(n + E)
 * Why not enough: repeated traversal; indegree and outdegree counts with Kahn sorting does it once.
 *
 * Approach 2: Topological sort (Kahn's algorithm)
 * Algorithm:
 *  - Build adjList and count indegree[] and outdegree[] for each road.
 *  - Queue every city with indegree 0.
 *  - Poll cities, tracking last and secondLast, and decrement indegree of each neighbour (queue it at 0).
 *  - After processing, if outdegree[secondLast] == 0 and outdegree[last] == 0 (two sinks), return -1.
 *  - Otherwise return last, the final city in topological order.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Rome must be a sink (outdegree 0) and every other city must be able to reach it; two sinks means -1.
 *  - Cycles make Kahn leave nodes unprocessed; check that all cities were processed.
 *  - Disconnected graph: some city cannot reach Rome, so -1.
 *  - Duplicate roads change degree counts.
 */
public class RoadsToRome {

    public static int findRome(int[] A, int[] B) {
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        int indegree[] = new int[A.length + 1];
        Queue<Integer> queue = new LinkedList<>();

        int outdegree[] = new int[A.length + 1];

        for (int i = 0; i < A.length; i++) {
            List<Integer> list = adjList.getOrDefault(A[i], new ArrayList<>());
            list.add(B[i]);
            adjList.put(A[i], list);
            indegree[B[i]]++;
            outdegree[A[i]]++;
        }

        for (int i = 0; i < A.length + 1; i++) {
            if (indegree[i] == 0)
                queue.add(i);
        }
        int last = -1;
        int secondLast = -1;
        while (!queue.isEmpty()) {
            int city = queue.remove();
            if (last == -1)
                last = city;
            else {
                secondLast = last;
                last = city;
            }
            for (int neighbour : adjList.getOrDefault(city, new ArrayList<>())) {
                indegree[neighbour]--;
                if (indegree[neighbour] == 0)
                    queue.add(neighbour);
            }

        }
        if (outdegree[secondLast] == 0 && outdegree[last] == 0)
            return -1;
        return last;
    }

    public static void main(String[] args) {
        findRome(new int[]{1,2,3},new int[]{0,0,0});
    }
}
