package patterns.dp.lis;

import java.util.*;

// https://leetcode.com/problems/largest-divisible-subset/
/**
 * https://leetcode.com/problems/largest-divisible-subset/
 *
 * Problem: Return the largest subset of nums where every pair is divisible one by the other.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recurse over the numbers, keeping the last chosen element.
 *  - Include nums[i] only if it divides, or is divisible by, the last chosen element.
 *  - Skip it otherwise or by choice.
 *  - Track the largest subset built.
 * Time: O(2^n), Space: O(n) recursion stack
 * Why not enough: exponential; sorting makes divisibility transitive so an O(n^2) LIS-style DP works.
 *
 * Approach 2: LIS-style DP with subset reconstruction
 * Algorithm:
 *  - Sort nums; state lis[i] = size of the largest divisible subset ending at nums[i]; base case lis[i] = 1, map[i] = [nums[i]].
 *  - For each j < i with nums[i] % nums[j] == 0 (or the reverse) and lis[j] + 1 > lis[i], set lis[i] = lis[j] + 1.
 *  - Rebuild map.get(i) as map.get(j) plus nums[i].
 *  - Track maxLength; return a map entry whose size equals maxLength.
 * Time: O(n^2 * L) (L = subset size copy), Space: O(n^2)
 *
 * Follow-ups / Watch out:
 *  - Sorting is essential: divisibility is then transitive along the chain, so only the last element needs checking.
 *  - Store parent indices instead of full lists to cut the memory from O(n^2) to O(n).
 *  - Duplicates cannot both be used (a number divides itself but the set has distinct elements by problem statement).
 *  - Several answers may exist; any maximum subset is accepted.
 */
public class LargestDivisibleSubset {

    /**
     * if a%b==0 means a>b, if b>a then the ans is b itself
     * inorder to have that we need to sort the array in increasing order
     */
    public List<Integer> largestDivisibleSubset(int[] nums) {
        int n = nums.length;
        Map<Integer, List<Integer>> map = new HashMap<>();
        Arrays.sort(nums);
        int[] lis = new int[n];
        Arrays.fill(lis, 1);
        for (int i = 0; i < n; i++) {
            map.computeIfAbsent(i, x -> new ArrayList<>()).add(nums[i]);
        }

        int maxLength = -1;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] % nums[j] == 0 || nums[j] % nums[i] == 0) {
                    if (lis[j] + 1 > lis[i]) {
                        lis[i] = lis[j] + 1;
                        map.get(i).clear();
                        map.get(i).addAll(map.get(j));
                        map.get(i).add(nums[i]);
                    }
                }
            }

            maxLength = Math.max(maxLength, lis[i]);

        }

        for (int key : map.keySet()) {
            if (map.get(key).size() == maxLength) {
                return new ArrayList<>(map.get(key));
            }
        }

        return new ArrayList<>();
    }
}