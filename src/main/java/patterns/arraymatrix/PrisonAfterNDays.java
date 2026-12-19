package patterns.arraymatrix;

import java.util.Arrays;
import java.util.HashSet;

/*
https://leetcode.com/problems/prison-cells-after-n-days/
 */
/**
 * https://leetcode.com/problems/prison-cells-after-n-days/
 * Problem: Cell i becomes occupied if its two neighbours are both occupied or both vacant (end cells always become 0); find the state after N days.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Loop N times.
 *  - Each day compute the next state with nextDay(cells).
 *  - Return cells after N days.
 * Time: O(N * cells), Space: O(cells)
 * Why not enough: N can be up to 10^9; states repeat so the cycle can be skipped.
 *
 * Approach 2: Simulation with Cycle Detection
 * Algorithm:
 *  - Compute next = nextDay(cells) where tmp[i] = cells[i-1] == cells[i+1] ? 1 : 0 for inner cells.
 *  - Store each new state as a string key in a HashSet and count distinct states in cycle.
 *  - When a state repeats, set hasCycle and stop; then N %= cycle.
 *  - Apply nextDay N more times on cells and return the result.
 * Time: O(min(N, 2^cells) * cells), Space: O(2^cells)
 *
 * Follow-ups / Watch out:
 *  - For 8 cells the cycle length is 14 (after the first day), so N = (N - 1) % 14 + 1 works without a set.
 *  - Pitfall: the first day is special because end cells become 0 and may not have been 0 initially, so cycle detection must start after day 1.
 *  - Use an int bitmask as the key instead of Arrays.toString for speed.
 */
class PrisonAfterNDays {
    public static int[] prisonAfterNDays(int[] cells, int N) {
        if (cells == null || cells.length == 0 || N <= 0) {
            return cells;
        }
        boolean hasCycle = false;
        int cycle = 0;
        HashSet<String> set = new HashSet<>();
        for (int i = 0; i < N; i++) {
            int[] next = nextDay(cells);
            String key = Arrays.toString(next);
            if (!set.contains(key)) { //store cell state
                set.add(key);
                cycle++;
            } else { //hit a cycle
                hasCycle = true;
                break;
            }
            cells = next;
        }
        if (hasCycle) {
            N %= cycle; // calculating the reminder day after excluding the cycle
            // let's say N=10 and we hit cycle at 3, we need 10%3=1 remaining calculation
            // to be done
            for (int i = 0; i < N; i++) {
                cells = nextDay(cells);
            }
        }
        return cells;
    }

    private static int[] nextDay(int[] cells) {
        int[] tmp = new int[cells.length];
        for (int i = 1; i < cells.length - 1; i++) {
            tmp[i] = cells[i - 1] == cells[i + 1] ? 1 : 0;
        }
        return tmp;
    }

    public static void main(String[] args) {
        int[] cells = {0, 1, 0, 1, 1, 0, 0, 1};
        int N = 7;
        System.out.println(Arrays.toString(prisonAfterNDays(cells, N)));
    }
}