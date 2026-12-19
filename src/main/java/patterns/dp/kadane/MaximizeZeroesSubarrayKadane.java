package patterns.dp.kadane;


/**
 * https://www.geeksforgeeks.org/maximize-number-0s-flipping-subarray/
 * <p>
 * Problem : flip 1's to 0's so that total no.of 0's in array is maximized
 */
/**
 * Problem: Flip one subarray (1 -> 0, 0 -> 1) so the total count of 0s in arr is maximised.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Treat each element as a gain: +1 for a 1 (flip creates a zero), -1 for a 0.
 *  - For every start i, extend the end j from i to n-1 keeping a running gain of arr[i..j].
 *  - Track the best gain over all (i, j), clamped at 0 (flipping nothing is allowed).
 *  - Answer = existing zero count + best gain.
 * Time: O(n^2), Space: O(1)
 * Why not enough: every start index re-scans the rest of the array; Kadane reuses the running sum in one pass.
 *
 * Approach 2: Kadane's Algorithm
 * Algorithm:
 *  - Count the existing zeros in zeroCount while scanning arr.
 *  - Map each element to val: +1 for a 1 (flipping gains a zero), -1 for a 0 (flipping loses one).
 *  - Keep a running sum += val; if sum < 0, reset sum = 0 (start a new subarray).
 *  - Track maxSoFar = max(maxSoFar, sum) = best gain from one flip (at least 0).
 *  - Answer = zeroCount + maxSoFar.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Return the subarray (start, end) to flip: remember the start when sum resets to 0 and the end when maxSoFar improves.
 *  - All zeros: best gain is 0 (do not flip) - that is why maxSoFar is clamped with Math.max(0, ...); all ones: answer is n.
 *  - The n parameter is trusted; an empty array leaves maxSoFar at MIN_VALUE until the clamp, so check the clamp is still reached.
 */
class MaximizeZeroesSubarrayKadane {

    public static int findMaxZeroCount(int[] arr, int n) {
        int zeroCount = 0;
        int maxSoFar = Integer.MIN_VALUE;
        int sum = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] == 0) {
                zeroCount++;
            }

            int val = (arr[i] == 1) ? 1 : -1;

            sum = sum + val;

            if (sum < 0) {
                sum = 0;
            }
            maxSoFar = Math.max(maxSoFar, sum);
        }
        maxSoFar = Math.max(0, maxSoFar);

        return zeroCount + maxSoFar;
    }

    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 0, 1, 1, 0};

        System.out.println(findMaxZeroCount(arr, arr.length));
    }

}