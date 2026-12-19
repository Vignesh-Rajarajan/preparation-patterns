package patterns.backtracking.subsets;

import java.util.*;

/**
 * Problem: Generate all subsets (power set) of an array, including a version that handles duplicates.
 *
 * Method: subsets()
 * Approach 1: Brute Force: bitmask enumeration (not implemented here)
 * Algorithm:
 *  - Loop mask from 0 to 2^n - 1.
 *  - For each mask, include nums[i] whenever bit i is set.
 *  - Add the built list to the result.
 * Time: O(n * 2^n), Space: O(n * 2^n)
 * Why not enough: it is already optimal in output size; backtracking is the recursive formulation of the same idea and extends naturally to pruning variants.
 *
 * Approach 2: Backtracking
 * Algorithm:
 *  - In subSetGenerationUtil, add a copy of tempList to result at every call.
 *  - For i from start to nums.length-1, add nums[i] to tempList.
 *  - Recurse with start = i + 1, then remove the last element of tempList.
 * Time: O(n * 2^n), Space: O(n)
 *
 * Method: subsetsWithDup()
 * Approach 1: Brute Force: generate and dedupe (not implemented here)
 * Algorithm:
 *  - Generate all 2^n subsets by bitmask.
 *  - Sort each subset and insert it into a Set to remove duplicates.
 *  - Return the set as a list.
 * Time: O(n * 2^n), Space: O(n * 2^n)
 * Why not enough: it creates duplicates and pays for sorting and hashing every subset; skipping equal neighbours never generates them.
 *
 * Approach 2: Sort + Skip Duplicates
 * Algorithm:
 *  - Sort nums so equal values are adjacent.
 *  - In subsetsWithDupUtil, add a copy of tempList to result at every call.
 *  - In the loop, skip nums[i] if i > start and nums[i] == nums[i-1].
 *  - Otherwise add, recurse with i + 1, and remove the last element.
 * Time: O(n * 2^n), Space: O(n)
 *
 * Approach 3: HashSet per Level (dfs)
 * Algorithm:
 *  - Add a copy of curr to res at every call.
 *  - Keep a local HashSet visited for the current recursion level.
 *  - For i from index to n-1, only use nums[i] if visited.add(nums[i]) is true.
 *  - Recurse with i + 1 and remove the last element of curr.
 * Time: O(n * 2^n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Empty input returns [[]] (the empty subset is always included).
 *  - Iterative alternatives: bitmask over 2^n, or the cascading build where each element doubles the list.
 *  - With duplicates, sort first and skip equal neighbours at the same recursion depth; otherwise duplicate subsets appear.
 *  - Copy tempList before adding to result; adding the reference gives empty lists at the end.
 */
public class SubSets {

    public List<List<Integer>> subsets(int[] nums) {
        if(nums==null || nums.length==0) return Collections.emptyList();

        List<List<Integer>> result= new ArrayList<>();
        subSetGenerationUtil(nums, result, new ArrayList<>(), 0);
        return result;
    }

    public void  subSetGenerationUtil(int[] nums, List<List<Integer>> result,  List<Integer> tempList, int start){

        result.add(new ArrayList<>(tempList));

        for(int i=start;i<nums.length;i++){
            tempList.add(nums[i]);
            subSetGenerationUtil(nums, result, tempList, i+1);
            tempList.remove(tempList.size()-1);
        }

    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        if(nums==null || nums.length==0) return Collections.emptyList();

        List<List<Integer>> result= new ArrayList<>();
        Arrays.sort(nums);
        subsetsWithDupUtil(nums, result, new ArrayList<>(), 0);
        dfs(nums,0,result, new ArrayList<>());
        return result;
    }

    public void  subsetsWithDupUtil(int[] nums, List<List<Integer>> result, List<Integer> tempList, int start){
        result.add(new ArrayList<>(tempList));

        for(int i=start; i<nums.length; i++){
            if(i>start && nums[i]==nums[i-1]) continue;
            tempList.add(nums[i]);
            subsetsWithDupUtil(nums, result, tempList, i+1);
            tempList.remove(tempList.size()-1);
        }
    }

    private void dfs(int[] nums, int index, List<List<Integer>> res, List<Integer> curr){
        res.add(new ArrayList<>(curr));
        if(index == nums.length){
            return;
        }
        Set<Integer> visited = new HashSet<Integer>();
        for(int i = index; i < nums.length; i++){
            if(visited.add(nums[i])){
                curr.add(nums[i]);
                dfs(nums, i + 1, res, curr);
                curr.remove(curr.size() - 1);
            }
        }
    }

    public static void main(String[] args) {
        new SubSets().subsetsWithDup(new int[]{1,1,2,4});
    }
}

