package patterns.arraymatrix;

/**
 * https://www.geeksforgeeks.org/minimum-distance-between-two-occurrences-of-maximum/
 * Problem: Find the minimum distance between two occurrences of the maximum element.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Find the maximum element in a first pass.
 *  - For every pair i < j with arr[i] == max and arr[j] == max, compute j - i.
 *  - Keep the smallest distance.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; the last index of the running maximum is all we need.
 *
 * Approach 2: Single Pass tracking Maximum and its Last Index
 * Algorithm:
 *  - Start with maximumElement = arr[0], index = 0 and minDist = n.
 *  - If arr[i] == maximumElement, update minDist = Math.min(minDist, i - index) and index = i.
 *  - If arr[i] > maximumElement, set it as the new maximum, reset minDist = n and index = i.
 *  - Return minDist - 1 (number of elements strictly between the two occurrences).
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Maximum appearing only once: there is no pair, so the result is undefined; clarify (often -1).
 *  - Check whether the problem wants the index difference or the count of elements between them (the code returns minDist - 1 for the latter).
 *  - Negative numbers: initialise the maximum from arr[0], not 0.
 */
class MinimumIndexDistanceOfMaximumNumbers {

    static int minDistance(int arr[], int n) {
        int maximumElement = arr[0];
        int minDist = n;
        int index = 0;

        for (int i = 1; i < n; i++) {
            if (maximumElement == arr[i]) {
                minDist = Math.min(minDist, (i - index));
                index = i;
            } else if (maximumElement < arr[i]) {
                maximumElement = arr[i];
                minDist = n;
                index = i;
            }
        }
        return minDist - 1;
    }

    public static void main(String[] args) {
        int arr[] = { 6, 3, 1, 3, 6, 5, 4, 1 };
        int n = arr.length;
        System.out.print("Minimum distance = " + minDistance(arr, n));
    }
}