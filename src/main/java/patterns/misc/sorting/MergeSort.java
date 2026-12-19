package patterns.misc.sorting;

import java.util.Arrays;

/**
 * Problem: Sort an array of integers in ascending order.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Repeatedly scan the array comparing adjacent elements (bubble sort).
 *  - Swap them if out of order.
 *  - Stop when a pass makes no swap.
 *  - Return the sorted array.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; merge sort is O(n log n) with guaranteed performance.
 *
 * Approach 2: Top-Down Merge Sort
 * Algorithm:
 *  - While left < right, compute mid = ((right - left) / 2) + left.
 *  - Recursively call mergeSort on [left, mid] and [mid + 1, right].
 *  - merge() walks i, j with k, copying the smaller of arr[i] and arr[j] into temp[k++].
 *  - Copy remaining elements of either half into temp.
 *  - Copy temp[left..right] back into arr.
 * Time: O(n log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Follow-up: stable (use <= when merging); good for linked lists (O(1) extra space) and external sorting.
 *  - Pitfall: compute mid as left + (right - left) / 2 to avoid overflow; reuse one temp array instead of allocating per merge.
 *  - Variation: bottom-up (iterative) merge sort.
 *  - Edge: empty array, single element, many duplicates.
 */
class MergeSort {

	static void mergeSort(int[] arr, int left, int right) {
		if (left < right) {
			int mid = ((right - left) / 2) + left;

			mergeSort(arr, left, mid);
			mergeSort(arr, mid + 1, right);

			merge(arr, left, mid, right);
		}
	}

	static void merge(int[] arr, int left, int mid, int right) {
		int[] temp = new int[arr.length];
		int i = left;
		int j = mid + 1;
		int k = left;
		while ((i <= mid) && (j <= right)) {
			if (arr[i] < arr[j]) {
				temp[k++] = arr[i++];
			} else {
				temp[k++] = arr[j++];
			}
		}

		while (i <= mid)
			temp[k++] = arr[i++];
		while (j <= right)
			temp[k++] = arr[j++];

		for (i = left; i <= right; i++)
			arr[i] = temp[i];

	}

	public static void main(String[] args) {
		int []arr = new int[] { 8, 4, 1,6,6,9,2, 2 };

		mergeSort(arr, 0,arr.length - 1);
		System.out.println(Arrays.toString(arr));
	}
}
