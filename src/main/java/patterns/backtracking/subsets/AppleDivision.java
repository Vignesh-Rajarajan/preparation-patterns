package patterns.backtracking.subsets;

/**
 * Bitmask
 * <p>
 * https://cses.fi/problemset/task/1623
 * https://www.youtube.com/watch?v=raGn3saVfa8
 */
/**
 * https://cses.fi/problemset/task/1623
 * Problem: Split apples of given weights into two groups so the difference of the group sums is minimal.
 *
 * Approach 1: Bitmask Brute Force
 * Algorithm:
 *  - Loop mask from 0 to (1 << n) - 1; each bit pos of mask says whether arr[pos] goes to group A or B.
 *  - For every pos in 0..n-1, add arr[pos] to sumA if the bit is set, otherwise to sumB.
 *  - Compute Math.abs(sumA - sumB) and keep the minimum in result.
 *  - Return result after all 2^n masks are tried.
 * Time: O(n * 2^n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - n <= 20 implies 2^n is fine; for larger n use meet-in-the-middle (2^(n/2)) or subset-sum DP over total weight.
 *  - Use long for sums: weights up to 10^9 overflow int.
 *  - Only half of the masks are needed because a mask and its complement give the same difference.
 *  - Single apple: the answer is that apple's weight.
 */
public class AppleDivision {

    public static long solve(int[] arr) {
        long result = Long.MAX_VALUE;
        int n = arr.length;
        for (int mask = 0; mask < (1 << n); mask++) {

            long sumA = 0;
            long sumB = 0;

            for (int pos = 0; pos < n; pos++) {
                if ((mask & (1 << pos)) > 0) {
                    sumA += arr[pos];
                } else {
                    sumB += arr[pos];
                }
            }
            result = Math.min(result, Math.abs(sumA - sumB));

        }
        return result;
    }
}
