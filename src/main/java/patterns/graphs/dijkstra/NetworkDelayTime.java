package patterns.graphs.dijkstra;

import java.util.*;

//https://leetcode.com/problems/network-delay-time/
/**
 * https://leetcode.com/problems/network-delay-time/
 * Problem: Find the time for a signal sent from node K to reach all N nodes, or -1 if impossible.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Run a DFS from K over all simple paths, recording the arrival time at each node.
 *  - Keep the minimum arrival time per node over all paths.
 *  - The answer is the maximum of those minima, or -1 if a node is unreached.
 * Time: exponential, Space: O(N)
 * Why not enough: simple-path enumeration is wasteful; Dijkstra finalises each node once.
 *
 * Approach 2: Dijkstra (networkDelayTime)
 * Algorithm:
 *  - Build adj of {node, time} and set signalReceivedAt[] to MAX_VALUE with signalReceivedAt[K] = 0.
 *  - Offer {0, K} into a min-heap on distance.
 *  - Remove cur, skip if currNodeTime > signalReceivedAt[currNode], and relax each neighbour.
 *  - Return the maximum of signalReceivedAt[1..N], or -1 if it is MAX_VALUE.
 * Time: O(E log V), Space: O(V + E)
 *
 * Approach 3: Bellman-Ford (networkDelayTime_BF)
 * Algorithm:
 *  - Initialise disTo[] to infinity with disTo[K - 1] = 0.
 *  - Repeat N - 1 times: for each edge {u, v, w} set disTo[v] = min(disTo[v], disTo[u] + w).
 *  - Take the maximum of disTo; return -1 if it is infinity.
 * Time: O(V * E), Space: O(V)
 *
 * Follow-ups / Watch out:
 *  - Directed graph: edges are one-way.
 *  - Nodes are 1-indexed in this problem.
 *  - If any node is unreachable return -1.
 *  - Negative weights are not allowed here; with them use Bellman-Ford.
 *  - Answer is max over shortest distances (time to reach the farthest node), not the sum.
 */
public class NetworkDelayTime {

    //The visited array is used to ensure we don't process a node more than once,
    // as once we've found the shortest path to a node, we don't need to consider it again.
    public int networkDelayTime(int[][] times, int N, int K) {
        Map<Integer, List<int[]>> adj = new HashMap<>();
        for (int[] time : times) {
            adj.computeIfAbsent(time[0], x -> new ArrayList<>()).add(new int[]{time[1], time[2]});
        }

        int[] signalReceivedAt = new int[N + 1];
        Arrays.fill(signalReceivedAt, Integer.MAX_VALUE);
        //distance, node into pq
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

        pq.add(new int[]{0, K});

        signalReceivedAt[K] = 0;
        while (!pq.isEmpty()) {
            int[] cur = pq.remove();

            int currNode = cur[1];
            int currNodeTime = cur[0];
            if (currNodeTime > signalReceivedAt[currNode]) {
                continue;
            }
            for (int[] next : adj.getOrDefault(currNode, new ArrayList<>())) {
                int neighborNode = next[0];
                int time = next[1];
                if (signalReceivedAt[neighborNode] > currNodeTime + time) {
                    signalReceivedAt[neighborNode] = currNodeTime + time;
                    pq.add(new int[]{signalReceivedAt[neighborNode], neighborNode});
                }
            }
        }
        int answer = Integer.MIN_VALUE;
        for (int i = 1; i <= N; i++) {
            answer = Math.max(answer, signalReceivedAt[i]);
        }

        // INT_MAX signifies atleat one node is unreachable
        return answer == Integer.MAX_VALUE ? -1 : answer;
    }

    public int networkDelayTime_BF(int[][] times, int N, int K) {
        double[] disTo = new double[N + 1];
        Arrays.fill(disTo, Double.POSITIVE_INFINITY);
        disTo[K - 1] = 0;
        for (int i = 1; i < N; i++) {
            for (int[] edge : times) {
                int u = edge[0] - 1, v = edge[1] - 1, w = edge[2];
                disTo[v] = Math.min(disTo[v], disTo[u] + w);
            }
        }
        double res = Double.MIN_VALUE;
        for (double i : disTo) {
            res = Math.max(i, res);
        }
        return res == Double.POSITIVE_INFINITY ? -1 : (int) res;
    }

}

