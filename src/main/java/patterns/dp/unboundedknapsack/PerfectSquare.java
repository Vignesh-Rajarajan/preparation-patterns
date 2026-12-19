package patterns.dp.unboundedknapsack;

import java.util.*;

/**
 * Problem: Find the least number of perfect squares that sum to n.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recurse on n.
 *  - Try every square i*i <= n: 1 + solve(n - i*i).
 *  - Return the minimum; solve(0) = 0.
 *  - No caching, so subproblems repeat.
 * Time: O(sqrt(n)^n) roughly, Space: O(n) recursion stack
 * Why not enough: exponential; the DP / BFS reuse values for each n.
 *
 * Approach 2: Tabulation (numSquaresDp)
 * Algorithm:
 *  - State: ns[i] = least number of perfect squares summing to i; base case ns[0] = 0.
 *  - For each i start with min = i (all 1s) and try every j from sqrt(i) down to 1.
 *  - min = min(min, ns[i - j*j] + 1).
 *  - Answer = ns[n].
 * Time: O(n * sqrt(n)), Space: O(n)
 *
 * Approach 3: BFS (numSquares)
 * Algorithm:
 *  - Start the queue q at 0 with a visited set; each level (depth) adds one more square.
 *  - For each removed value, push removed + i*i for i*i <= n if not visited.
 *  - If a value equals n, return the current depth.
 *  - Values above n are skipped (break).
 * Time: O(n * sqrt(n)), Space: O(n)
 *
 * Approach 4: Memoization (numSquaresRecur)
 * Algorithm:
 *  - State: dp[n] = least squares summing to n.
 *  - Base case: n <= 0 -> 0; n == 1 -> 1.
 *  - Transition: count = min over i in 1..sqrt(n) of 1 + numSquaresRecur(n - i*i).
 *  - Store dp[n] = count and return it.
 * Time: O(n * sqrt(n)), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Lagrange's four-square theorem: the answer is at most 4; Legendre's three-square test gives an O(sqrt(n)) maths solution.
 *  - Return the squares used by recording the best j for each n.
 *  - BFS finds the shortest path in the same graph (levels = number of squares).
 *  - Initialise min as i (all 1s) so the loop always has a valid answer.
 */
class PerfectSquare {
    // let's solve by dynamic programming approach
    // if we take value 13, the number of perfect squares less than
    // the input at any point is Sqrt(input)=>(sqrt(13)=3, so max it can have answer below)
    // 3,because 4*4 is 16, so perfect squares below 13 are (1*1, 2*2, 3*3)
    //               13         can be broken down into
    //             1/ 4|  \ 9    deducting 1^2 leaves with val 12
    //             /   |   \     deducting 2^2 leaves with val  9
    //          12      9     4   deducting 3^2 leaves with val  4
    //           /|\     /|\    /|
    //           / | \   8 5 0  3 0
    //           11 7  3

    public int numSquaresDp(int n) {
        int[] ns = new int[n+1];

        for(int i=1;i<=n;i++){
            int min = i; // initial value is i because it can have i perfect squares(1^2 +1^2+...i)
            int sqrt = (int)Math.sqrt(i); // because i can have max of sqrt(i) perfect squares
            for(int j=sqrt;j>0;j--){
                int result = i - j*j;
                // the reason to add 1 to the ns[result] is, we take away
                // a square from 'i' initially (j*j) and check for best answer in the 1-D arr
                // we add back the 'taken out' square to min value
                // for e.x if i=13, sqrt is 3, while iterating
                // we subtract 1*1 from 13 and check for best possible answer for 12 ns[result]
                // finally we add back the 1*1 as +1 (ns[result]+1)
                min = Math.min(min, ns[result]+1);
            }
            ns[i] = min;
            System.out.println(Arrays.toString(ns));
        }
        return ns[n];
    }

    public int numSquares(int n){
        Queue<Integer> q = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();
        q.offer(0);
        visited.add(0);
        int depth = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            depth++;
            while (size > 0) {
                int removed = q.poll();
                for (int i = 1; i * i <= n; i++) {
                    int v = removed + i * i;
                    if (v == n) {
                        return depth;
                    }
                    if (v > n) {
                        break;
                    }
                    if (!visited.contains(v)) {
                        q.offer(v);
                        visited.add(v);
                    }
                }
                size--;
            }
        }
        return depth;
    }

    Integer[]dp= new Integer[10000];
    public int numSquaresRecur(int n) {
        if(n<=0) return 0;
        if(n==1) return 1;
        if(dp[n]!=null) return dp[n];
        int count=100000;
        for(int i=1;i<=Math.sqrt(n);i++){
            count= Math.min(count, 1+numSquaresRecur(n-i*i));
        }
        dp[n]=count;
        return dp[n];
    }

    public static void main(String[] args) {
        new PerfectSquare().numSquaresDp(13);
    }
}