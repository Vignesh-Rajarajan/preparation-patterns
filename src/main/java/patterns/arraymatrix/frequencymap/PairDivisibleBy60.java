package patterns.arraymatrix.frequencymap;

/**
 * https://leetcode.com/problems/pairs-of-songs-with-total-durations-divisible-by-60
 */

/**
 * https://leetcode.com/problems/pairs-of-songs-with-total-durations-divisible-by-60
 * Problem: Count pairs of songs (i < j) whose total duration is divisible by 60.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate i from 0 to n-2.
 *  - For each i, iterate j from i+1 to n-1.
 *  - Increment result when (time[i] + time[j]) % 60 == 0.
 * Time: O(n^2), Space: O(1)
 * Why not enough: TLE for n up to 6 * 10^4; remainder counting is linear (this loop is kept commented out in the code).
 *
 * Approach 2: Remainder Counting (Two Sum with K = 60)
 * Algorithm:
 *  - Keep c[60] as the count of previous durations by t % 60.
 *  - For each t, if t % 60 == 0 add c[0] to result, else add c[60 - t % 60].
 *  - Increment c[t % 60].
 *  - Return result.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - The same idea with any K: pairs with remainders r and (K - r) % K, with r = 0 and r = K/2 as special cases.
 *  - Counting while scanning (previous elements only) avoids double counting; counting all then halving needs care for r = 0 and r = 30.
 *  - Return value can reach n^2/2, check int range for very large n.
 */
public class PairDivisibleBy60 {
    public int numPairsDivisibleBy60(int[] time) {
        //brute force - O(n ^ 2) time - TLE
        // int n = time.length;
        // int result = 0;
        // for(int i = 0; i < n; i++){
        //     for(int j = i + 1; j < n; j++){
        //         if((time[i] + time[j]) % 60 == 0)
        //             result++;
        //     }
        // }
        // return result;

        //2 SUM PROBLEM WITH K = 60
        //O(n) time
        /**
         *  the solution is (time[i]+time[j]%60 == 0)
         *  if we replace time[j] = 20
         *  then we can have time[i] as either 40 , 100 or 160
         *  the 40, 100 and 160 if we mod with 60 the results would be 40
         *
         *  let's take this arr =                         [60, 30, 20, 150, 120, 100, 30]
         *  if we mod with 60 then the arr would look like [0, 30, 20, 30, 0, 40, 30]
         */
        int[] c = new int[60]; //because we know its going upto 0 to 59
        int result = 0;
        for (int t : time) {
            // System.out.println(t % 60)
            if (t % 60 == 0)  //completely divisible on its own
                result += c[0];
            else
                result += c[60 - t % 60]; //to keep it in range
            c[t % 60] += 1;
        }
        return result;
    }
}
