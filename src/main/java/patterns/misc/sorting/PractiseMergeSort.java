package patterns.misc.sorting;

import java.util.Arrays;

/**
 * Problem: Sort an array of integers in ascending order (merge sort practice).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Repeatedly scan the array comparing adjacent elements (bubble sort).
 *  - Swap them if out of order.
 *  - Stop when a pass makes no swap.
 *  - Return the sorted array.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; merge sort is O(n log n).
 *
 * Approach 2: Top-Down Merge Sort
 * Algorithm:
 *  - mergeSort() computes mid = ((right - left) / 2) + left for the range [left, right].
 *  - Recursively sort [left, mid] and [mid + 1, right].
 *  - mergeUtil() merges with pointers i, j, k, writing the smaller of arr[i] and arr[j] into temp[k++].
 *  - Copy any leftovers of either half into temp.
 *  - Copy temp[left..right] back into arr.
 * Time: O(n log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Follow-up: stable sort when using <=; count inversions as a by-product of merging.
 *  - Pitfall: mid = left + (right - left) / 2 and the leftover copy loops; forgetting them drops elements.
 *  - Edge: empty, single element, duplicates.
 */
public class PractiseMergeSort {

	public static void main(String[] args) {
		int[] arr = { 9, 3, -1, 5, 2, 7 };
		int n = arr.length;
		int[] temp = new int[n];
		mergeSort(arr, temp, 0, n - 1);
		System.out.println(Arrays.toString(arr));
	}

	private static void mergeSort(int arr[], int temp[], int left, int right) {
		while (left < right) {
			int mid = ((right - left) / 2) + left;
			mergeSort(arr, temp, left, mid);
			mergeSort(arr, temp, mid + 1, right);
			mergeUtil(arr, temp, left, mid, right);
		}
	}

	private static void mergeUtil(int[] arr, int[] temp, int left, int mid, int right) {
		int i = left;
		int j = mid + 1;
		int k = left;

		while (i <= mid && j <= right) {
			if (arr[i] < arr[j]) {
				temp[k++] = arr[i++];
			} else {
				temp[k++] = arr[j++];
			}
		}

		while (i <= mid) {
			temp[k++] = arr[i++];
		}
		while (j <= right) {
			temp[k++] = arr[j++];
		}

		for (int index = left; index <= right; index++) {
			arr[index] = temp[index];
		}
	}
}
