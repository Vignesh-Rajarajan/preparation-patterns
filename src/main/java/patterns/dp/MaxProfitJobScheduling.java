package patterns.dp;

import java.util.Arrays;
import java.util.Comparator;
import java.util.TreeMap;

/**
 * tricky interval
 * https://leetcode.com/problems/maximum-profit-in-job-scheduling
 *
 * https://www.youtube.com/watch?v=ZOP43iB_E_8&ab_channel=CodingDecoded
 *
 * So the goal is to find the profit up until the current start time and add the current profit to it,
 * so we use the TreeMap to store the endTime and profit, if we pass the current startTime and find the floorKey
 * from the map we will get the profit before the start of current startTime
 */
/**
 * Problem: Maximum profit from non-overlapping jobs given startTime, endTime and profit.
 * https://leetcode.com/problems/maximum-profit-in-job-scheduling
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Sort jobs by start time and recursively decide for each job: take it or skip it.
 *  - If taken, jump to the next job whose start >= this job's end and add its profit.
 *  - If skipped, move to the next job.
 *  - Return the max of the two choices.
 * Time: O(2^n), Space: O(n)
 * Why not enough: overlapping suffixes are recomputed; memoising on the job index plus a binary search for the next compatible job gives O(n log n).
 *
 * Method: jobScheduling()   (Greedy sort + TreeMap DP)
 * Algorithm:
 *  - Sort intervals by endTime.
 *  - treeMap stores endTime -> best profit achievable up to that end time.
 *  - For each interval, key = treeMap.floorKey(startTime) gives the latest compatible job.
 *  - result = max(result, interval.profit + treeMap.get(key)); then treeMap.put(endTime, result).
 * Time: O(n log n), Space: O(n)
 *
 * Method: jobSchedulingEff()   (Tabulation)
 * Algorithm:
 *  - Sort jobs by endTime; dp[i] = max profit using jobs[0..i].
 *  - Base: dp[0] = jobs[0].profit.
 *  - Transition: scan j from i-1 down to find the latest jobs[j].endTime <= jobs[i].startTime, dp[i] = max(jobs[i].profit + dp[j], dp[i-1]).
 *  - Answer: dp[n-1].
 * Time: O(n^2) (O(n log n) with the binary search in search()), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Follow-up: return the chosen set of jobs by tracking which jobs were taken in dp.
 *  - Use binary search (the search() helper) instead of the linear scan back to find the last compatible job to get O(n log n) in jobSchedulingEff.
 *  - Pitfall: a job may start exactly when another ends (endTime <= startTime is compatible); the TreeMap floorKey handles this inclusively.
 *  - Edge cases: a single job, and the TreeMap version initialises result with MIN_VALUE so ensure at least one job exists.
 */
public class MaxProfitJobScheduling {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        Interval[] intervals = new Interval[profit.length];

        for (int i = 0; i < profit.length; i++) {
            intervals[i] = new Interval(startTime[i], endTime[i], profit[i]);
        }
        // sort by endTime greedily
        Arrays.sort(intervals, Comparator.comparingInt(a -> a.endTime));
        TreeMap<Integer, Integer> treeMap = new TreeMap<>();
        int result = Integer.MIN_VALUE;

        for (Interval interval : intervals) {
            Integer key = treeMap.floorKey(interval.startTime); // returns endTime which is just before the curr start
            result = Math.max(result, interval.profit + (key == null ? 0 : treeMap.get(key)));
            treeMap.put(interval.endTime, result);
        }

        return result;
    }

    /**
     * Thushar roy's approach
     */
    public int jobSchedulingEff(int[] st, int[] et, int[] profit) {
        int n = profit.length;
        Interval[] jobs = new Interval[n];
        for (int i = 0; i < n; i++)
            jobs[i] = new Interval(st[i], et[i], profit[i]);
        Arrays.sort(jobs, Comparator.comparingInt(a -> a.endTime));

        int[] dp = new int[n];
        dp[0] = jobs[0].profit;
        for (int i = 1; i < n; i++) {
            dp[i] = jobs[i].profit;
            // we can further optimise the second for loop with binary search since the arr is sorted
            for (int j = i - 1; j >= 0; j--) {
                if (jobs[j].endTime <= jobs[i].startTime) {
                    dp[i] = Math.max(dp[i], jobs[i].profit + dp[j]);
                    break;
                }
            }
            dp[i] = Math.max(dp[i], dp[i - 1]);
        }
        /**
         *  for (int i = 1; i < n; i++) {
         *    int profit = jobs[i].profit;
         *    int l = search(jobs, i);
         *    if (l != -1)
         *       profit += dp[l];
         *    // Store maximum of including and excluding
         *      dp[i] = Math.max(profit, dp[i-1]);
         * }
         */
        return dp[n - 1];
    }

    // binary search code
    private int search(Interval[] jobs, int index) {
        int start = 0, end = index - 1;
        while (start <= end) {
            int mid = (start + end) / 2;
            if (jobs[mid].endTime <= jobs[index].startTime) {
                if (jobs[mid + 1].endTime <= jobs[index].startTime)
                    start = mid + 1;
                else
                    return mid;
            } else
                end = mid - 1;
        }
        return -1;
    }


    private static class Interval {
        int startTime;
        int endTime;
        int profit;

        public Interval(int startTime, int endTime, int profit) {
            this.startTime = startTime;
            this.endTime = endTime;
            this.profit = profit;
        }

        @Override
        public String toString() {
            return "Interval{" +
                    "startTime=" + startTime +
                    ", endTime=" + endTime +
                    ", profit=" + profit +
                    '}';
        }

    }
}
