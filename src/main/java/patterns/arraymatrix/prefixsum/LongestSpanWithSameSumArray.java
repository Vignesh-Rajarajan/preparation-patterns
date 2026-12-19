package patterns.arraymatrix.prefixsum;

import java.util.HashMap;
import java.util.Map;

/**
 * Given two binary arrays arr1[] and arr2[] of same size n.
 * Find length of the longest common span (i, j)
 * where j >= i such that arr1[i] + arr1[i+1] + …. + arr1[j] = arr2[i] + arr2[i+1] + …. + arr2[j].
 * <p>
 * Expected time complexity is Θ(n).
 * <p>
 * Input: arr1[] = {0, 1, 0, 0, 0, 0};
 * arr2[] = {1, 0, 1, 0, 0, 1};
 * Output: 4
 * The longest span with same sum is from index 1 to 4.
 * <p>
 * Input: arr1[] = {0, 1, 0, 1, 1, 1, 1};
 * arr2[] = {1, 1, 1, 1, 1, 0, 1};
 * Output: 6
 * The longest span with same sum is from index 1 to 6.
 */
/**
 * Problem: Given two binary arrays, find the longest span (i, j) where both arrays have the same sum.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate through the arrays with an index i from 0 to n-1.
 *  - For each i, extend j from i to n-1 while maintaining the running sums of arr1 and arr2.
 *  - If the two running sums are equal, update max_len with j - i + 1.
 * Time: O(n^2), Space: O(1)
 * Why not enough: expected Theta(n); the difference array reduces the check to a repeated prefix sum.
 *
 * Approach 2: Difference Array + Prefix Sum Hash Map
 * Algorithm:
 *  - Build arr[i] = arr1[i] - arr2[i]; equal sums over a span means arr sums to 0 there.
 *  - Iterate i, accumulating sum of arr.
 *  - If sum == 0, the whole prefix qualifies, so max_len = i + 1.
 *  - If sum is already in hM, update max_len = max(max_len, i - hM.get(sum)); else store hM.put(sum, i).
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Span length is i - firstIndex (exclusive of the first index), and the sum == 0 case covers spans starting at index 0.
 *  - Never overwrite an existing hash entry, the earliest index gives the longest span.
 *  - Arrays of different length are invalid; ask or validate n.
 *  - The same trick works for non-binary arrays, since it only needs the difference to be zero-sum.
 */
class LongestSpanWithSameSumArray {
    // Returns largest common subarray with equal
    // number of 0s and 1s
    static int longestCommonSum(int[] arr1, int[] arr2, int n) {
        // Find difference between the two
        int[] arr = new int[n];
        // the reason we take the difference is, the resultant array
        // will only contain 3 values 0,1,-1, checking for zero sum
        // on the resultant array means we get the longest span where elements are same
        for (int i = 0; i < n; i++)
            arr[i] = arr1[i] - arr2[i];

        // Creates an empty hashMap hM
        Map<Integer, Integer> hM = new HashMap<>();

        int sum = 0;     // Initialize sum of elements
        int max_len = 0; // Initialize result

        // Traverse through the given array
        for (int i = 0; i < n; i++) {
            // Add current element to sum
            sum += arr[i];

            // To handle sum=0 at last index
            if (sum == 0)
                max_len = i + 1;

            // If this sum is seen before,
            // then update max_len if required
            if (hM.containsKey(sum))
                max_len = Math.max(max_len, i - hM.get(sum));

            else // Else put this sum in hash table
                hM.put(sum, i);
        }
        return max_len;
    }


    public static void main(String args[]) {
       /* int[] arr1 = {0, 1, 0, 1, 1, 1, 1};
        int[] arr2 = {1, 1, 1, 1, 1, 0, 1};*/
        int arr1[] = {0, 1, 0, 0, 1, 1, 1, 0};
        int arr2[] = {1, 1, 1, 1, 1, 1, 0, 1};
        //{-1,0,-1,0,0,1,0}
        int n = arr1.length;
        System.out.println(longestCommonSum(arr1, arr2, n));
    }
}