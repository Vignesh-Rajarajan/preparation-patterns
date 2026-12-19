package patterns.dp.lis;

/**
 * Problem: Find the maximum sum of an increasing subsequence of arr.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recurse over the index with the previous picked value.
 *  - Skip arr[i], or take it if arr[i] is greater than the previous value (add arr[i] to the sum).
 *  - Return the maximum total sum.
 * Time: O(2^n), Space: O(n) recursion stack
 * Why not enough: exponential; msis[i] depends only on earlier states.
 *
 * Approach 2: LIS-style Tabulation (maxSumIS)
 * Algorithm:
 *  - State: msis[i] = max sum of an increasing subsequence ending at index i; base case msis[i] = arr[i].
 *  - For each j < i with arr[i] > arr[j] and msis[i] < msis[j] + arr[i], set msis[i] = msis[j] + arr[i].
 *  - Track max = max(max, msis[i]).
 *  - Answer = max.
 * Time: O(n^2), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Seed msis[i] with arr[i] itself so that a single element is a valid subsequence (matters with negatives).
 *  - Print the subsequence by tracking the predecessor index.
 *  - Strictly increasing is required (arr[i] > arr[j]).
 *  - Can be done in O(n log n) with a BIT / segment tree over compressed values.
 */
class MaximumSumIncreasingSubsequence {
	
	static int maxSumIS(int arr[], int n) {
		int i, j, max = 0;
		int msis[] = new int[n];

		for (i = 0; i < n; i++)
			msis[i] = arr[i];

		for (i = 1; i < n; i++) {
			for (j = 0; j < i; j++) {
				System.out.println(arr[i] + ">" + arr[j] + "&&" + msis[i] + "<" + (msis[j] + arr[i]));
				if (arr[i] > arr[j] && msis[i] < msis[j] + arr[i])
					msis[i] = msis[j] + arr[i];
					max = Math.max(max,msis[i]);
			}
		}
		return max;
	}

	public static void main(String args[]) {
		int[] arr = new int[] { 1, 1001, 2, 3, 100, 4, 5 };
		int n = arr.length;
		System.out.println("Sum of maximum sum " + "increasing subsequence is " + maxSumIS(arr, n));
	}
}