package patterns.heap.scheduling;

import java.util.*;

//https://leetcode.com/problems/parallel-courses-iii
/**
 * https://leetcode.com/problems/parallel-courses-iii
 * Problem: Given prerequisite relations and course durations, find the minimum months to finish all courses (parallel allowed).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Define finish(c) = time[c] + max(finish(p)) over all prerequisites p of c.
 *  - Compute finish recursively with DFS for every course without caching results.
 *  - Answer is the maximum finish(c) over all courses.
 * Time: O(2^n) worst case (repeated subpaths), Space: O(n)
 * Why not enough: recomputes shared prerequisites; Kahn's BFS or DFS + memo visits each edge once.
 *
 * Approach 2: Topological Sort (Kahn's BFS)
 * Algorithm:
 *  - Build adjacency list adj and indegree[] from relations.
 *  - Start maxTime[] as time[] and enqueue every course with indegree 0.
 *  - Poll node; for each nei update maxTime[nei] = max(maxTime[nei], maxTime[node] + time[nei]).
 *  - Decrement indegree[nei] and enqueue nei when it reaches 0.
 *  - Return the maximum value in maxTime.
 * Time: O(n + E), Space: O(n + E)
 *
 * Follow-ups / Watch out:
 *  - The relations must form a DAG; if a cycle exists Kahn's queue stops early, so compare processed count with n.
 *  - Relations are 1-indexed in the input and 0-indexed internally (the code subtracts 1).
 *  - DFS with memoisation gives the same O(n + E) result; with limited workers you need a heap of ready courses.
 *  - Courses with no prerequisites all start at month 0; answer is the max over all maxTime, not just the last node.
 */
public class CourseScheduleIII {
    public int minimumTime(int n, int[][] relations, int[] time) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] indegree = new int[n];
        int[] maxTime = Arrays.copyOf(time, n);
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] rel : relations) {
            int src = rel[0] - 1;
            int dst = rel[1] - 1;
            adj.get(src).add(dst);
            indegree[dst] += 1;
        }

        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        while (!queue.isEmpty()) {
            int node = queue.poll();
            for (int nei : adj.get(node)) {
                maxTime[nei] = Math.max(maxTime[nei], maxTime[node] + time[nei]);
                if (--indegree[nei] == 0) {
                    queue.add(nei);
                }
            }
        }

        return Arrays.stream(maxTime).max().getAsInt();
    }
}
