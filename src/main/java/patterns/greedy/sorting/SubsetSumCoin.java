package patterns.greedy.sorting;

import java.util.Arrays;

/**
 * Problem: Find the smallest positive sum that cannot be formed from any subset of the array.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate all subset sums.
 *  - Starting from 1, find the first positive integer that is not a subset sum.
 * Time: O(2^n), Space: O(2^n)
 * Why not enough: exponential; sorted greedy does it in O(n log n).
 *
 * Approach 2: Sort + Greedy
 * Algorithm:
 *  - Sort arr and set res = 1 (smallest sum not yet formable).
 *  - For each arr[i], if arr[i] > res return res (gap found).
 *  - Otherwise all sums up to res - 1 plus arr[i] are formable, so res += arr[i].
 *  - Return res after the loop.
 * Time: O(n log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Invariant: sums [1, res - 1] are formable; arr[i] <= res extends the range to res + arr[i] - 1.
 *  - Array must be sorted first.
 *  - Edge cases: no coin of value 1 (answer 1), duplicates, overflow.
 *  - Compare with coin-change variants where this greedy does not apply.
 */
public class SubsetSumCoin {

    public static int sumCannotFormedBySubset(int[] arr) {
        int res = 1; // Initialize result

        // sort the input array
        Arrays.sort(arr);

        // Traverse the array and increment 'res' if arr[i] is
        // smaller than or equal to 'res'.
        for (int i = 0; i < arr.length; i++)
        {
            if(arr[i] > res){
                return res;
            }
            else{
                res+=arr[i];
            }
        }

        return res;
    }

    public static void main(String[] args) {
        System.out.println(sumCannotFormedBySubset(new int[]{2,9,1,2,7}));
    }
}
