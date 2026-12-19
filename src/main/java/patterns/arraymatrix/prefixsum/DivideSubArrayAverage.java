package patterns.arraymatrix.prefixsum;

/**
 * https://www.geeksforgeeks.org/divide-array-two-sub-arrays-averages-equal/
 *
 * Given an integer array, the task is to divide an integer array into
 * two sub-arrays to make their averages equal if possible.
 *
 * Input : arr[] = {1, 5, 7, 2, 0};
 * Output : (0  1) and (2  4)
 * Subarrays arr[0..1] and arr[2..4] have
 * same average.
 *
 * Input : arr[] = {4, 3, 5, 9, 11};
 * Output : Not possible
 */
/**
 * Problem: Divide an array into two contiguous sub-arrays with equal averages.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each split point i from 0 to n-2, loop over arr[0..i] to compute the left sum.
 *  - Loop over arr[i+1..n-1] to compute the right sum.
 *  - Compare the two averages by cross-multiplication.
 * Time: O(n^2), Space: O(1)
 * Why not enough: it recomputes both sums at every split; a running prefix sum gives them in O(1).
 *
 * Approach 2: Prefix Sum
 * Algorithm:
 *  - Compute the total sum of arr in one pass.
 *  - Iterate i from 0 to n-2, growing lsum with arr[i] and deriving rsum = sum - lsum.
 *  - Compare averages by cross-multiplying: lsum * (n - i - 1) == rsum * (i + 1) (avoids division).
 *  - If equal, print "found" and set found = true; otherwise print "Not found" at the end.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Cross-multiplied products can overflow int; use long for sums and products.
 *  - Both sub-arrays must be non-empty, hence i stops at n-2; n == 1 can never succeed.
 *  - If the two parts need not be contiguous (any subset split), the problem becomes a subset-sum style search.
 *  - Note the split points are all found, not only the first; return the indices instead of printing if asked.
 */
class DivideSubArrayAverage {

    static void findSubarrays(int arr[], int n) {
        int sum = 0;
        for (int i = 0; i < n; i++)
            sum += arr[i];

        boolean found = false;
        int lsum = 0;
        for (int i = 0; i < n - 1; i++) {
            lsum += arr[i];
            int rsum = sum - lsum;

            if (lsum * (n - i - 1) == rsum * (i + 1)) {
                System.out.println("found");
                found = true;
            }
        }

        // If no subarrays found
        if (!found) {
            System.out.println("Not found");
        }
    }

    public static void main(String[] args) {
        int[] arr = { 1, 5, 7, 2, 0 };
        int n = arr.length;
        findSubarrays(arr, n);
    }
}
