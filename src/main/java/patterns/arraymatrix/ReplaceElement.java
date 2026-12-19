package patterns.arraymatrix;

//https://leetcode.com/problems/replace-elements-with-greatest-element-on-right-side/
// tricky
/**
 * https://leetcode.com/problems/replace-elements-with-greatest-element-on-right-side/
 * Problem: Replace each element with the greatest element to its right and the last with -1.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each index i, scan j from i+1 to n-1 to find the maximum.
 *  - Set result[i] to that maximum.
 *  - Set the last element to -1.
 * Time: O(n^2), Space: O(1) extra
 * Why not enough: quadratic; a right-to-left running maximum is enough.
 *
 * Approach 2: Single Pass from Right
 * Algorithm:
 *  - If arr.length == 1 return [-1].
 *  - Start with nextBigger = arr[arr.length - 1] (greatest seen on the right).
 *  - For i from arr.length-2 down to 0, set result[i] = nextBigger and update nextBigger if arr[i] is larger.
 *  - Set result[arr.length - 1] = -1 and return result.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - In-place variant: overwrite arr itself while walking right to left, keeping the old value in a temp, O(1) extra space.
 *  - Single element array returns [-1]; empty array should be guarded.
 */
public class ReplaceElement {
    public int[] replaceElements(int[] arr) {
        if (arr.length == 1) {
            return new int[]{-1};
        }

        int[] result = new int[arr.length];
        int nextBigger = arr[arr.length - 1];
        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] > nextBigger) {
                result[i] = nextBigger;
                nextBigger = arr[i];
            } else {
                result[i] = nextBigger;
            }
        }

        result[arr.length - 1] = -1;

        return result;
    }
}
