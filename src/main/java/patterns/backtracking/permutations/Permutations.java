package patterns.backtracking.permutations;

import java.util.*;

/**
 * https://leetcode.com/problems/permutations/
 */
/**
 * https://leetcode.com/problems/permutations/
 * Problem: Return all permutations of an array (and all unique permutations when duplicates exist).
 *
 * Method: permute()
 * Approach 1: Brute Force: all index tuples (not implemented here)
 * Algorithm:
 *  - Use n nested loops (or pick n indices) over positions 0..n-1.
 *  - Skip any selection with a repeated index.
 *  - Add the resulting arrangement to the result.
 * Time: O(n^n * n), Space: O(n)
 * Why not enough: n^n index tuples are enumerated while only n! are valid; the used[] array rejects repeats as early as possible.
 *
 * Approach 2: Backtracking with used[]
 * Algorithm:
 *  - In permuteUtils, when tempList.size() == nums.length add a copy to result.
 *  - Loop i over all indices, skipping those with used[i] true.
 *  - Mark used[i], add nums[i] to tempList, and recurse.
 *  - Unmark used[i] and remove the last element of tempList.
 * Time: O(n * n!), Space: O(n)
 *
 * Method: permuteUnique()
 * Approach 1: Brute Force: generate all and dedupe (not implemented here)
 * Algorithm:
 *  - Generate all n! permutations (ignoring duplicates).
 *  - Insert each into a Set<List<Integer>> to remove duplicates.
 *  - Return the set as a list.
 * Time: O(n * n!), Space: O(n * n!)
 * Why not enough: it creates duplicate permutations only to discard them; sorting and skipping equal neighbours never generates them.
 *
 * Approach 2: Sort + Skip Duplicates
 * Algorithm:
 *  - Sort nums so duplicates are adjacent.
 *  - In backtrack, skip i if used[i], or if nums[i] == nums[i-1] and !used[i-1].
 *  - Otherwise mark used[i], add nums[i] to tempList, and recurse.
 *  - Unmark used[i] and remove the last element.
 * Time: O(n * n!), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Input empty returns [[]] (one empty permutation) in LeetCode; confirm with the interviewer.
 *  - Without duplicates you can swap in place and avoid the used[] array and tempList copy.
 *  - Next-permutation gives an iterator-style, O(1)-space way to get the permutations in order.
 *  - Unique version must sort and skip when nums[i] == nums[i-1] && !used[i-1]; using used[i-1] instead keeps different but equivalent output order.
 */
public class Permutations {

    public List<List<Integer>> permute(int[] nums) {
        if (nums == null || nums.length == 0) return Collections.emptyList();
        List<List<Integer>> result = new ArrayList<>();
        permuteUtils(nums, result, new ArrayList<>(), new boolean[nums.length]);

        return result;
    }

    public void permuteUtils(int[] nums, List<List<Integer>> result, List<Integer> tempList, boolean[] used) {

        if (tempList.size() == nums.length) {
            result.add(new ArrayList<>(tempList));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
//            1 + (permutations of 2, 3, 4)
//
//            2 + (permutations of 1, 3, 4)
//
//            3 + (permutations of 1, 2, 4)
//
//            4 + (permutations of 1, 2, 3)
            if (used[i]) continue;
            used[i] = true;
            tempList.add(nums[i]);
            permuteUtils(nums, result, tempList, used);
            used[i] = false;
            tempList.removeLast();
        }
    }

    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(list, new ArrayList<>(), nums, new boolean[nums.length]);
        return list;
    }

    private void backtrack(List<List<Integer>> list, List<Integer> tempList, int[] nums, boolean[] used) {
        if (tempList.size() == nums.length) {
            list.add(new ArrayList<>(tempList));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            //[1, 1, 2][1, 2, 1][2, 1, 1]
            //[1, 2, 3][1, 3, 2][2, 1, 3][2, 3, 1][3, 1, 2][3, 2, 1]
            //Skip duplicates: if this value is same as previous,
            // AND the previous wasn't used in the CURRENT path, skip it.
            if (used[i] || i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue;
            used[i] = true;
            tempList.add(nums[i]);
            backtrack(list, tempList, nums, used);
            used[i] = false;
            tempList.remove(tempList.size() - 1);
        }

    }

}


