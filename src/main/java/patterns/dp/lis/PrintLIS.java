package patterns.dp.lis;

import java.util.*;

// https://www.geeksforgeeks.org/problems/printing-longest-increasing-subsequence
/**
 * https://www.geeksforgeeks.org/problems/printing-longest-increasing-subsequence
 *
 * Problem: Return an actual longest increasing subsequence of nums.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every subsequence of nums (2^n).
 *  - Keep only those that are strictly increasing.
 *  - Return one with the maximum length.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: exponential; DP with predecessor info gives O(n^2).
 *
 * Approach 2: Tabulation with stored subsequences
 * Algorithm:
 *  - State: result[i] = LIS length ending at i; map[i] = the subsequence itself; base case result[i] = 1, map[i] = [nums[i]].
 *  - For j < i with nums[i] > nums[j] and result[j] + 1 > result[i]: result[i] = result[j] + 1.
 *  - Rebuild map[i] = copy of map[j] plus nums[i].
 *  - Track maximumSoFar and return a map entry whose size equals it.
 * Time: O(n^2 * L), Space: O(n * L)
 *
 * Follow-ups / Watch out:
 *  - Storing a full list per index costs O(n * L); store parent indices instead and walk back.
 *  - Several LIS can exist; clarify which one is returned (first found, lexicographically smallest, etc.).
 *  - O(n log n) reconstruction keeps index arrays along with the tails array.
 *  - Related: NumberOfLIS counts them instead of printing.
 */
public class PrintLIS {
    public List<Integer> longestIncreasingSubsequence(int n, int nums[]) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        int[] result = new int[nums.length];
        Arrays.fill(result, 1);
        int maximumSoFar = 1;
        for (int i = 0; i < n; i++) {
            map.computeIfAbsent(i, x -> new ArrayList<>()).add(nums[i]);
        }

        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j] && result[j] + 1 > result[i]) {
                    result[i] = result[j] + 1;
                    map.get(i).clear();
                    map.get(i).addAll(map.get(j));
                    map.get(i).add(nums[i]);

                }
            }
            maximumSoFar = Math.max(maximumSoFar, result[i]);
        }

        for (int key : map.keySet()) {
            if (map.get(key).size() == maximumSoFar) {
                return new ArrayList<>(map.get(key));
            }
        }

        return new ArrayList<>();
    }
}
