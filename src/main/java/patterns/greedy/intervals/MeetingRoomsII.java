package patterns.greedy.intervals;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * https://www.lintcode.com/problem/meeting-rooms-ii/
 */

/**
 * https://www.lintcode.com/problem/meeting-rooms-ii/
 * Problem: Find the minimum number of meeting rooms required for the given intervals.
 *
 * Method: minMeetingRooms()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Find the maximum number of meetings overlapping at any time by checking every meeting start.
 *  - For each start time, count meetings with start <= t < end.
 *  - Return the largest count.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; heap or sweep gives O(n log n).
 *
 * Approach 2: Sort + Min Heap
 * Algorithm:
 *  - Sort intervals by start time.
 *  - Keep a min-heap queue of end times; push the first meeting's end.
 *  - For each next interval, poll the earliest end if queue.peek() <= intervals[i][0] (room reused).
 *  - Push intervals[i][1]; the answer is queue.size().
 * Time: O(n log n), Space: O(n)
 *
 * Method: employeeFreeTime()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Compute all gaps by testing every pair of time points between employees.
 *  - For each candidate gap check it is not covered by any interval.
 *  - Collect maximal gaps.
 * Time: O(n^2), Space: O(n)
 * Why not enough: quadratic; merging sorted intervals finds gaps in one pass.
 *
 * Approach 2: Min Heap Merge
 * Algorithm:
 *  - Add every Interval of all employees to a min-heap que ordered by start.
 *  - Poll intervals in start order, tracking the largest end seen in max.
 *  - If top.start > max (and max is set), add the gap Interval(max, top.start) to rt.
 *  - Update max = max(max, top.end).
 * Time: O(n log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Alternative without a heap: sort starts and ends separately and use two pointers (sweep).
 *  - Back-to-back meetings (end == start) do not need a second room.
 *  - Edge cases: empty input, all meetings identical, one meeting covering all others.
 *  - Employee free time: ignore gaps before the earliest start and after the latest end.
 */
public class MeetingRoomsII {
    // [(0,30),(5,10),(15,20)]

    // without using priority queue these cases will fail
    // [[1,5],[8,9],[8,9]]
    // [[9,10],[4,9],[4,17]]
    public int minMeetingRooms(int[][] intervals) {

        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        // Use a min heap to track the minimum end time of merged intervals
        // this will take care of multiple same start time
        PriorityQueue<Integer> queue = new PriorityQueue<>();

        int end = intervals[0][1];
        queue.offer(end);
        for (int i = 1; i < intervals.length; i++) {
            if (queue.peek() <= intervals[i][0]) {
                queue.poll();
            }
            queue.offer(intervals[i][1]);
        }

        return queue.size();

    }

    // Input: schedule = [[[1,2],[5,6]],[[1,3]],[[4,10]]]
    // Output: [[3,4]]

    public List<Interval> employeeFreeTime(List<List<Interval>> schedule) {
        PriorityQueue<Interval> que = new PriorityQueue<>(Comparator.comparingInt(a -> a.start));

        for (List<Interval> list : schedule) {
            for (Interval i : list) {
                que.add(i);
            }
        }

        List<Interval> rt = new ArrayList<>();
        int max = -1;
        while (!que.isEmpty()) {
            Interval top = que.poll();
            if (max != -1 && top.start > max) {
                rt.add(new Interval(max, top.start));
            }
            max = Math.max(max, top.end);
        }

        return rt;
    }

    class Interval {

        public int buy, sell;
        int start; // for meeting problem
        int end;

        public Interval(int buy, int sell) {
            this.buy = buy;
            this.sell = sell;
        }

        public Interval() {

        }
    }

}
