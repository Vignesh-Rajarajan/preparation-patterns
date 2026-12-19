package patterns.arraymatrix.prefixsum;

import java.util.HashMap;
import java.util.Map;
//https://leetcode.com/problems/binary-subarrays-with-sum/
// tricky revise
/**
 * Problem: Count non-empty sub-arrays of a binary array whose sum equals goal.
 * https://leetcode.com/problems/binary-subarrays-with-sum/
 *
 * Brute Force (all methods, not implemented here):
 *  - Iterate through the array with an index i from 0 to n-1.
 *  - For each i, extend j from i to n-1 while maintaining a running sum of nums[i..j].
 *  - Increment the count each time the running sum equals goal.
 *  - Time: O(n^2), Space: O(1)
 *  - Why not enough: n can be 3 * 10^4 and this rescans overlapping ranges; prefix sums and windows reuse work.
 *
 * Method: numSubarraysWithSum()
 * Approach 1: Prefix Sum + Hash Map
 * Algorithm:
 *  - Accumulate currSum over nums; if currSum == goal, count the prefix itself.
 *  - Look up freq for currSum - goal: each earlier prefix with that sum starts a valid sub-array.
 *  - Add freq.get(currSum - goal) to result.
 *  - Record currSum in freq and return result.
 * Time: O(n), Space: O(n)
 *
 * Method: numSubarraysWithSumOptimised()
 * Approach 2: Sliding Window with Prefix Zeros
 * Algorithm:
 *  - Expand end, adding nums[end] to currentSum.
 *  - While start < end and (nums[start] == 0 or currentSum > goal), shrink: count a leading zero in prefixZeros (reset to 0 on a 1) and advance start.
 *  - If currentSum == goal, add 1 + prefixZeros to totalCount.
 *  - Return totalCount.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - goal == 0: runs of zeros give n*(n+1)/2 sub-arrays; the sliding window needs care here, the hash map version handles it cleanly.
 *  - If the array may contain negatives, the sliding window breaks; only the prefix-sum hash map works.
 *  - Count can exceed int for long runs of zeros in huge arrays; consider long.
 *  - Variation: atMost(goal) - atMost(goal - 1) with a standard window.
 */
public class NumberOfSubArraysWithSum {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int currSum=0;
        int result = 0;
        Map<Integer,Integer> freq = new HashMap<>();

        for(int i: nums){
            currSum+=i;
            if(currSum == goal){
                result++;
            }
            //currSum - goal represents the sum we would need to have seen earlier
            // in the array to have a subarray that adds up to goals
            //Let's say goal is 3, and we're iterating through the array. At some point, currSum is 5.
            // Then, currSum - goal would be 2. This means that if we've seen a sum of 2 before,
            // then the subarray between that point and the current point adds up to 3 (because 5 - 2 = 3).
            if(freq.containsKey(currSum - goal)){
                result+=freq.get(currSum - goal);
            }

            freq.put(currSum,freq.getOrDefault(currSum,0)+1);
        }

        return result;
    }

    public int numSubarraysWithSumOptimised(int[] nums, int goal) {
        int start = 0;
        int prefixZeros = 0;
        int currentSum = 0;
        int totalCount = 0;

        for (int end = 0; end < nums.length; end++) {
            currentSum += nums[end];

            //If the current window sums to goal, and there are prefixZeros leading zeros,
            //then each of these zeros can be excluded or included to form new valid subarrays. For example:
            //If the window is [0, 0, 1, 2] and goal = 3, the valid subarrays are:
            //[0, 0, 1, 2]
            //[0, 1, 2]
            //[1, 2]
            //Here, the two leading zeros (prefixZeros = 2) allow us to form 3 valid subarrays (1 + prefixZeros = 3).
            while (start < end && (nums[start] == 0 || currentSum > goal)) {
                //When the start element is 0, it means we can exclude it from the window without changing the sum.
                // This increases prefixZeros.
                //When the start element is 1, it resets prefixZeros to 0 because we cannot exclude 1 without changing the sum.
                if (nums[start] == 1) {
                    prefixZeros = 0;
                } else {
                    prefixZeros++;
                }

                currentSum -= nums[start];
                start++;
            }

            if (currentSum == goal) {
                totalCount += 1 + prefixZeros;
            }
        }

        return totalCount;
    }
}
