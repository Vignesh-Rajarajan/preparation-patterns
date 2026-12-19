package patterns.arraymatrix;

/**
 * TODO
 *
 * https://www.hackerrank.com/challenges/new-year-chaos/problem
 * https://www.youtube.com/watch?v=UpmVTEvaXPE
 * Any person in the queue can bribe the person directly in front of them to swap positions.
 * If two people swap positions, they still wear the same sticker denoting their original place in line.
 * One person can bribe at most two other persons.
 * That is to say, if n = 8, and Person 5 bribes Person 4, the queue will look like this: 1,2,3,5,4,6,7,8.
 * Fascinated by this chaotic queue, you decide you must know the minimum number of bribes that took place to get the queue into its current state!
 * No person can bribe more than 2 persons if yes then print chaotic
 * Input: 2 1 5 3 4
 * Output: 3
 * <p>
 * Input: 2 5 1 3 4
 * Output: Too chaotic
 */
/**
 * https://www.hackerrank.com/challenges/new-year-chaos/problem
 * Problem: Given a queue where each person may bribe the person in front at most twice, print the minimum number of bribes, or "Too Chaotic".
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Check each person: if q[i] - (i + 1) > 2, print "Too Chaotic" and return.
 *  - For each person i, count j < i with q[j] > q[i] (people who jumped ahead of them).
 *  - Sum these counts as the total bribes.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; looking back only 2 positions from q[i] - 2 is enough.
 *
 * Approach 2: Reverse Swap Simulation
 * Algorithm:
 *  - Iterate i from q.length-1 down to 0; skip if q[i] == i + 1.
 *  - If q[i-1] == i + 1, swap q[i-1] and q[i] and add 1 to bribes.
 *  - Else if q[i-2] == i + 2, rotate q[i-2], q[i-1], q[i] back into place and add 2 to bribes.
 *  - Otherwise the person moved more than 2 places: print "Too Chaotic" and return; else print bribes at the end.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Pitfall: check the too-chaotic condition for every person before printing any bribe total.
 *  - Counting inversions in general (no bribe limit) is a merge sort problem in O(n log n).
 *  - Indices are 0-based but labels are 1-based; q[i-2] must be guarded for i < 2.
 */
public class MinimumBribes {
    //  input is 2 1 5 3 4,
    // when index is at 2(val=>5) we see how many elements lesser than 5 is there
    // if the value is greater that 2 we print too chaotic
    // else we add it to result
    void minimumBribes(int[] q) {
        int bribes = 0;
        for (int i = q.length - 1; i >= 0; i--) {
            if (q[i] == i + 1) continue;
            if (i - 1 >= 0 && q[i - 1] == i + 1) {
                q[i - 1] = q[i];
                q[i] = i + 1;
                bribes += 1;
            } else if (i - 2 >= 0 && q[i - 2] == i + 2) {
                //2,1,5,3,4 we need to swap 2 elements to restore the array
                q[i - 2] = q[i - 1];
                q[i - 1] = q[i];
                q[i] = i + 1;
                bribes += 2;
            } else {
                System.out.println("Too Chaotic");
                return;
            }
        }
        System.out.println(bribes);
    }

    public static void main(String[] args) {
        // inputs 5,1,2,3,7,8,6,4 => too chaotic
        //  1,2,5,3,7,8,6,4 => 7
        new MinimumBribes().minimumBribes(new int[]{2, 1, 5, 3, 4});
    }
}