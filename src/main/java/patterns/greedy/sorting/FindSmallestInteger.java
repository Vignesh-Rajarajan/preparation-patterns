package patterns.greedy.sorting;

import java.util.Arrays;

/**
 * https://www.geeksforgeeks.org/find-smallest-value-represented-sum-subset-given-array/
 * Given a sorted array (sorted in non-decreasing order) of positive numbers,
 * find the smallest positive integer value
 * that cannot be represented as sum of elements of any subset of given set.
 * Expected time complexity is O(n).
 *
 *
 */
/**
 * https://www.geeksforgeeks.org/find-smallest-value-represented-sum-subset-given-array/
 * Problem: Find the smallest positive integer that cannot be represented as a subset sum of the array.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate all subset sums.
 *  - Starting from 1 find the first positive integer missing from the set of sums.
 * Time: O(2^n), Space: O(2^n)
 * Why not enough: exponential; sorted prefix argument gives the answer in O(n log n).
 *
 * Approach 2: Sort + Greedy
 * Algorithm:
 *  - Sort arr and set res = 1.
 *  - Loop i while arr[i] <= res (all sums below res are formable).
 *  - Add arr[i] to res, extending the formable range.
 *  - Return res when the loop stops.
 * Time: O(n log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Invariant: if all sums in [1, res - 1] are formable and arr[i] <= res, then [1, res + arr[i] - 1] are formable.
 *  - Requires sorted input; unsorted arrays break the argument.
 *  - Edge cases: no 1 in the array (answer 1), duplicates of 1, overflow of res for large inputs (use long).
 *  - Elements are assumed positive.
 */
class FindSmallestInteger {
    int findSmallest(int[] arr) {
        int res = 1;

        // Sort the array
        Arrays.sort(arr);

        // Traverse the array and increment 'res' if arr[i] is
        // smaller than or equal to 'res'.
        for (int i = 0; i < arr.length && arr[i] <= res; i++) {
            res += arr[i];
        }

        return res;
    }
}