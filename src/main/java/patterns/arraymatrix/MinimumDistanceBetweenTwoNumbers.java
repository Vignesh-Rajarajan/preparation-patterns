package patterns.arraymatrix;

/*
https://www.geeksforgeeks.org/find-the-minimum-distance-between-two-numbers/

Given an unsorted array arr[] and two numbers x and y, find the minimum distance between x and y in arr[].
The array might also contain duplicates.
You may assume that both x and y are different and present in arr[].

Input: arr[] = {2, 5, 3, 5, 4, 4, 2, 3},
x = 3, y = 2
Output: Minimum distance between 3
and 2 is 1.
Explanation:3 is at index 7 and 2 is at
index 6, so the distance is 1
*/
/**
 * https://www.geeksforgeeks.org/find-the-minimum-distance-between-two-numbers/
 * Problem: In an unsorted array (duplicates allowed) find the minimum index distance between x and y.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate i from 0 to n-2.
 *  - For each i with arr[i] == x, scan j from i+1 to n-1 for arr[j] == y (and the symmetric case x after y).
 *  - Track minDist over all such pairs.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; remembering the last index of each value gives one pass.
 *
 * Approach 2: Single Pass tracking Last Seen Indices
 * Algorithm:
 *  - Keep xIndex and yIndex (last positions of x and y) and minDist = Integer.MAX_VALUE.
 *  - For each i, if arr[i] == x set xIndex = i; if arr[i] == y set yIndex = i.
 *  - When both are set, update minDist = Math.min(minDist, Math.abs(xIndex - yIndex)).
 *  - Return -1 if minDist was never updated, else minDist.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - If x == y, the one-pass code overwrites both indexes and never finds a distance; define the expected behaviour.
 *  - Repeated queries on the same array: precompute position lists per value and merge two sorted lists.
 *  - Neither value present: return -1 (not Integer.MAX_VALUE).
 */
class MinimumDistanceBetweenTwoNumbers {

    int minDist(int arr[], int n, int x, int y) {
        Integer xIndex = null;
        Integer yIndex = null;
        int minDist = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] == x) {
                xIndex = i;
            }
            if (arr[i] == y) {
                yIndex = i;
            }

            if (xIndex != null && yIndex != null) {
                minDist = Math.min(minDist, Math.abs(xIndex - yIndex));
            }
        }
        return minDist == Integer.MAX_VALUE ? -1 : minDist;
    }

    public static void main(String[] args) {
        MinimumDistanceBetweenTwoNumbers min = new MinimumDistanceBetweenTwoNumbers();
        int arr[] = {3, 5, 4, 2, 6, 5, 6, 6, 5, 4, 8, 3};
        int arr1[] = {3, 5, 4, 3, 1, 2, 4, 6, 5, 6, 6, 5, 4, 8, 3};
        int n = arr.length;
        int x = 3;
        int y = 6;

        System.out.println("Minimum distance between " + x + " and " + y + " is " + min.minDist(arr, n, x, y));
    }
} 
