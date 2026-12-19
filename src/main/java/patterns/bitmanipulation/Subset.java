package patterns.bitmanipulation;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Return all subsets (the power set) of an array of distinct integers.
 *
 * Approach 1: Brute Force (Bitmask Enumeration)
 * Algorithm:
 *  - Iterate i from 0 to (1 << n) - 1; each i is a mask of chosen elements.
 *  - For each i, create an empty list in and iterate j from 0 to n-1.
 *  - If (i & (1 << j)) != 0, add nums[j] to in.
 *  - Add in to result and return result.
 * Time: O(n * 2^n), Space: O(n * 2^n)
 *
 * Follow-ups / Watch out:
 *  - Follow-up: array with duplicates (Subsets II) - sort then skip duplicates in backtracking; a bitmask enumeration would produce duplicate subsets.
 *  - Edge: empty array returns [[]]; the bitmask approach limits n to about 30 (1 << n overflow for int).
 *  - Variation: only subsets of size k or with a given sum - backtracking with pruning beats full enumeration.
 *  - Order of output differs between bitmask and DFS backtracking; check what the interviewer expects.
 */
public class Subset {

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        int n=nums.length;
        /*

         Iteration 1: num = 0 (000 in binary), loop skips.
         Iteration 2: num = 1 (001), subset = [1].
         Iteration 3: num = 2 (010), subset = [2].
         Iteration 4: num = 3 (011), subset = [1, 3].
         Iteration 5: num = 4 (100), subset = [3].
         Iteration 6: num = 5 (101), subset = [2, 3].
         Iteration 7: num = 6 (110), subset = [1, 2].
         Iteration 8: num = 7 (111), subset = [1, 2, 3].
         */
        for (int i = 0; i < (1 << n); i++) {
            ArrayList<Integer> in = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                // For i = 5 (101) and j = 0:
                //(1 << 0) is 001
                //5 & 1 is 1 (non-zero), so include first element
                //For i = 5 (101) and j = 1:
                //(1 << 1) is 010
                //5 & 2 is 0 (zero), so skip second element
                //For i = 5 (101) and j = 2:
                //(1 << 2) is 100
                //5 & 4 is 4 (non-zero), so include third element
                if ((i & (1 << j)) != 0) {
                    in.add(nums[j]);
                }
            }
            result.add(in);
        }

        return result; // total complexity: n.2^n
    }
}
