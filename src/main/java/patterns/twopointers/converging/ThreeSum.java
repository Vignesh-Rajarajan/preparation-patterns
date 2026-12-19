package patterns.twopointers.converging;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Problem: Solve three-number sum problems on an array.
 *
 * Method: threeSum()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Iterate i, j, k over three nested loops with i < j < k.
 *  - Check nums[i] + nums[j] + nums[k] == 0.
 *  - Store sorted triplets in a set to remove duplicates.
 * Time: O(n^3), Space: O(n)
 * Why not enough: cubic; sorting plus two pointers is O(n^2) and avoids the dedupe set.
 * Approach 1: Sort + Two Pointers
 * Algorithm:
 *  - Sort nums; for each i (skipping duplicate values) set sum = -nums[i], left = i + 1, right = nums.length - 1.
 *  - If nums[left] + nums[right] == sum, add the triplet, move both pointers and skip duplicates.
 *  - If the pair sum is smaller than sum do left++.
 *  - If the pair sum is larger than sum do right--.
 * Time: O(n^2), Space: O(1) extra
 *
 * Method: threeSumClosest()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Use three nested loops over all index triples.
 *  - Track the sum with the smallest absolute difference to target.
 * Time: O(n^3), Space: O(1)
 * Why not enough: cubic; sorted two pointers give O(n^2).
 * Approach 2: Sort + Two Pointers (Closest)
 * Algorithm:
 *  - Sort nums and set initialSum = nums[0] + nums[1] + nums[n - 1] as the best sum.
 *  - For each i, set j = i + 1 and k = nums.length - 1 and compute sum = nums[i] + nums[j] + nums[k].
 *  - If sum > target do k-- (skip duplicates); otherwise do j++ (skip duplicates).
 *  - Update initialSum when |target - sum| is smaller than |target - initialSum|.
 *  - Return initialSum.
 * Time: O(n^2), Space: O(1) extra
 *
 * Follow-ups / Watch out:
 *  - Skip duplicates for i, left and right to avoid repeated triplets.
 *  - Fewer than three numbers returns an empty list.
 *  - k-Sum generalisation: reduce recursively to 2-sum, O(n^(k-1)).
 *  - Closest variant: return immediately when the sum equals the target exactly.
 *  - Use long if sums can overflow.
 */
public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        if (nums == null || nums.length == 0) return Collections.emptyList();

        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (i == 0 || (nums[i] != nums[i - 1])) {

                int left = i + 1;
                int right = nums.length - 1;
                int sum = -nums[i];
                while (left < right) {
                    if (nums[left] + nums[right] == sum) {

                        result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                        left++;
                        right--;
                        while (left < right && nums[left] == nums[left - 1]) left++;
                        while (left < right && nums[right] == nums[right + 1]) right--;
                    } else if (nums[left] + nums[right] < sum) {
                        left++;
                    } else if (nums[left] + nums[right] > sum) {
                        right--;
                    }
                }
            }
        }

        return result;
    }

    public int threeSumClosest(int[] nums, int target) {

        Arrays.sort(nums);
        int initialSum = nums[0] + nums[1] + nums[nums.length - 1];
        for (int i = 0; i < nums.length - 2; i++) {

            int j = i + 1;
            int k = nums.length - 1;

            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];

                if (sum > target) {
                    k--;
                    while (j < k && nums[k] == nums[k + 1]) k--;
                } else {
                    j++;
                    while (j < k && nums[k] == nums[j - 1]) j++;
                }

                if (Math.abs(target - sum) < Math.abs(target - initialSum)) {
                    initialSum = sum;
                }
            }
        }

        return initialSum;
    }
}