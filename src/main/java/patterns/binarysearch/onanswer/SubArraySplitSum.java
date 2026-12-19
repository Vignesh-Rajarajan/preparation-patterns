package patterns.binarysearch.onanswer;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/split-array-largest-sum/
 *
 * concept is same as shipContainer in D days problem
 */
/**
 * https://leetcode.com/problems/split-array-largest-sum/
 * Problem: Split nums into m contiguous subarrays to minimize the largest subarray sum.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try each limit from max(nums) up to sum(nums).
 *  - Greedily count the subarrays needed with sums <= limit.
 *  - Return the first limit needing at most m subarrays.
 * Time: O(n * sum), Space: O(1)
 * Why not enough: sum can be up to about 10^9; feasibility is monotonic so binary search works.
 *
 * Approach 2: Binary Search on Answer
 * Algorithm:
 *  - Set left = max(nums) and right = sum(nums).
 *  - For mid, isFeasible() greedily accumulates sum and increments partition when sum > limit.
 *  - If partition <= m, set right = mid; otherwise left = mid + 1.
 *  - Return left as the minimized largest sum.
 * Time: O(n log(sum)), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - m = 1 returns the total sum and m = n returns the max element.
 *  - DP alternative O(n^2 * m) with prefix sums; greedy + binary search is the optimal approach.
 *  - Use long if sums can exceed int range.
 */
public class SubArraySplitSum {

    public int splitArray(int[] nums, int m) {
        int left= Arrays.stream(nums).max().orElse(0);
        int right= Arrays.stream(nums).sum();

        while(left<right){
            int mid= left+ (right-left)/2;
            System.out.println("mid "+mid);

            if(isFeasible(nums,mid, m)){
                //if count<=m, we use r=mid; Because mid is still a possible value to divide the array into m subarrays.
                // if we use r=mid-1, we may bypass the true value.
                right=mid;
            }else{
                /*
                 * it means that the mid value we pick is too small because
                 * we've already tried our best to make sure each part holds as many non-negative numbers
                 *  as we can but we still have numbers left.
                 * So, it is impossible to cut the array into m parts and make sure each parts is no larger than mid.
                 * We should increase m. This leads to l = mid + 1
                 */
                left=mid+1;
            }

            System.out.println("after isFeasible:: left "+left+" right "+right);
            System.out.println();
        }

        return left;
    }

    /**
     * Use greedy to narrow down left and right boundaries in binary search.
     * 3.1 Cut the array from left.
     * 3.2 Try our best to make sure that the sum of numbers between each two cuts (inclusive) is large enough but still less than mid.
     * 3.3 We'll end up with two results: either we can divide the array into more than m subarrays or we cannot.
     * @param nums
     * @param limit
     * @param m
     * @return
     */
    private boolean isFeasible(int[] nums, int limit, int m){
        int sum=0;
        int partition=1;
        for(int num:nums){
            sum+=num;
            if(sum>limit){
                partition++;
                System.out.println("isFeasible  limit is:: "+ limit +" "+ "but sum is " + sum  + " so increasing partition "+partition);
                sum=num;
            }

        }
        System.out.println("End of isFeasible:: sum is "+ sum  + " and partition is "+partition+" and m is "+m);
        return partition<=m;
    }

    public static void main(String[] args) {
        System.out.println(new SubArraySplitSum().splitArray(new int[]{7,2,5,10,8}, 2));
        //System.out.println(new SubArraySplitSum().splitArray(new int[]{1,4,4}, 3));
    }
}
