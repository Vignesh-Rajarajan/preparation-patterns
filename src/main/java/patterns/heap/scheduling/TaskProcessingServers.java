package patterns.heap.scheduling;

import java.util.PriorityQueue;

//https://leetcode.com/problems/process-tasks-using-servers/
/**
 * https://leetcode.com/problems/process-tasks-using-servers/
 * Problem: Assign each task to a server (smallest weight, then index) and return the server index per task.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each task i set time = max(time, i).
 *  - Scan all servers for the free ones (freeTime <= time) and choose the smallest weight, then smallest index.
 *  - If none is free, advance time to the earliest freeTime among servers.
 *  - Assign the task and set that server's freeTime = time + tasks[i].
 * Time: O(m * n) (m tasks, n servers), Space: O(n)
 * Why not enough: scans every server per task; two heaps make each assignment O(log n).
 *
 * Approach 2: Two Min-Heaps (available + busy)
 * Algorithm:
 *  - Keep available ordered by {weight, index} and busy ordered by readyTime.
 *  - For task i, set time = max(time, i).
 *  - Move all servers in busy with readyTime <= time back to available.
 *  - If available is empty, jump time to busy.peek()[0] and release finished servers.
 *  - Poll a server from available, set res[i] = server[1], and push it to busy with time + tasks[i].
 * Time: O((n + m) log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Task i becomes available at second i, which is why time = max(time, i).
 *  - When all servers are busy, jump time to the earliest finish instead of ticking second by second.
 *  - Ties: smallest weight first, then smallest index; the available heap comparator must encode both.
 *  - Large inputs may need long for time; the approach also works online as tasks arrive.
 */
public class TaskProcessingServers {
    public int[] assignTasks(int[] servers, int[] tasks) {
        // Available: {weight, index}
        PriorityQueue<int[]> available = new PriorityQueue<>(
                (a, b) -> a[0] == b[0] ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0]));

        // Busy: {readyTime, weight, index}
        PriorityQueue<int[]> busy = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        for (int i = 0; i < servers.length; i++) {
            available.offer(new int[]{servers[i], i});
        }

        int[] res = new int[tasks.length];
        int time = 0;
        for (int i = 0; i < tasks.length; i++) {
            // The current task i arrives at time 'i'.
            // Time cannot be earlier than the task arrival.
            time = Math.max(time, i);

            // 1. Move ALL finished servers to available pool
            while (!busy.isEmpty() && busy.peek()[0] <= time) {
                int[] s = busy.poll();
                available.offer(new int[]{s[1], s[2]});
            }

            // 2. If no servers available, jump time to the next available server
            //We look at the "Busy" PriorityQueue.
            //The person at the peek() is the server who will finish soonest.
            //We jump our global time exactly to that moment.
            if (available.isEmpty()) {
                time = busy.peek()[0];
                //The while loop immediately following it: Now that we've jumped to the future,
                // we need to "check out" that server (and anyone else who finished at that same exact time) and
                // put them back into the available pool.
                while (!busy.isEmpty() && busy.peek()[0] <= time) {
                    int[] s = busy.poll();
                    available.offer(new int[]{s[1], s[2]});
                }
            }

            // 3. Assign the task
            int[] server = available.poll();
            res[i] = server[1];
            busy.offer(new int[]{time + tasks[i], server[0], server[1]});
        }

        return res;

    }
}
