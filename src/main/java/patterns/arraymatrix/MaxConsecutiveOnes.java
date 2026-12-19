package patterns.arraymatrix;

import java.util.LinkedList;
import java.util.Queue;

//https://leetcode.com/problems/max-consecutive-ones-iii/
/**
 * https://leetcode.com/problems/max-consecutive-ones-iii/
 * Method: findMaxConsecutiveOnesWithOneReplacement(int[] nums)
 * Problem: Longest run of 1s if at most one 0 can be flipped.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each start index i, walk j from i forward while the window has at most one zero.
 *  - Track the number of zeros seen; stop at the second zero.
 *  - Update max = Math.max(max, j - i).
 * Time: O(n^2), Space: O(1)
 * Why not enough: re-scans overlapping windows; the sliding window reuses them.
 *
 * Approach 2: Sliding Window (at most one zero)
 * Algorithm:
 *  - Expand the window by moving right over nums.
 *  - If nums[right] == 0: if nums[left] == 0 do left++, otherwise set left = right + 1.
 *  - Update max = Math.max(max, right - left + 1).
 *  - Return max after right reaches the end.
 * Time: O(n), Space: O(1)
 *
 * Method: findMaxConsecutiveOnesStreamWithOneReplacement(int num)
 * Problem: Same as above, but numbers arrive one at a time as a stream.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Store every number received so far in a list.
 *  - On each call, recompute the answer with the brute force scan over the whole list.
 * Time: O(n^2) per call, Space: O(n)
 * Why not enough: cost grows per call and memory is unbounded; the queue keeps only one zero position.
 *
 * Approach 2: Sliding Window with Queue of Zero Positions
 * Algorithm:
 *  - On each call, if num == 0 add right to the zeroPositions queue.
 *  - If the queue holds more than one zero, set left = zeroPositions.poll() + 1.
 *  - Update max = Math.max(max, right - left + 1), then right++.
 *  - Return max.
 * Time: O(1) per call, Space: O(1)
 *
 * Method: longestOnes(int[] nums, int k)
 * Problem: Longest run of 1s if at most k zeros can be flipped.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each start index i, extend j while the count of zeros is at most k.
 *  - Update result with the longest j - i seen.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; the sliding window moves each pointer at most n times.
 *
 * Approach 2: Sliding Window (at most k zeros)
 * Algorithm:
 *  - Expand right; when nums[right] == 0 do zeroCount++.
 *  - While zeroCount > k, shrink from left (decrement zeroCount if nums[left] == 0, then left++).
 *  - Update result = Math.max(result, right - left + 1).
 *  - Return result.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Stream version: if the stream is huge and k is large, store only the last k zero positions in a queue instead of all numbers.
 *  - Edge cases: all ones, all zeros (answer is min(k, n) / 1 for one flip), empty array, and k = 0 (plain longest run of ones).
 *  - Pitfall: in the one-replacement code the left pointer can pass right (left = right + 1), so the window length can be 0, not negative.
 */
public class MaxConsecutiveOnes {

    //Input: nums = [1,0,1,1,0]
    //Output: 4
    //Explanation:
    //- If we flip the first zero, nums becomes [1,1,1,1,0] and we have 4 consecutive ones.
    //- If we flip the second zero, nums becomes [1,0,1,1,1] and we have 3 consecutive ones.
    //The max number of consecutive ones is 4.
    public int findMaxConsecutiveOnesWithOneReplacement(int[] nums){
        int left = 0, right = 0, max = 0;

        //Move right to expand the window.
        //If nums[right] is zero:
        //If nums[left] is also zero, move left to the right to exclude the zero at left.
        //Otherwise, move left to right + 1 to include the zero at right.
        while (right < nums.length) {
            if (nums[right] == 0) {
                if (nums[left] == 0) {
                    left++;
                } else {
                    left = right + 1;
                }
            }
            max = Math.max(max, right - left + 1);
            right++;
        }

        return max;
    }

    private int left = 0;
    private int right = 0;
    private int max = 0;
    private final Queue<Integer> zeroPositions = new LinkedList<>();

    public int findMaxConsecutiveOnesStreamWithOneReplacement(int num) {
        if (num == 0) {
            zeroPositions.add(right);
            if (zeroPositions.size() > 1) {
                left = zeroPositions.poll() + 1;
            }
        }
        max = Math.max(max, right - left + 1);
        right++;
        return max;
    }

    public int longestOnes(int[] nums, int k) {
        int left=0,right=0,result=0;
        int zeroCount=0;

        while(right<nums.length){
            if(nums[right]==0){
                zeroCount++;
            }

            while(zeroCount>k){
                if(nums[left]==0){
                    zeroCount--;
                }
                left++;
            }

            result = Math.max(result,right-left+1);
            right++;
        }

        return result;
    }
}
