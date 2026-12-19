package patterns.dp.fibonacci;

/**
 * @author Tushar Roy
 *
 *         https://www.geeksforgeeks.org/maximum-sum-such-that-no-two-elements-are-adjacent/
 */
/**
 * Problem: Maximum sum of elements in arr such that no two chosen elements are adjacent.
 * https://www.geeksforgeeks.org/maximum-sum-such-that-no-two-elements-are-adjacent/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - At each index recursively choose to include arr[i] (jump to i+2) or exclude it (move to i+1).
 *  - Add arr[i] when included.
 *  - Return the maximum of both choices.
 * Time: O(2^n), Space: O(n)
 * Why not enough: the same suffix is solved repeatedly; incl / excl rolling variables collapse it to O(n).
 *
 * Approach 2: Space-Optimised DP
 * Algorithm:
 *  - State: incl = best sum including the current element; excl = best sum excluding it.
 *  - Base: incl = arr[0], excl = 0.
 *  - Transition: oldResult = incl; incl = max(excl + arr[i], incl); excl = oldResult.
 *  - Answer: incl.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - This is the House Robber recurrence; mention that and the circular / tree variants.
 *  - Pitfall: with negative numbers excl = 0 means choosing nothing is allowed; if at least one element must be chosen, initialise differently.
 *  - Follow-up: print the chosen elements by tracking indices.
 *  - Edge case: empty array throws at arr[0]; handle length 0 and 1.
 */
public class MaxSumForNonAdjacentElements {

	public int maxSum(int arr[]) {
		int excl = 0;
		int incl = arr[0];
		for (int i = 1; i < arr.length; i++) {
			int oldResult = incl;
			incl = Math.max(excl + arr[i], incl);
			excl = oldResult;
		}
		return incl;
	}

	public static void main(String args[]) {
		MaxSumForNonAdjacentElements msn = new MaxSumForNonAdjacentElements();
		int arr[] = { 4, 1, 1, 4, 2, 1 };
		System.out.println(msn.maxSum(arr));

	}
}