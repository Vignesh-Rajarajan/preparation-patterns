package patterns.misc.sorting;

/**
 * Problem: Count inversions (i < j with arr[i] > arr[j]) in an array; also check if an array is sorted and rotated.
 *
 * Method: mergeSort()
 * Brute Force (not implemented here):
 *  - For each i from 0 to n-2.
 *  - For each j from i+1 to n-1.
 *  - If arr[i] > arr[j], increment invCount.
 * Time: O(n^2), Space: O(1)
 * Approach 1: Merge Sort Counting
 * Algorithm:
 *  - Split at mid = ((right - left) / 2) + left and recursively sum invCount from both halves.
 *  - In merge(), when arr[i] <= arr[j] copy arr[i] into temp.
 *  - Otherwise copy arr[j] and add (mid - i + 1) to invCount, since the left half is sorted.
 *  - Copy leftovers and write temp back into arr.
 * Time: O(n log n), Space: O(n)
 *
 * Method: check()
 * Brute Force (not implemented here):
 *  - Try every rotation point k, rotate the array and check whether it is sorted non-decreasing.
 *  - Return true if any rotation is sorted.
 * Time: O(n^2), Space: O(n) or O(1)
 * Approach 2: Single Pass Descent Count
 * Algorithm:
 *  - Return true if n <= 1.
 *  - For i from 1 to n-1, increment inversionCount when nums[i] < nums[i - 1]; return false if it exceeds 1.
 *  - If nums[0] < nums[n - 1], increment inversionCount for the wrap-around.
 *  - Return inversionCount <= 1.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Overflow: inversion count can reach n*(n-1)/2, so use long for n up to 10^5+.
 *  - Edge: duplicates (arr[i] <= arr[j] is not an inversion), empty array, single element.
 *  - Follow-up: count with a Fenwick tree over compressed values; for check(), duplicates and equal wrap-around (nums[0] < nums[n-1]) are the tricky cases.
 */
class CountingInversion {

    static int mergeSort(int[] arr, int arrSize) {
        return mergeSort(arr, 0, arrSize - 1);
    }

    static int mergeSort(int[] arr, int left, int right) {
        if (left >= right)
            return 0;
        int invCount = 0;
        int mid = ((right - left) / 2) + left;

        invCount += mergeSort(arr, left, mid);
        invCount += mergeSort(arr, mid + 1, right);

        invCount += merge(arr, left, mid + 1, right);

        return invCount;
    }

    static int merge(int[] arr, int left, int mid, int right) {
        int invCount = 0;
        int[] temp = new int[arr.length];
        int i = left;
        int j = mid+1;
        int k = left;
        while ((i <= mid) && (j <= right)) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
                // the reason to put mid-i is take example of  [1,3,5] [2,4,6]
                // left is 0 and right is mid at start
                // when i=1 and j=0 (value 3 and 2) we see an inversion, since
                // the first part is sorted and values after i=1(3) will be greater than j=0(2)
                // so we consider all elements after 3 as inversions
                invCount += mid - i + 1;
            }
        }

        while (i <= mid - 1)
            temp[k++] = arr[i++];
        while (j <= right)
            temp[k++] = arr[j++];

        for (i = left; i <= right; i++)
            arr[i] = temp[i];

        return invCount;
    }

    public static void main(String[] args) {
        //int arr[] = new int[] { 4, 6, 2, 1, 9, 7 };
        int arr[] = new int[]{5, 1, 4, 2};
        System.out.println("Number of inversions are " + mergeSort(arr, arr.length));
    }

    //https://leetcode.com/problems/check-if-array-is-sorted-and-rotated/editorial/
    public boolean check(int[] nums) {
        int n = nums.length;
        if (n <= 1) return true;

        int inversionCount = 0;

        // For every pair, count the number of inversions.
        for (int i = 1; i < n; ++i) {
            if (nums[i] < nums[i - 1]) {
                ++inversionCount;
                if (inversionCount > 1) return false;
            }
        }

        // Also check between the last and the first element due to rotation
        if (nums[0] < nums[n - 1]) {
            ++inversionCount;
        }

        return inversionCount <= 1;
    }
}
