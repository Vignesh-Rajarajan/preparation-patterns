package patterns.graphs;

import java.util.*;

// tricky bfs with state tracking

//https://leetcode.com/problems/second-minimum-time-to-reach-destination/
//https://youtu.be/2F7gwxfy1CU
/**
 * Problem: Find the second minimum time to travel from node 1 to node n, with traffic lights that switch every change minutes and each edge taking time.
 * Link: https://leetcode.com/problems/second-minimum-time-to-reach-destination/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate all paths from node 1 to n (DFS), computing travel time with the traffic signal waits.
 *  - Collect all distinct arrival times.
 *  - Return the second smallest.
 * Time: exponential, Space: O(n)
 * Why not enough: paths repeat; BFS storing the first and second distinct distances per node is linear.
 *
 * Approach 2: Level-order BFS with two visit times per node
 * Algorithm:
 *  - Build an undirected adjacency map adj from edges.
 *  - Keep dist1[] and dist2[] (first and second distinct arrival time per node) with queue starting at node 1.
 *  - For each level, poll nodes; on reaching n, set res = curTime the first time and return curTime the second time.
 *  - For each neighbor: if dist1 is unset, set it to curTime; else if dist2 is unset and dist1 != curTime, set dist2; enqueue in both cases.
 *  - After each level, if (curTime / change) % 2 == 1 wait until green, then add time to curTime.
 * Time: O(n + E), Space: O(n + E)
 *
 * Follow-ups / Watch out:
 *  - Every edge costs the same time, so only path length (edges) matters; the second smallest time is derived from the second distinct edge count.
 *  - The graph can be walked back and forth, so a node can be revisited once for the second answer.
 *  - Signal waits: if floor(time / change) is odd the light is red, wait until the next multiple of change.
 *  - Strictly larger: the second minimum must be greater than the minimum, hence the dist1 != curTime check.
 */
public class SecondMinimumTime {
    public int secondMinimum(int n, int[][] edges, int time, int change) {
        // 1. Build Adjacency List
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int[] edge : edges) {
            adj.computeIfAbsent(edge[0], k -> new ArrayList<>()).add(edge[1]);
            adj.computeIfAbsent(edge[1], k -> new ArrayList<>()).add(edge[0]);
        }

        // 2. Setup BFS state
        // We use simple Integers in the queue because time is tracked globally per level
        Queue<Integer> q = new LinkedList<>();
        q.offer(1);

        int curTime = 0;
        int res = -1; // Acts as the flag for the first time we reach 'n'

        // Visited arrays to track visit times (similar to visit_times in Python)
        // dist1 represents len(visit_times) == 0 logic
        // dist2 represents len(visit_times) == 1 logic
        int[] dist1 = new int[n + 1];
        int[] dist2 = new int[n + 1];
        Arrays.fill(dist1, -1);
        Arrays.fill(dist2, -1);

        // We mark node 1 as visited at time 0
        dist1[1] = 0;

        // 3. Level-by-Level BFS
        while (!q.isEmpty()) {
            // Only process the nodes currently in the queue (current level)
            int size = q.size();

            for (int i = 0; i < size; i++) {
                int node = q.poll();

                // Check if we reached the target
                if (node == n) {
                    if (res != -1) {
                        // If res is set, we found it before, so this is the second time
                        return curTime;
                    }
                    // First time reaching target
                    res = curTime;
                }

                // Process neighbors
                if (adj.containsKey(node)) {
                    for (int neighbor : adj.get(node)) {
                        // Logic mirroring: if len(nei_times) == 0
                        if (dist1[neighbor] == -1) {
                            dist1[neighbor] = curTime;
                            q.offer(neighbor);
                        }
                        // Logic mirroring: or (len == 1 and nei_time[0] != cur_time)
                        else if (dist2[neighbor] == -1 && dist1[neighbor] != curTime) {
                            dist2[neighbor] = curTime;
                            q.offer(neighbor);
                        }
                    }
                }
            }

            // 4. Update Time (Traffic Light Logic)
            // This happens once per level, exactly like the Python screenshot
            if ((curTime / change) % 2 == 1) {
                // If red, wait until it turns green
                curTime += change - (curTime % change);
            }
            curTime += time;
        }
        return 0;
    }
}
