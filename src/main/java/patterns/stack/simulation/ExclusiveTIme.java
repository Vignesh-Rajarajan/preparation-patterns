package patterns.stack.simulation;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/**
 * tricky revise TODO
 * https://leetcode.com/problems/exclusive-time-of-functions/
 */
/**
 * https://leetcode.com/problems/exclusive-time-of-functions/
 *
 * Problem: Compute exclusive running time of each function from start/end logs.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Keep a stack of currently running function ids.
 *  - Simulate each timestamp from 0 to the last log.
 *  - Add one unit to the id on top of the stack at each timestamp.
 *  - Update the stack on each start or end event.
 * Time: O(total time), Space: O(n)
 * Why not enough: Timestamps can be huge; processing only log events is O(n).
 *
 * Approach 2: Stack of Log entries
 * Algorithm:
 *  - Parse each log into id, isStart, time.
 *  - On start, push the log on the stack.
 *  - On end, pop top; result[top.id] += (log.time - top.time + 1 - top.subDuration).
 *  - If the stack is not empty, add the whole duration (log.time - top.time + 1) to stack.peek().subDuration.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - End timestamps are inclusive, hence the +1.
 *  - The same function id can appear recursively in the stack.
 *  - Subtract time spent in child calls.
 *  - Logs are assumed to be ordered by timestamp.
 */
public class ExclusiveTIme {

    public int[] exclusiveTime(int n, List<String> logs) {
        Deque<Log> stack = new ArrayDeque<>();
        int[] result = new int[n];
        for (String content : logs) {
            Log log = new Log(content);
            if (log.isStart) {
                stack.push(log);
            } else {
                Log top = stack.pop();
                result[top.id] += (log.time - top.time + 1 - top.subDuration);
                if (!stack.isEmpty()) {
                    stack.peek().subDuration += (log.time - top.time + 1);
                }
            }
        }

        return result;
    }

    public static class Log {
        public int id;
        public boolean isStart;
        public int time;
        public int subDuration;

        public Log(String content) {
            String[] strs = content.split(":");
            id = Integer.parseInt(strs[0]);
            isStart = strs[1].equals("start");
            time = Integer.parseInt(strs[2]);
            subDuration = 0;
        }
    }
}
