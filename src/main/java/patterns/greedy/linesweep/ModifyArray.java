package patterns.greedy.linesweep;

/**
 * https://leetcode.com/problems/range-addition/
 * https://leetcode.com/problems/corporate-flight-bookings/
 *
 * e.g. n =5 , [1,3,2] [2,4,3] [0,2,-2]
 *
 * idx:        0       1       2       3       4
 * nbr:        1       2       3       4       5
 * --------------------------------------------------------
 * [1,3,2]            +2                      -2
 * [2,4,3]                     +3                      -3
 * [0,2,-2]   -2                      +2
 * --------------------------------------------------------
 * Sum:       -2       2        3      2      -2
 * PrefixSum: -2       0        3      5       3
 */
/**
 * https://leetcode.com/problems/range-addition/
 * Problem: Apply many range updates [start, end, val] to a zero array of given length and return the result.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Start with an array of zeros.
 *  - For each update loop from start to end and add val to every cell.
 *  - Return the array.
 * Time: O(n * k), Space: O(1) extra
 * Why not enough: long ranges are re-walked per update; a difference array makes each update O(1).
 *
 * Approach 2: Difference Array (Line Sweep)
 * Algorithm:
 *  - Create result[length] filled with zeros.
 *  - For each update, add val at result[start].
 *  - Subtract val at result[end + 1] if end < length - 1.
 *  - Take a prefix sum: result[i] += result[i - 1] for i from 1 to length - 1.
 * Time: O(n + k), Space: O(1) extra
 *
 * Follow-ups / Watch out:
 *  - Difference array: update only the boundaries and prefix-sum once at the end.
 *  - Check the end + 1 < length guard to avoid out-of-bounds.
 *  - Edge cases: updates covering the whole array, negative values, overlapping updates.
 *  - If queries were interleaved with updates, a Fenwick tree would be needed.
 */
public class ModifyArray {

    public int[] getModifiedArray(int length, int[][] updates) {

        int[] result = new int[length];

        for (int[] update : updates) {
            int val = update[2];
            int start = update[0];
            int end = update[1];

            result[start] += val;
            if (end < length - 1) {
                result[end + 1] -= val;
            }
        }


        for (int i = 1; i < length; i++) {
            result[i] += result[i - 1];
        }
        return result;
    }
}
