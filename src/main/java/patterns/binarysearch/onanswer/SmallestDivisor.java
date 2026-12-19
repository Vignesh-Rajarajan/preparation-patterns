package patterns.binarysearch.onanswer;

import java.util.Arrays;

// https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/
/**
 * https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/
 * Problem: Find the smallest divisor such that the sum of ceil(nums[i] / divisor) is <= threshold.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try each divisor from 1 to max(nums).
 *  - Compute the sum of ceil(nums[i] / divisor).
 *  - Return the first divisor with sum <= threshold.
 * Time: O(n * max), Space: O(1)
 * Why not enough: max can be 10^6 and the sum is monotonic in the divisor, so binary search works.
 *
 * Approach 2: Binary Search on Answer
 * Algorithm:
 *  - Set left = 1 and right = max(nums).
 *  - For mid, isFeasible() sums Math.ceil(i / mid) over all nums.
 *  - If the sum result <= thres, set right = mid; otherwise left = mid + 1.
 *  - Return left, the smallest feasible divisor.
 * Time: O(n log(max)), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Math.ceil on integer division needs a double cast; prefer (num + d - 1) / d.
 *  - Divisor of at least max(nums) always gives a sum of n.
 *  - Threshold smaller than n is impossible.
 */
public class SmallestDivisor {

    public int smallestDivisor(int[] nums, int threshold) {
        int left=1;
        int right= Arrays.stream(nums).max().orElse(0);

        while(left<right){
            int mid = left+(right-left)/2;

            if(isFeasible(nums,mid,threshold)){
                right=mid;
            }else{
                left=mid+1;
            }
        }

        return left;
    }

    public boolean isFeasible(int[]nums, int mid, int thres){
        int result=0;
        for(int i:nums){
            result+= Math.ceil((double)(i)/(double)(mid));
        }

        return result<=thres;
    }
}
