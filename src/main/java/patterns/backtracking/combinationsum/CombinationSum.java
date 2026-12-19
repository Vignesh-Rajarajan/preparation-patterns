package patterns.backtracking.combinationsum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * https://leetcode.com/problems/combination-sum/
 * Problem: Collection of combination problems: combination sum I/II/III/IV and k-combinations of 1..n.
 *
 * Method: combinationSum()
 * Approach 1: Brute Force: enumerate counts (not implemented here)
 * Algorithm:
 *  - Compute the maximum count of each candidate: target / candidate.
 *  - Enumerate every combination of counts for all candidates (nested loops / odometer).
 *  - Keep combinations whose weighted sum equals target.
 * Time: O(prod(target / c_i + 1)), Space: O(n)
 * Why not enough: it does not stop when the partial sum exceeds target.
 *
 * Approach 2: Backtracking (reuse allowed)
 * Algorithm:
 *  - In combinationSumUtil, return if target < 0; add a copy of tempList to result when target == 0.
 *  - For i from start, skip candidates[i] if target - candidates[i] < 0, else add it.
 *  - Recurse with target - candidates[i] and the same index i (unlimited reuse).
 *  - Remove the last element of tempList.
 * Time: O(2^t) for target t, Space: O(t)
 *
 * Method: combinationSum2()
 * Approach 1: Brute Force: all subsets (not implemented here)
 * Algorithm:
 *  - Generate all 2^n subsets of candidates.
 *  - Keep those whose sum equals target.
 *  - Deduplicate the results with a set after sorting each subset.
 * Time: O(2^n * n), Space: O(2^n)
 * Why not enough: it never prunes on the running sum and needs a set to remove duplicates.
 *
 * Approach 2: Sort + Backtracking (each used once)
 * Algorithm:
 *  - Sort candidates and call combinationSumUtil2.
 *  - Skip candidates[i] if i > start and candidates[i] == candidates[i - 1] to avoid duplicates.
 *  - Add candidates[i] and recurse with i + 1 and the reduced target.
 *  - Remove the last element to backtrack.
 * Time: O(2^n), Space: O(n)
 *
 * Method: combinationSum3()
 * Approach 1: Brute Force: all subsets (not implemented here)
 * Algorithm:
 *  - Generate all subsets of {1..9}.
 *  - Keep those of size k with sum n.
 * Time: O(2^9 * 9), Space: O(1)
 * Why not enough: it builds subsets of every size; DFS stops at size k or when the sum is exceeded.
 *
 * Approach 2: Backtracking on digits 1-9
 * Algorithm:
 *  - In combinationSumHelper, add a copy when sum == n and tempList.size() == k.
 *  - For i from start to 9, add i to sum and tempList.
 *  - Recurse with i + 1.
 *  - Subtract i from sum and remove the last element.
 * Time: O(C(9, k) * k), Space: O(k)
 *
 * Method: combine()
 * Approach 1: Brute Force: all subsets (not implemented here)
 * Algorithm:
 *  - Generate all 2^n subsets of 1..n.
 *  - Keep those of size k.
 * Time: O(2^n * n), Space: O(2^n)
 * Why not enough: it builds subsets of every size instead of only size k.
 *
 * Approach 2: Backtracking
 * Algorithm:
 *  - In dfs, add a copy of temp to res when temp.size() == k.
 *  - For i from start + 1 to n, add i to temp.
 *  - Recurse with start = i.
 *  - Remove the last element of temp.
 * Time: O(C(n, k) * k), Space: O(k)
 *
 * Method: combinationSum4BottomUp()
 * Approach 1: Brute Force: pure recursion (not implemented here)
 * Algorithm:
 *  - Plain recursion: f(target) = sum of f(target - num) over every num.
 *  - f(0) = 1 and f(negative) = 0.
 *  - Return f(target).
 * Time: O(n^target), Space: O(target)
 * Why not enough: it recomputes the same sub-targets exponentially often; dp (or memoization) stores each f(t) once.
 *
 * Approach 2: DP (counts permutations)
 * Algorithm:
 *  - Create dp[target + 1] with dp[0] = 1.
 *  - For each i from 1 to target (outer loop), iterate over every num in nums.
 *  - If i - num >= 0, add dp[i - num] to dp[i].
 *  - Return dp[target].
 * Time: O(target * n), Space: O(target)
 *
 * Method: combinationSum4()
 * Approach 3: Top-Down Memoization
 * Algorithm:
 *  - recursionHelper(nums, target, pos, cache) returns 1 if target == 0 and 0 when target < 0 or pos runs out.
 *  - Return cache[target] if already computed.
 *  - take = recursionHelper(target - nums[pos], 0) and skip = recursionHelper(target, pos + 1).
 *  - Store take + skip in cache[target] and return it.
 * Time: O(target * n), Space: O(target)
 *
 * Follow-ups / Watch out:
 *  - combinationSum: sort + break when candidate > target prunes more than continue; candidates are distinct and unlimited reuse is allowed.
 *  - combinationSum2: duplicates in input require sorting and the i > start skip, otherwise duplicate combinations appear.
 *  - combinationSum4 counts ordered sequences (permutations) while combinationSum lists unordered combinations; loop order in the DP matters.
 *  - Negative numbers or zero in candidates would cause infinite recursion in the reuse version; the target < 0 guard assumes positive values.
 *  - Note combinationSumUtil does not return after adding at target == 0; harmless only because every candidate > 0 makes later calls fail.
 */
public class CombinationSum {

    Integer[] cache;

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        if (candidates == null || candidates.length == 0) return Collections.emptyList();
        List<List<Integer>> result = new ArrayList<>();

        combinationSumUtil(candidates, target, result, new ArrayList<>(), 0);

        return result;

    }

    public void combinationSumUtil(int[] candidates, int target, List<List<Integer>> result, List<Integer> tempList, int start) {
        if (target < 0) return;
        if (target == 0) {
            result.add(new ArrayList<>(tempList));

        }

        for (int i = start; i < candidates.length; i++) {
            if (target - candidates[i] < 0) continue;
            tempList.add(candidates[i]);

            // The same repeated number may be chosen from candidates unlimited number of times.
            // ** that's the reason of using i not i+1 **
            combinationSumUtil(candidates, target - candidates[i], result, tempList, i);

            tempList.remove(tempList.size() - 1);
        }
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        if (candidates == null || candidates.length == 0) return Collections.emptyList();
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        combinationSumUtil2(candidates, target, result, new ArrayList<>(), 0);

        return result;
    }

    public void combinationSumUtil2(int[] candidates, int target, List<List<Integer>> result, List<Integer> tempList, int start) {
        if (target < 0) return;

        if (target == 0) {
            result.add(new ArrayList<>(tempList));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
//            when we should skip a number? not just it's the same as previous number,
//            but also when it's previous number haven't been added!
//            i > cur means cand[i - 1] is not added
//            to the path (you should know why if you understand the algorithm),
//            so if cand[i] == cand[i-1], then we shouldn't add cand[i].
//            This tricky is very smart.

            /**
             * i>start && candidates[i]==candidates[i-1] :
             *  when input is like 1,1,2,4,7,8 and target is 9
             *  the first iteration would run for all combinations starts with 1 ([1,1,7], [1,8])
             *  the next number i=1 also starts with one which will run again for all combinations
             *  candidates[i]==candidates[i-1] this will eliminate the duplicate combinations(another [1,8])
             */
            if (i > start && candidates[i] == candidates[i - 1]) continue;
            if (target - candidates[i] < 0) continue;
            tempList.add(candidates[i]);
            combinationSumUtil2(candidates, target - candidates[i], result, tempList, i + 1);
            tempList.remove(tempList.size() - 1);
        }
    }

    public int combinationSum4BottomUp(int[] nums, int target) {
        int[] dp = new int[target + 1];
        dp[0] = 1;

        // the difference with coin change is in coin change we see unique combination
        // so outer loop is coins i.e we start with coins, but here we care about
        // the number of permutations, so we start from target
        // if you treat the nums as coins then we have unlimited number of coins
        // that's the reason for the change in order
        // For e.g. the classic coin change will exclude {2,1,1} after considering {1,1,2} as a solution.
        /*
            Coin change-2
            for (int coin : coins) {
                for (int i = 1; i <= amount; i++) {
                    if (i >= coin) {
                    dp[i] += dp[i - coin];
                }
         */
        for (int i = 1; i <= target; i++) {
            for (int num : nums) {
                if (i - num >= 0) dp[i] += dp[i - num];
            }
        }
        //System.out.println(Arrays.toString(dp));
        return dp[target];
    }

    public int combinationSum4(int[] nums, int target) {
        return recursionHelper(nums, target, 0, new Integer[target + 1]);
    }

    private int recursionHelper(int[] nums, int target, int pos, Integer[] cache) {
        if (pos == nums.length || target <= 0) {
            return (target == 0) ? 1 : 0;
        }

        if (cache[target] != null) {
            return cache[target];
        }

        int take = recursionHelper(nums, target - nums[pos], 0, cache);
        int skip = recursionHelper(nums, target, pos + 1, cache);

        return cache[target] = take + skip;
    }

    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        combinationSumHelper(k, n, new ArrayList<>(), result, 0, 1);
        return result;
    }

    public void combinationSumHelper(int k, int n, List<Integer> tempList, List<List<Integer>> result, int sum, int start) {
        if (sum == n && tempList.size() == k) {
            result.add(new ArrayList<>(tempList));
            return;
        }

        for (int i = start; i <= 9; i++) {
            sum += i;
            tempList.add(i);
            combinationSumHelper(k, n, tempList, result, sum, i + 1);
            sum -= i;
            tempList.remove(tempList.size() - 1);
        }
    }

    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        dfs(res, temp, k, 0, n);
        return res;
    }

    public void dfs(List<List<Integer>> res, List<Integer> temp, int k, int start, int n) {
        if (temp.size() == k) {
            res.add(new ArrayList(temp));
            return;
        }
        for (int i = start + 1; i <= n; i++) {
            temp.add(i);
            dfs(res, temp, k, i, n);
            temp.removeLast();
        }
    }
}
