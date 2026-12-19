package patterns.misc.sorting;

import java.util.Random;

/**
 * Problem: Sort an array of integers in ascending order.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Repeatedly find the minimum of the unsorted part (selection sort).
 *  - Swap it to the front of the unsorted part.
 *  - Repeat for every position.
 *  - Return the sorted array.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic for large inputs; partition-based divide and conquer gives O(n log n).
 *
 * Approach 2: Randomized Quick Sort (3-way style partition)
 * Algorithm:
 *  - quickSort() runs only while start < end and gets pivot from findPivot().
 *  - findPivot() picks a random pivotIndex and swaps it to the end (last).
 *  - Scan with start and end: if nums[start] < nums[last] do start++, else swap(nums, start, end) and end--.
 *  - Swap nums[start] with nums[last] to place the pivot and return start.
 *  - Recurse on [start, pivot-1] and [pivot+1, end].
 * Time: O(n log n) average, O(n^2) worst, Space: O(log n)
 *
 * Follow-ups / Watch out:
 *  - Pitfall: worst case O(n^2) on sorted input with a fixed pivot or many duplicates; random pivot and 3-way partition mitigate it.
 *  - Follow-up: not stable; recursion depth can be O(n), so recurse into the smaller half first or go iterative.
 *  - Edge: empty, single element, all equal elements.
 */
public class QuickSort {

	public int[] sortArray(int[] nums) {

	quickSort(nums, 0, nums.length-1);

	return nums;
}

	public void quickSort(int[] nums, int start, int end){
		if(start<end){
			int pivot= findPivot(nums, start, end);
			quickSort(nums,start,pivot-1);
			quickSort(nums, pivot+1, end);
		}
	}

	public int findPivot(int[] nums, int start, int end){
		Random rand= new Random();
		//Get a random pivot between beg and end
		int pivotIndex=  start+rand.nextInt(Math.abs(end-start));

		//storing last index since New position of pivot element is at last
		int last=end;

		//Move the pivot element to right edge of the array
		swap(nums,pivotIndex,end);

		end--;

		while(start<=end){
			if(nums[start]<nums[last]) {
				start++; //Accumulate smaller elements to the left
			}else{
				swap(nums,start,end);
				end--;
			}
		}
		//Move pivot element to its correct position
		swap(nums, start,last);
		return start;
	}

	public void swap(int[] nums, int i, int j){
		int temp=nums[i];
		nums[i]=nums[j];
		nums[j]=temp;
	}
}





