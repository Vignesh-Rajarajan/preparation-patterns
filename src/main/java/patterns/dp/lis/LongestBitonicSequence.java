package patterns.dp.lis;

/**
 * Problem: Find the length of the longest bitonic (strictly increasing then strictly decreasing) subsequence.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every subsequence of arr (2^n).
 *  - Check whether it strictly increases then strictly decreases.
 *  - Track the maximum length of a valid subsequence.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: exponential; LIS and LDS per index in O(n^2) reuse sub-results.
 *
 * Approach 2: LIS + LDS Tabulation
 * Algorithm:
 *  - State: lis[i] = longest increasing subsequence ending at i; lds[i] = longest decreasing subsequence starting at i; base case both 1.
 *  - lis[i] = max(lis[i], lis[j] + 1) for j < i with arr[i] > arr[j].
 *  - lds[i] = max(lds[i], lds[j] + 1) for j > i with arr[i] > arr[j] (scanned from the right).
 *  - For each i with lis[i] > 1 and lds[i] > 1, result = max(result, lis[i] + lds[i] - 1).
 * Time: O(n^2), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - The code requires lis[i] > 1 and lds[i] > 1, i.e. a real peak with both sides present; clarify whether a purely increasing/decreasing run counts.
 *  - Both sides are strict; equal neighbours break the sequence.
 *  - Can be O(n log n) by computing LIS and LDS with binary search.
 *  - Print the sequence by tracking predecessors for both halves.
 */
public class LongestBitonicSequence {

    public static int LongestBitonicSequence(int n, int[] arr) {
        int[] lis = new int[arr.length];
        int[] lds = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            lis[i] = 1;
            lds[i] = 1;
        }
        for (int i = 1; i < arr.length; i++) {
            for (int j = 0; j < i; j++) {
                if (arr[i] > arr[j]) {
                    lis[i] = Math.max(lis[i], lis[j] + 1);
                }
            }
        }

        for (int i = arr.length - 2; i >= 0; i--) {
            for (int j = arr.length - 1; j > i; j--) {
                if (arr[i] > arr[j]) {
                    lds[i] = Math.max(lds[i], lds[j] + 1);
                }
            }
        }

        int result = 0;
        for (int i = 0; i < arr.length; i++) {
            if (lds[i] > 1 && lis[i] > 1) {
                // because that middle element is common in both sequence
                result = Math.max(result, lds[i] + lis[i] - 1);
            }

        }

        return result;

    }
}
