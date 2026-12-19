package patterns.misc.sorting;

/**
 * Problem: Count pairs (i, j) with i < j and nums[i] > 2 * nums[j].
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each i from 0 to n-2.
 *  - For each j from i+1 to n-1.
 *  - If (long) nums[i] > 2L * nums[j], increment count.
 *  - Return count.
 * Time: O(n^2), Space: O(1)
 * Why not enough: n up to 5*10^4 makes this too slow; counting during merge sort is O(n log n).
 *
 * Approach 2: Modified Merge Sort
 * Algorithm:
 *  - mergeSort() splits arr at mid and recursively counts pairs in the left and right halves.
 *  - With i = left and j = mid + 1, if (long) arr[i] > 2 * (long) arr[j], add (mid - i + 1) to invCount and j++.
 *  - Otherwise i++ (both halves are already sorted, so two pointers suffice).
 *  - Call merge(arr, left, mid, right) to sort the range using temp.
 *  - Return invCount.
 * Time: O(n log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Overflow: 2 * nums[j] overflows int, cast to long.
 *  - Pitfall: count pairs in a separate pass before merging; counting during the merge breaks because the condition differs from the sort order.
 *  - Follow-up: BIT with coordinate compression works too.
 *  - Edge: negatives, duplicates, single element.
 */
public class ReversePairs {

    public int reversePairs(int[] nums) {
        return mergeSort(nums, 0, nums.length - 1);

    }

    int mergeSort(int[] arr, int left, int right) {
        if (left >= right) {
            return 0;
        }
        int invCount = 0;
        int mid = ((right + left) / 2);

        invCount += mergeSort(arr, left, mid);
        invCount += mergeSort(arr, mid + 1, right);
        // Count reverse pairs across the two sorted halves
        int i = left, j = mid + 1;
        while (i <= mid && j <= right) {
            if ((long) arr[i] > 2 * (long) arr[j]) {
                invCount += (mid - i + 1); // All elements from i to mid are greater than 2*nums[j]
                j++;
            } else {
                i++;
            }
        }
        merge(arr, left, mid, right);
        return invCount;
    }

    void merge(int[] arr, int left, int mid, int right) {
        int invCount = 0;
        int rightArrStart = mid + 1;
        int[] temp = new int[arr.length];

        int i = left;
        int j = mid + 1;
        int k = left;
        while ((i <= mid) && (j <= right)) {
            if (arr[i] <= arr[j]) {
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

}
