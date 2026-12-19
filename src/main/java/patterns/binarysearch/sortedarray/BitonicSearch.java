package patterns.binarysearch.sortedarray;

/* A Bitonic Sequence is a sequence of numbers which is first strictly increasing then after a point strictly decreasing.*/

interface MountainArray {
    public int get(int index);

    public int length();
}

/**
 * Problem: Collection of bitonic / mountain / peak array problems solved with binary search.
 *
 * Method: validMountainArray()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Check arr.length >= 3, then walk i while arr[i] < arr[i+1] to climb to the peak.
 *  - Fail if the peak is index 0 or n-1.
 *  - Walk down while arr[i] > arr[i+1] and return true only if i reaches n-1.
 * Time: O(n), Space: O(1)
 * Why not enough: the answer is a linear scan; binary search only helps locate the peak, verification is still O(n).
 *
 * Approach 2: Binary Search for Peak + Verification
 * Algorithm:
 *  - Binary search with left/right/mid to locate a peak where arr[mid-1] < arr[mid] > arr[mid+1].
 *  - If arr[mid] < arr[mid+1] move left = mid + 1, else right = mid - 1.
 *  - If no peak was found return false.
 *  - Verify strictly increasing up to peak and strictly decreasing after it.
 * Time: O(n), Space: O(1)
 *
 * Method: findPeakElement()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate i from 0 to n-1.
 *  - Treat out-of-range neighbors as negative infinity.
 *  - Return i if nums[i] > nums[i-1] and nums[i] > nums[i+1].
 * Time: O(n), Space: O(1)
 * Why not enough: O(n) is too slow when O(log n) is required.
 *
 * Approach 2: Binary Search on Neighbors
 * Algorithm:
 *  - Compute mid and return it if it is greater than both neighbors (edges treated as smaller).
 *  - If the slope is rising (nums[mid] < nums[mid+1]) set left = mid + 1.
 *  - Otherwise set right = mid - 1; return -1 if nothing is found.
 * Time: O(log n), Space: O(1)
 *
 * Method: peakIndexInMountainArray()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate i from 1 to n-2.
 *  - Return i as soon as arr[i] > arr[i+1] (first descent).
 * Time: O(n), Space: O(1)
 * Why not enough: the mountain shape allows O(log n) by comparing arr[mid] with arr[mid+1].
 *
 * Approach 2: Binary Search on Slope
 * Algorithm:
 *  - Compute mid; return it if arr[mid] > arr[mid-1] and arr[mid] > arr[mid+1].
 *  - If arr[mid] > arr[mid-1] the peak is to the right so left = mid + 1.
 *  - Otherwise right = mid.
 * Time: O(log n), Space: O(1)
 *
 * Method: findInMountainArray()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Scan every index i from 0 to n-1 calling get(i).
 *  - Return the first i with get(i) == target, else -1.
 * Time: O(n), Space: O(1)
 * Why not enough: each get() call is limited/costly, so O(n) calls exceed the allowed budget.
 *
 * Approach 2: Peak Search + Two Binary Searches
 * Algorithm:
 *  - Find peak with left < right: if get(mid) < get(mid+1) left = mid + 1, else right = mid.
 *  - Binary search the ascending part [0, peak] for target.
 *  - If not found, binary search the descending part [peak, n-1] with reversed comparisons.
 *  - Return the index found, else -1.
 * Time: O(log n), Space: O(1)
 *
 * Method: longestMountain()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every start index i, walk up while A[j] < A[j+1].
 *  - If it climbed, walk down while A[j] > A[j+1].
 *  - If both climbed and descended, update the max length of i..j.
 * Time: O(n^2), Space: O(1)
 * Why not enough: restarting from every index repeats work; expanding only around peaks is O(n).
 *
 * Approach 2: Expand Around Peak
 * Algorithm:
 *  - For each i in 1..n-2, check if A[i] is a peak (greater than both neighbors).
 *  - Expand left while A[left-1] < A[left] and right while A[right+1] < A[right].
 *  - Update ans = max(ans, right - left + 1).
 * Time: O(n), Space: O(1)
 *
 * Method: findPeakGrid()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate over every cell (i, j) of the matrix.
 *  - Compare it with up, down, left, right neighbors (out of bounds counts as -1).
 *  - Return [i, j] for the first cell greater than all neighbors.
 * Time: O(m * n), Space: O(1)
 * Why not enough: O(m * n) ignores that a peak can be found by halving the columns.
 *
 * Approach 2: Binary Search on Columns
 * Algorithm:
 *  - Binary search over columns with left/right and mid.
 *  - Use getMaxElementRow() to find maxRow, the row of the largest element in column mid.
 *  - If mat[maxRow][mid] beats prev and next, return {maxRow, mid}.
 *  - If it is smaller than next set left = mid + 1, else right = mid - 1.
 * Time: O(m log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - findPeakElement: the code returns -1 for no peak, but a peak always exists; also clarify nums[i] != nums[i+1] is guaranteed, otherwise plateaus break the slope logic.
 *  - validMountainArray/peakIndexInMountainArray: arrays shorter than 3 and strictly monotonic arrays (peak at an end) are invalid mountains; mid-1 / mid+1 can go out of bounds at the edges.
 *  - findInMountainArray: minimize get() calls (cache get(mid) in a variable) and search the ascending side first so the smallest index wins.
 *  - findPeakGrid: why searching the max of the middle column is safe, and the O(m + n) or O(n log m) alternatives; Fixed: right now starts at mat[0].length - 1 so mid can never index past the last column.
 */
public class BitonicSearch {

    /**
     * <a href="https://leetcode.com/problems/valid-mountain-array/">...</a>
     *
     * @param arr
     * @return
     */
    public boolean validMountainArray(int[] arr) {
        int left = 0;
        int right = arr.length;
        int peak = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            System.out.println("mid: " + mid);
            if (mid > 0 && arr[mid] > arr[mid - 1] && mid < arr.length - 1 && arr[mid + 1] < arr[mid]) {
                peak = mid;
                break;
            }

            if (mid < arr.length - 1 && arr[mid] < arr[mid + 1]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        if (peak == -1)
            return false;
        for (int i = 0; i < peak; i++) {
            if (arr[i] >= arr[i + 1])
                return false;
        }
        // peak to n - 1
        for (int i = peak; i < arr.length - 1; i++) {
            if (arr[i] <= arr[i + 1])
                return false;
        }
        return true;
    }

    //https://leetcode.com/problems/find-peak-element
    public int findPeakElement(int[] nums) {
        //if(nums.length)
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            if ((mid == 0 || nums[mid - 1] < nums[mid]) && (mid == nums.length - 1 || nums[mid + 1] < nums[mid])) {
                return mid;
            } else if (mid == 0 || nums[mid - 1] < nums[mid] && nums[mid + 1] > nums[mid]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    //https://leetcode.com/problems/peak-index-in-a-mountain-array/description/
    public int peakIndexInMountainArray(int[] arr) {

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] > arr[mid - 1] && (arr[mid] > arr[mid + 1] || mid == arr.length - 1)) {
                return mid;
            }
            if (arr[mid] > arr[mid - 1]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return -1;
    }

    //https://leetcode.com/problems/find-in-mountain-array/
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int left = 0;
        int n = mountainArr.length();
        int right = n - 1;
        int peak = 0;
        int mid = 0;
        while (left < right) {
            mid = (left + right) / 2;
            if (mountainArr.get(mid) < mountainArr.get(mid + 1)) {
                left = mid + 1;

            } else {
                right = mid;
            }
        }
        peak = left;
        left = 0;
        right = peak;

        while (left <= right) {
            mid = (left + right) / 2;
            if (mountainArr.get(mid) < target) {
                left = mid + 1;
            } else if (mountainArr.get(mid) > target) {
                right = mid - 1;
            } else {
                return mid;
            }
        }

        left = peak;
        right = n - 1;

        while (left <= right) {
            mid = (left + right) / 2;
            if (mountainArr.get(mid) > target) {
                left = mid + 1;
            } else if (mountainArr.get(mid) < target) {
                right = mid - 1;
            } else {
                return mid;
            }
        }

        return -1;

    }

    //https://leetcode.com/problems/longest-mountain-in-array
    // O(N) solution is fine for this constraint
    public int longestMountain(int[] A) {
        if (A == null || A.length < 3)
            return 0;
        int ans = 0;
        for (int i = 1; i < A.length - 1; i++) {
            if (A[i] > A[i - 1] && A[i] > A[i + 1]) {  // i is a peak
                int left = i - 1;    // find leftmost of the peak
                while (left > 0 && A[left - 1] < A[left])
                    left--;

                int right = i + 1;  // find rightmost of the peak
                while (right < A.length - 1 && A[right + 1] < A[right])
                    right++;

                ans = Math.max(ans, right - left + 1);  // get the width using left and rightmost

            }
        }
        return ans;
    }

    //https://leetcode.com/problems/find-peak-element-ii/
    // https://youtu.be/nGGp5XBzC4g
    public int[] findPeakGrid(int[][] mat) {

        int left = 0;
        int right = mat[0].length - 1;
        int m = mat.length;
        //In this scenario, we'll employ binary search within the columns of the matrix.
        // Since the peak element is guaranteed to exist in one of the columns,
        // our search range will span from 0 to M, where M represents the total number of columns.
        int n = mat[0].length;
        while (left <= right) {
            int mid = (left + right) / 2;
            //Find the largest element in the ‘mid’ column: We will use the function findMaxIndex()
            // to find the largest element of the mid-th column and the function will return the row number
            int maxRow = getMaxElementRow(mat, mid);

            int prev = mid - 1 >= 0 ? mat[maxRow][mid - 1] : -1;
            int next = mid + 1 < n ? mat[maxRow][mid + 1] : -1;

            //If matrix[maxRowIndex][mid] > matrix[maxRowIndex][mid-1] && matrix[maxRowIndex][mid] > matrix[maxRowIndex][mid+1]:
            // This means matrix[maxRowIndex][mid] is the peak element. So, we will return its location
            if (mat[maxRow][mid] > prev && mat[maxRow][mid] > next) {
                return new int[]{maxRow, mid};
            }
            //For example, if matrix[i][j-1] is greater than the chosen largest element matrix[i][j],
            // we can conclude that matrix[i][j-1] is also greater than all the elements of the j-th column.
            // This is because matrix[i][j] is the largest element of j-th column.
            // Thus matrix[i][j-1] is now more likely to be the peak element.
            // The logic is also applied to matrix[i][j+1]. This is how the elimination is working.
            if (mat[maxRow][mid] < next) {

                left = mid + 1;
            } else {
                //If matrix[maxRowIndex][mid] < matrix[maxRowIndex][mid-1]: As we are in the right half of the peak element,
                // we have to eliminate this right half (i.e. high = mid-1). Because our peak element appears somewhere on the left side.
                right = mid - 1;
            }
        }

        return new int[]{-1, -1};

    }

    public int getMaxElementRow(int[][] mat, int col) {

        int rowNum = -1;
        int maxElem = Integer.MIN_VALUE;
        for (int i = 0; i < mat.length; i++) {
            //Although every element of the selected column might be a peak element,
            // the largest number has always the highest possibility of being one.
            // That is why, to reduce the checking operation, we are selecting the largest number.
            if (mat[i][col] > maxElem) {
                maxElem = mat[i][col];
                rowNum = i;
            }
        }

        return rowNum;
    }
}