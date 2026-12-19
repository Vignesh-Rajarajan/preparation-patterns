package patterns.graphs;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

// https://leetcode.com/problems/find-closest-node-to-given-two-nodes/
/**
 * Problem: Given a functional graph edges[], find the node reachable from both node1 and node2 minimizing the max of the two distances.
 * Link: https://leetcode.com/problems/find-closest-node-to-given-two-nodes/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every candidate node c, walk from node1 following edges[] until the walk ends or repeats, recording if c is reached and the steps.
 *  - Do the same walk from node2.
 *  - If c is reachable from both, candidate cost is max of the two steps.
 *  - Pick the c with the smallest cost (smallest index on ties).
 * Time: O(n^2), Space: O(n)
 * Why not enough: re-walking from both sources for every c repeats work; two distance arrays are enough.
 *
 * Approach 2: BFS distance arrays
 * Algorithm:
 *  - Run calculateDistance(edges, node1) and calculateDistance(edges, node2); each BFS follows edges[node] and fills distance[] (-1 if unreachable).
 *  - Iterate i from 0 to edges.length-1 and skip nodes unreachable from either source.
 *  - Compute distance = max(distanceFromNode1[i], distanceFromNode2[i]).
 *  - Keep the smallest distance in minOverAllDistance and its index in resultIndex (smallest index wins ties).
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Each node has at most one outgoing edge (-1 means none), so the graph can contain cycles - use a visited check or distance == -1 guard to stop.
 *  - node1 == node2 is valid; the answer is then node1 itself with cost 0.
 *  - Return -1 when no node is reachable from both; ties go to the smallest index.
 *  - Since out-degree is at most 1, a plain loop works instead of BFS.
 */
public class ClosestDistanceNode {
    public int closestMeetingNode(int[] edges, int node1, int node2) {
        int[] distanceFromNode1 = calculateDistance(edges, node1);
        int[] distanceFromNode2 = calculateDistance(edges, node2);
        int minOverAllDistance = Integer.MAX_VALUE;
        int resultIndex = -1;
        for (int i = 0; i < edges.length; i++) {
            if (distanceFromNode1[i] != -1 && distanceFromNode2[i] != -1) {
                int distance = Math.max(distanceFromNode1[i], distanceFromNode2[i]);
                if (distance < minOverAllDistance) {
                    minOverAllDistance = distance;
                    resultIndex = i;
                }
            }
        }

        return resultIndex;
    }

    public int[] calculateDistance(int[] edges, int node1) {
        int[] distance = new int[edges.length];
        Arrays.fill(distance, -1);

        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(node1);
        distance[node1] = 0;

        // this is not a level order BFS because we are not looking to
        // calculate something at each level, the explicit for level loop is most useful
        // when you need to perform an action between levels (e.g., "find the sum of nodes at each level").
        // that would've worked too — but it’s overcomplicated for this use case.
        // Your original version is simpler, cleaner, and equally correct.
        while (!queue.isEmpty()) {
            int node = queue.poll();
            int neighbour = edges[node];
            if (neighbour == -1 || distance[neighbour] != -1) {
                continue;
            }
            queue.offer(neighbour);

            distance[neighbour] = distance[node] + 1;
        }

        return distance;

    }
}
