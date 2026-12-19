package patterns.misc.sorting;

import java.util.Random;

/**
 * Problem: Find the k-th smallest element (0-indexed) in an unsorted array.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Sort the array with a comparison sort.
 *  - Return A[k].
 * Time: O(n log n), Space: O(1)
 * Why not enough: sorts everything when only the k-th element is needed; quickselect averages O(n).
 *
 * Approach 2: Quick Select (Lomuto Partition)
 * Algorithm:
 *  - If left == right, return A[left].
 *  - Pick a random pivotIndex and call partition(): move pivot to high, move elements <= pivot to the front using iLow.
 *  - Swap A[iLow] with A[high] so the pivot sits at its final index.
 *  - If k == pivotIndex return A[k]; if k < pivotIndex recurse on the left part.
 *  - Otherwise recurse on the right part.
 * Time: O(n) average, O(n^2) worst, Space: O(log n)
 *
 * Follow-ups / Watch out:
 *  - Follow-up: k largest instead - use n - 1 - k; heap of size k is O(n log k) and works on streams; median of medians gives O(n) worst case.
 *  - Pitfall: this is 0-indexed k; LeetCode style k-th largest is 1-indexed.
 *  - Edge: k out of range, single element, many duplicates (use 3-way partition to avoid O(n^2)).
 */
class QuickSelect {

	public static void swap(int[] A, int i, int j) {
		int temp = A[i];
		A[i] = A[j];
		A[j] = temp;
	}

	public static int partition(int[] A, int low, int high, int pivotIndex) {
		int pivot = A[pivotIndex];
		swap(A, pivotIndex, high);
		int iLow = low;
		for (int i = low; i < high; i++) {
			if (A[i] <= pivot) {
				swap(A, i, iLow);
				iLow++;
			}
		} 
		swap(A, iLow, high);
		return iLow;
	}

	public static int quickSelect(int[] A, int left, int right, int k) {
		if (left == right) {
			return A[left];
		}
		int pivotIndex = new Random().nextInt(right - left + 1) + left;
		pivotIndex = partition(A, left, right, pivotIndex);
		if (k == pivotIndex) {
			return A[k];
		} else if (k < pivotIndex) {
			return quickSelect(A, left, pivotIndex - 1, k);
		} else {
			return quickSelect(A, pivotIndex + 1, right, k);
		}
	}

	public static void main(String[] args) {
		int[] A = { 7, 4, 6, 3, 9, 1 };
		int k = 2;

		System.out.print("K'th smallest element is " + quickSelect(A, 0, A.length - 1, k));
	}
}


