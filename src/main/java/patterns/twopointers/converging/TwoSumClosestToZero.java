package patterns.twopointers.converging;

import java.util.Arrays;

/**
 * Problem: Find the pair of elements in an array whose sum is closest to zero.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate i from 0 to n-2.
 *  - For each i iterate j from i+1 to n-1.
 *  - Compute |arr[i] + arr[j]|.
 *  - Track the pair with the smallest absolute sum.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; sorting and converging pointers are O(n log n).
 *
 * Approach 2: Sort and Two Pointers
 * Algorithm:
 *  - Return if arr has fewer than 2 elements, then sort arr.
 *  - Set low = 0 and high = arr.length - 1 with min = Integer.MAX_VALUE.
 *  - If |arr[high] + arr[low]| < min, update min and remember the indices i and j; break if min == 0.
 *  - If arr[high] + arr[low] < 0 do low++; otherwise do high--.
 *  - Print the pair (arr[i], arr[j]).
 * Time: O(n log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Sorting loses original indices - store them if indices are required.
 *  - Return all pairs vs one pair: clarify tie handling.
 *  - Integer.MIN_VALUE makes Math.abs unsafe; prefer long.
 *  - Array with fewer than two elements has no answer.
 */
public class TwoSumClosestToZero {

    public static void main(String[] args) {
        Integer arr[] = {-6, -5, -3, 0, 2, 4, 9, 5};
        findPair(arr);

    }

    public static void findPair(Integer[] arr) {
        if (arr.length < 2) {
            return;
        }

        Arrays.sort(arr);

        int low = 0;
        int high = arr.length - 1;

        int min = Integer.MAX_VALUE;
        int i = 0;
        int j = 0;

        while (low < high) {
            if (Math.abs(arr[high] + arr[low]) < min) {
                min = Math.abs(arr[high] + arr[low]);
                i = low;
                j = high;
            }

            if (min == 0) {
                break;
            }

            if (arr[high] + arr[low] < 0) {
                low++;
            } else {
                high--;
            }
        }

        System.out.print("Pair found (" + arr[i] + ", " + arr[j] + ")");
    }
}
