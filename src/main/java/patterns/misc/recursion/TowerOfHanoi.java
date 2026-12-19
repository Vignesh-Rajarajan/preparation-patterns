package patterns.misc.recursion;

/**
 * Problem: Print the moves to transfer n disks from one rod to another using an auxiliary rod, never placing a larger disk on a smaller one.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Treat each configuration (which rod holds each disk) as a state.
 *  - BFS from the start state to the goal using legal single-disk moves.
 *  - Record the path of moves.
 *  - Return/print the path.
 * Time: O(3^n), Space: O(3^n)
 * Why not enough: state space is exponential and the recursion already gives the optimal 2^n - 1 moves directly.
 *
 * Approach 2: Recursion
 * Algorithm:
 *  - Base case: if n == 1, move disk 1 from `from` to `to`.
 *  - Recursively move n - 1 disks from `from` to `aux` using `to` as helper.
 *  - Move disk n from `from` to `to`.
 *  - Recursively move n - 1 disks from `aux` to `to` using `from` as helper.
 * Time: O(2^n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Follow-up: output the minimum number of moves only - it is 2^n - 1, no simulation needed.
 *  - Edge: n = 0 prints nothing; large n explodes output (2^n - 1 lines), overflow int past n = 31.
 *  - Variation: iterative solution using a stack per rod or the odd/even cyclic move pattern; 4 rods (Frame-Stewart).
 */
public class TowerOfHanoi {

    public static void solve(String from, String to, String aux, int n) {
        if (n == 1) {
            System.out.println("Take disk 1 from rod " + from + " to rod " + to);
            return;
        }
        solve(from, aux, to, n - 1);
        System.out.println("Take disk " + n + " from rod " + from + " to rod " + to);

        System.out.println();
        solve(aux, to, from, n - 1);
    }

    public static void main(String[] args) {
        solve("A", "C", "B", 3);
    }
}
