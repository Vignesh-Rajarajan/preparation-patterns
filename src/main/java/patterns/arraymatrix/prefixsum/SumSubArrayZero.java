package patterns.arraymatrix.prefixsum;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * https://www.geeksforgeeks.org/print-all-subarrays-with-0-sum/
 *
 * tricky sub array sum
 */


/**
 * Problem: Print all sub-arrays whose sum is zero.
 * https://www.geeksforgeeks.org/print-all-subarrays-with-0-sum/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate through the array with an index i from 0 to n-1.
 *  - For each i, extend j from i to n-1 while maintaining a running sum of arr[i..j].
 *  - If the running sum is 0, record the pair (i, j).
 * Time: O(n^2), Space: O(1) extra
 * Why not enough: it spends O(n^2) even when few zero-sum spans exist; a map of prefix sums finds them output-sensitively.
 *
 * Approach 2: Prefix Sum + Hash Map of Index Lists
 * Algorithm:
 *  - Iterate i, accumulating sum of arr.
 *  - If sum == 0, add Pair(0, i) to result.
 *  - If map has sum, every stored index in the list gives a zero-sum Pair(index + 1, i).
 *  - Append i to the list for sum and store it in map.
 * Time: O(n + k) where k is the number of zero-sum sub-arrays, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Existence only: keep a set of prefix sums (or seed with 0) and stop at the first repeat, O(n) with no lists.
 *  - Count only: store counts instead of index lists.
 *  - The output itself can be O(n^2) (e.g. all zeros), so the real time is output-bound.
 *  - Sum overflow and the "sum == 0 at i" case (a span starting at index 0) are easy to miss.
 */
public class SumSubArrayZero {

    private static class Pair {
        int first, second;

        Pair(int a, int b) {
            first = a;
            second = b;
        }

        public String toString() {
            return this.first + "--" + this.second;
        }
    }

    static ArrayList<Pair> findSubArrays(int[] arr, int n) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        ArrayList<Pair> result = new ArrayList<>();
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
            if (sum == 0)
                result.add(new Pair(0, i));
            List<Integer> al = new ArrayList<>();
            if (map.containsKey(sum)) {
                al = map.get(sum);
                for (Integer integer : al) {
                    result.add(new Pair(integer + 1, i));
                }
            }
            al.add(i);
            map.put(sum, al);
        }
        return result;
    }

    public static void main(String args[]) {
        int[] arr = {6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7};
        int n = arr.length;

        ArrayList<Pair> out = findSubArrays(arr, n);

        if (out.isEmpty())
            System.out.println("No subarray exists");
        else
            print(out);
    }

    static void print(ArrayList<Pair> out) {
        for (Pair p : out) {
            System.out.println("Subarray found from Index " + p.first + " to " + p.second);
        }
    }
}
