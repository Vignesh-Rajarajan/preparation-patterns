package patterns.stack.monotonicstack;

import java.util.*;

/**
 * Problem: Sum of the maximum of every subarray.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each start i, set max = nums[i].
 *  - Extend j from i, updating max.
 *  - Add max to the sum for every subarray.
 *  - Return the sum.
 * Time: O(n^2), Space: O(1)
 * Why not enough: Quadratic; contribution counting gives O(n).
 *
 * Approach 2: Monotonic Stack (contribution technique)
 * Algorithm:
 *  - Right to left: nge[i] = index of next greater-or-equal element (N if none).
 *  - Left to right: pge[i] = index of previous strictly greater element (-1 if none).
 *  - cnteleleft = i - pge[i]; cnteleright = nge[i] - i.
 *  - Add cnteleleft * cnteleright * nums[i] to sumOfSubarrayMaximums.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Ties: use >= on one side and > on the other to avoid double counting equal maxima.
 *  - The product cnt left * cnt right * value can overflow int; use long and mod if required.
 *  - Same technique works for minimums.
 *  - Arrays with all equal elements are a good tie test.
 */
public class SumOfMaxSubArrays {

    public int sumOfMaxSubArrays(int[] nums) {
        int N = nums.length;
        Deque<Integer> st = new ArrayDeque<>();
        int[] pge = new int[N];
        int[] nge = new int[N];
        for(int i=N-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()]<=nums[i])
                st.pop();
            nge[i] = st.isEmpty()?N:st.peek();
            st.push(i);
        }
        st = new ArrayDeque<>();
        for(int i=0;i<N;i++){
            while(!st.isEmpty() && nums[st.peek()]<nums[i])
                st.pop();
            pge[i] = st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        int sumOfSubarrayMaximums = 0;
        for(int i=0;i<N;i++){
            long cnteleleft = i-pge[i];
            long cnteleright = nge[i]-i;
            sumOfSubarrayMaximums+= (int) (cnteleleft*cnteleright*nums[i]);
        }

        return sumOfSubarrayMaximums;
    }
}
