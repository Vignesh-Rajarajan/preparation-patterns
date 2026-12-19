package patterns.dp.kadane;

/**
 *
 * http://tinyurl.com/y4mffrn7
 */
/**
 * http://tinyurl.com/y4mffrn7
 *
 * Problem: Find the contiguous subarray with the largest sum and return that sum.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate through the array with an index i from 0 to n-1 as the subarray start.
 *  - For each i, iterate j from i to n-1 and keep a running sum of nums[i..j].
 *  - Update the best sum seen so far after adding each nums[j].
 *  - Return the best sum.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; Kadane decides in O(1) per element whether to extend or restart.
 *
 * Approach 2: Kadane's Algorithm (maxSubArray)
 * Algorithm:
 *  - State: maxEndingHere = best sum of a subarray ending at index i; maxSoFar = best seen overall.
 *  - Base case: maxEndingHere = maxSoFar = nums[0].
 *  - For i from 1 to n-1: maxEndingHere = max(maxEndingHere + nums[i], nums[i]).
 *  - Update maxSoFar = max(maxSoFar, maxEndingHere).
 *  - Answer = maxSoFar.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Return the subarray itself: track a start index that moves to i whenever you restart at nums[i], and the end when maxSoFar improves.
 *  - All-negative array: the answer is the largest single element, so initialise with nums[0] (not 0) and never let the sum start at 0.
 *  - Circular variant: max(Kadane max, total - Kadane min), but guard the all-negative case where total - min would be 0.
 *  - Divide and conquer (max of left, right, crossing) is an O(n log n) alternative interviewers sometimes ask for.
 */
public class MaximumContiguousSubarraySum {

	public static void main(String[] args) {
		int[] arr2 = { -6, 2, -4, 1, 3, -1, 5, -1 };
		MaximumContiguousSubarraySum mcs = new MaximumContiguousSubarraySum();
		System.out.println(mcs.maxSubArray(arr2));

	}

	public int maxSubArray(int[] nums) {

		int maxSoFar = nums[0];
		int maxEndingHere = nums[0];

		for (int i = 1; i < nums.length; i++) {
			maxEndingHere = Math.max(maxEndingHere + nums[i], nums[i]);
			maxSoFar = Math.max(maxSoFar, maxEndingHere);
		}
		return maxSoFar;
	}

}
