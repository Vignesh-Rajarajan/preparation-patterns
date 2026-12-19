package patterns.dp;

/**
 * http://www.geeksforgeeks.org/dynamic-programming-set-11-egg-dropping-puzzle/
 * <p>
 * https://www.youtube.com/watch?v=3hcaVyX00_4&t=258s
 */
/**
 * Problem: Minimum number of trials needed in the worst case to find the critical floor with given eggs and floors.
 * http://www.geeksforgeeks.org/dynamic-programming-set-11-egg-dropping-puzzle/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recursively try dropping from every floor k in 1..f with e eggs.
 *  - If the egg breaks, continue with e-1 eggs and k-1 floors below; if it survives, continue with e eggs and f-k floors above.
 *  - Worst case for floor k is 1 + max(break, survive); pick the floor with the minimum worst case.
 *  - Base: 0 or 1 floors need 0 or 1 trials, 1 egg needs f trials.
 * Time: O(f * 2^f) roughly (exponential), Space: O(f) recursion stack
 * Why not enough: the (eggs, floors) subproblems overlap heavily.
 *
 * Method: calculate()   (Tabulation)
 * Algorithm:
 *  - State: T[e][f] = min trials with e eggs and f floors.
 *  - Base: T[1][i] = i (one egg must try floor by floor).
 *  - Transition: for each drop floor k in 1..f, T[e][f] = min(1 + max(T[e-1][k-1] (breaks), T[e][f-k] (survives))).
 *  - Answer: T[eggs][floors].
 * Time: O(eggs * floors^2), Space: O(eggs * floors)
 *
 * Method: superEggDrop()   (Moves-based DP)
 * Algorithm:
 *  - State: dp[m][k] = max floors that can be checked with m moves and k eggs.
 *  - Base: dp[0][k] = 0.
 *  - Transition: dp[m][k] = dp[m-1][k-1] + dp[m-1][k] + 1 (egg breaks + egg survives + current floor).
 *  - Answer: smallest m such that dp[m][K] >= N.
 * Time: O(K * N), Space: O(K * N)
 *
 * Follow-ups / Watch out:
 *  - The O(K * N^2) DP can be improved to O(K * N log N) with binary search on the drop floor, or O(K * N) with the moves-based dp (superEggDrop).
 *  - Do not confuse trials with the critical floor: the answer is the worst-case number of drops, not the floor index.
 *  - Follow-up: return the strategy (which floor to drop first) by remembering the best k per state.
 *  - Edge cases: 1 egg (linear scan = floors), 0 floors, and eggs > log2(floors) where it reduces to binary search. calculate() also prints a lot of debug output.
 */
public class EggDropping {
  // calculate minimum tries to try to find the floor which breaks the egg
    public int calculate(int eggs, int floors) {

        int[][] T = new int[eggs + 1][floors + 1];
        int c = 0;
        // We need one trial for one floor
        for (int i = 0; i <= floors; i++) {
            T[1][i] = i;
        }

        for (int e = 2; e <= eggs; e++) {
            for (int f = 1; f <= floors; f++) {
                T[e][f] = Integer.MAX_VALUE;
                for (int k = 1; k <= f; k++) { // for loop to go from 0-f floor
                    // if egg breaks then egg-1 and floor -1 ==> T[e - 1][k - 1]
                    // else no change in egg count and remaining floors which is f-k ==> T[e][f - k]
                    // k means which floor we are in -- > first floor , second floor
                    // 2 Eggs -> 3 Floors
                    //	• 2 Eggs -> 1 Floor-> 1,0 ,, 2,2(remaining floors)
                    //	• 2 Eggs -> 2nd Floor -> 1,1 ,, 2,1 (remaining floors)
                    //	  2 Eggs -> 3rd Floor -> 1,2 ,, 2,0 (remaining floors)
                    System.out.println("e - " + e + " :: f - " + f + " :: k - " + k);
                    System.out.println("T[" + (e - 1) + "][" + (k - 1) + "],T[" + e + "][" + (f - k) + "]");
                    c = 1 + Math.max(T[e - 1][k - 1], T[e][f - k]);
                    if (c < T[e][f]) {
                        T[e][f] = c;
                    }
                }
            }
        }
        return T[eggs][floors];
    }

    public static int superEggDrop(int K, int N) {
        int[][] dp = new int[N + 1][K + 1];
        int m = 0;
        while (dp[m][K] < N) {
            ++m;
            for (int k = 1; k <= K; ++k)
                dp[m][k] = dp[m - 1][k - 1] + dp[m - 1][k] + 1;
        }
        return m;
    }

    public static void main(String args[]) {
        EggDropping ed = new EggDropping();
        // System.out.println(ed.calculate(2, 6));
        System.out.println(superEggDrop(2, 6));
    }

}