package patterns.graphs.topologicalsort;

import java.util.*;

//https://leetcode.com/problems/parallel-courses
/**
 * https://leetcode.com/problems/parallel-courses
 * Problem: Find the minimum number of semesters (or total time) needed to finish all courses given prerequisites.
 *
 * Method: calculateMinimumSemesters()
 *   Brute force idea: Repeatedly scan all courses each semester and take those whose prerequisites are done, until all are taken or nothing changes.
 *   Brute force: Time: O(V * (V + E)), Space: O(V)
 * Approach 1: Topological Sort (Kahn's BFS by levels)
 * Algorithm:
 *  - Build courseGraph and inDegree (convert courses to 0-indexed).
 *  - Offer all courses with inDegree 0 to the queue.
 *  - Each level of the queue is one semester; poll coursesInCurrentSemester courses, decrement totalCourses and reduce inDegree of nextCourse.
 *  - Return semesters if totalCourses == 0, else -1 (cycle).
 * Time: O(V + E), Space: O(V + E)
 *
 * Method: calculateMinimumTime()
 *   Brute force idea: DFS from every course summing course times along every prerequisite chain and taking the maximum.
 *   Brute force: Time: exponential without memoisation, Space: O(V)
 * Approach 2: Topological Sort with earliest completion time (critical path)
 * Algorithm:
 *  - Build the graph; start with courses of inDegree 0 using earliestCompletionTime[i] = courseTimes[i].
 *  - Poll currentCourse and for each nextCourse set earliestCompletionTime[nextCourse] = max(itself, earliestCompletionTime[currentCourse] + courseTimes[nextCourse]).
 *  - Update totalTime with the max and enqueue nextCourse when --inDegree reaches 0.
 *  - Return totalTime.
 * Time: O(V + E), Space: O(V + E)
 *
 * Follow-ups / Watch out:
 *  - Return -1 when a cycle prevents finishing all courses.
 *  - Semesters equals the longest chain of prerequisites in the DAG.
 *  - Courses are 1-indexed in the input (hence the conversion).
 *  - With a max-courses-per-semester limit (Parallel Courses II) the greedy by level breaks - it needs bitmask DP.
 */
public class MinimumSemester {
    public int calculateMinimumSemesters(int totalCourses, int[][] prerequisites) {
        // Build adjacency list and in-degree array
        List<Integer>[] courseGraph = new List[totalCourses];
        Arrays.setAll(courseGraph, k -> new ArrayList<>());
        int[] inDegree = new int[totalCourses];

        for (int[] prerequisite : prerequisites) {
            int course = prerequisite[0] - 1;
            int dependentCourse = prerequisite[1] - 1;
            courseGraph[course].add(dependentCourse);
            inDegree[dependentCourse]++;
        }

        // Initialize queue with courses having no prerequisites
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < totalCourses; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        int semesters = 0;
        while (!queue.isEmpty()) {
            semesters++;
            int coursesInCurrentSemester = queue.size();
            for (int i = 0; i < coursesInCurrentSemester; i++) {
                int currentCourse = queue.poll();
                totalCourses--;

                for (int nextCourse : courseGraph[currentCourse]) {
                    if (--inDegree[nextCourse] == 0) {
                        queue.offer(nextCourse);
                    }
                }
            }
        }

        // If there are still courses left, return -1 (cycle detected)
        return totalCourses == 0 ? semesters : -1;
    }

    public int calculateMinimumTime(int totalCourses, int[][] prerequisites, int[] courseTimes) {
        // Build adjacency list and in-degree array
        List<Integer>[] courseGraph = new List[totalCourses];
        Arrays.setAll(courseGraph, k -> new ArrayList<>());
        int[] inDegree = new int[totalCourses];

        for (int[] prerequisite : prerequisites) {
            int course = prerequisite[0] - 1;
            int dependentCourse = prerequisite[1] - 1;
            courseGraph[course].add(dependentCourse);
            inDegree[dependentCourse]++;
        }

        // Initialize queue with courses having no prerequisites
        Deque<Integer> queue = new ArrayDeque<>();
        int[] earliestCompletionTime = new int[totalCourses];
        int totalTime = 0;

        for (int i = 0; i < totalCourses; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
                earliestCompletionTime[i] = courseTimes[i];
                totalTime = Math.max(totalTime, courseTimes[i]);
            }
        }

        while (!queue.isEmpty()) {
            int currentCourse = queue.poll();

            for (int nextCourse : courseGraph[currentCourse]) {
                earliestCompletionTime[nextCourse] = Math.max(
                        earliestCompletionTime[nextCourse],
                        earliestCompletionTime[currentCourse] + courseTimes[nextCourse]
                );
                totalTime = Math.max(totalTime, earliestCompletionTime[nextCourse]);

                if (--inDegree[nextCourse] == 0) {
                    queue.offer(nextCourse);
                }
            }
        }

        return totalTime;
    }

}
