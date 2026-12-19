package patterns.arraymatrix;

/**
 * https://www.geeksforgeeks.org/maximum-difference-between-two-elements/
 * Problem: Find max arr[j] - arr[i] such that j > i.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate i from 0 to n-2.
 *  - For each i, iterate j from i+1 to n-1.
 *  - Track maxDiff = Math.max(maxDiff, arr[j] - arr[i]).
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; one pass keeping the running minimum suffices.
 *
 * Approach 2: Single Pass tracking Minimum
 * Algorithm:
 *  - Start with minElement = arr[0] and maxDiff = 0.
 *  - For each i from 1 to arr_size-1, if arr[i] - minElement > maxDiff, update maxDiff.
 *  - If arr[i] < minElement, update minElement = arr[i].
 *  - Return maxDiff.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Strictly decreasing array: the code returns 0 here, but some versions expect a negative (or -1); clarify the requirement.
 *  - Same as best time to buy and sell stock once; the k-transactions version needs DP.
 *  - Overflow: arr[i] - minElement can overflow int for extreme values; use long if the range is unbounded.
 */
class MaximumDifference {

    static int maxDiff(int arr[], int arr_size) {
        int maxDiff = 0;
        int minElement = arr[0];
        for (int i = 1; i < arr_size; i++) {
            if (arr[i] - minElement > maxDiff) {
                maxDiff = arr[i] - minElement;
            }
            if (arr[i] < minElement) {
                minElement = arr[i];
            }
        }
        return maxDiff;
    }

    public static void main(String[] args) {
        int arr[] = { 2, 4, 1, 3, 10, 8, 5 };
        System.out.println("Maximum difference is " + maxDiff(arr, arr.length));
    }
}