package patterns.arraymatrix.cyclicsort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;


/**
 * https://www.geeksforgeeks.org/minimum-number-swaps-required-sort-array/
 * Method: minSwaps(int[] nums)
 * Problem: Minimum number of swaps required to sort the array.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each i from 0 to n-2, find the index of the minimum in nums[i..n-1].
 *  - If it is not at i, swap it into position i and increment swaps.
 *  - Return swaps.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; cycle counting in sorted order is O(n log n).
 *
 * Approach 2: Cycle Decomposition with Index Map
 * Algorithm:
 *  - Store each value's original index in a HashMap, then sort nums.
 *  - For each unvisited i not already in place (map.get(nums[i]) != i), walk the cycle with j = map.get(nums[j]) marking visited[j].
 *  - Count the cycle_size of each cycle.
 *  - Add cycle_size - 1 to ans for each cycle; return ans.
 * Time: O(n log n), Space: O(n)
 *
 * Method: minimumSwaps(int[] nums)
 * Problem: Same as above.
 *
 * Approach 1: Sort Pairs and Swap into Place
 * Algorithm:
 *  - Build Pair(idx, val) for every element and sort pairs by val.
 *  - For each position i, if pairs.get(i).idx == i continue.
 *  - Otherwise swap pairs.get(i) with the pair at index pairs.get(i).idx, do result++ and re-check the same i.
 *  - Return result.
 * Time: O(n log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Requires distinct elements; with duplicates the mapping to the sorted index is ambiguous and needs a stable tie-break.
 *  - Answer equals n minus number of cycles in the permutation to sorted order.
 *  - Variation: only swapping adjacent elements counts inversions instead.
 */
public class MinimumSwapSortArray {
    // Return the minimum number
    // of swaps required to sort the array
    public static int minSwaps(int[] nums) {
        int len = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < len; i++)
            map.put(nums[i], i);

        Arrays.sort(nums);

        // To keep track of visited elements. Initialize
        // all elements as not visited or false.
        boolean[] visited = new boolean[len];

        // Initialize result
        int ans = 0;
        List<List<Integer>> results = new ArrayList<>();
        for (int i = 0; i < len; i++) {
            List<Integer> temp = new ArrayList<>();
            // already swapped and corrected or
            // already present at correct pos
            if (visited[i] || map.get(nums[i]) == i)
                continue;

            int j = i, cycle_size = 0;
            while (!visited[j]) {
                visited[j] = true;

                // move to next node
                j = map.get(nums[j]); // nums is sorted now remember
                cycle_size++;
                temp.add(nums[j]);
            }

            // Update answer by adding current cycle.
            if (cycle_size > 0) {
                ans += (cycle_size - 1);
                if (cycle_size > 1) {
                    results.add(temp);
                }
            }
        }
        for (List<Integer> t : results) {
            System.out.println(Arrays.toString(t.toArray()));
        }
        return ans;
    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void swap(ArrayList<Pair> list, int i, int j) {
        Pair temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }

    /**
     * tricky sort
     */
    public static int minimumSwaps(int[] nums) {

        ArrayList<Pair> pairs = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            pairs.add(new Pair(i, nums[i]));
        }

        pairs.sort(Comparator.comparingInt(a -> a.val));
        int result = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i == pairs.get(i).idx) continue;

            result++;
            swap(pairs, pairs.get(i).idx, i);
            i -= 1;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(minSwaps(new int[]{10, 19, 6, 3, 5}) + " - " + minimumSwaps(new int[]{10, 19, 6, 3, 5}));
    }

    static class Pair {
        int idx;
        int val;

        public Pair(int idx, int val) {
            this.idx = idx;
            this.val = val;
        }
    }
}