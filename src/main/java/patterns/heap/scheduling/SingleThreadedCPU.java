package patterns.heap.scheduling;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

//https://leetcode.com/problems/single-threaded-cpu/
/**
 * https://leetcode.com/problems/single-threaded-cpu/
 * Problem: Return the order a single-threaded CPU processes tasks (shortest processing time first, ties by index).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Simulate the clock with currentTime.
 *  - At each step scan all unprocessed tasks with enqueueTime <= currentTime and pick the smallest processingTime (ties by index).
 *  - If none is available jump currentTime to the earliest enqueueTime of the remaining tasks.
 *  - Run the chosen task, advance the clock and record its index.
 * Time: O(n^2), Space: O(n)
 * Why not enough: rescans all tasks at every step; sort + min-heap makes each step O(log n).
 *
 * Approach 2: Sort + Min-Heap (Shortest Job First)
 * Algorithm:
 *  - Wrap tasksData into Task records and sort allTasks by enqueueTime.
 *  - Keep availableTasks as a min-heap ordered by processingTime, then id.
 *  - If availableTasks is empty, jump currentTime to allTasks[taskIdx].enqueueTime.
 *  - Offer all tasks with enqueueTime <= currentTime.
 *  - Poll nextTask, add its processingTime to currentTime and record its id in result.
 * Time: O(n log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Keep the original index (id) before sorting by enqueueTime, since the answer is in original indices.
 *  - Use long for currentTime; the sum of processing times can exceed int.
 *  - The CPU may sit idle: the time jump only happens when no task is available.
 *  - Non-preemptive here; the preemptive variant (shortest remaining time first) needs re-insertion on arrival.
 */
public class SingleThreadedCPU {
    // A simple helper to keep task data organized
    private record Task(int id, int enqueueTime, int processingTime) {
    }

    public int[] getOrder(int[][] tasksData) {
        int n = tasksData.length;
        Task[] allTasks = new Task[n];

        for (int i = 0; i < n; i++) {
            allTasks[i] = new Task(i, tasksData[i][0], tasksData[i][1]);
        }

        // 1. Sort tasks by arrival (enqueue) time
        Arrays.sort(allTasks, Comparator.comparingInt(t -> t.enqueueTime));

        // 2. PQ stores "available" tasks: prioritize processing time, then original index
        PriorityQueue<Task> availableTasks = new PriorityQueue<>((a, b) ->
                a.processingTime == b.processingTime ? a.id - b.id : a.processingTime - b.processingTime
        );

        int[] result = new int[n];
        int resultIdx = 0;
        int taskIdx = 0;
        long currentTime = 0;

        while (resultIdx < n) {
            // A. If no tasks are available to run, jump time to the next task's arrival
            // this is not a while loop because we only want to jump time once to the next task's arrival, not multiple times
            if (availableTasks.isEmpty() && currentTime < allTasks[taskIdx].enqueueTime) {
                currentTime = allTasks[taskIdx].enqueueTime;
            }

            // B. Add all tasks that have arrived by the current time to the pool
            while (taskIdx < n && allTasks[taskIdx].enqueueTime <= currentTime) {
                availableTasks.offer(allTasks[taskIdx]);
                taskIdx++;
            }

            // C. Process the best task in the pool (Shortest Job First)
            Task nextTask = availableTasks.poll();
            currentTime += nextTask.processingTime;
            result[resultIdx++] = nextTask.id;
        }

        return result;
    }
}
