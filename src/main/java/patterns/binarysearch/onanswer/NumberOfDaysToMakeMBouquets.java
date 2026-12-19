package patterns.binarysearch.onanswer;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/minimum-number-of-days-to-make-m-bouquets/
 */
/**
 * https://leetcode.com/problems/minimum-number-of-days-to-make-m-bouquets/
 * Problem: Find the minimum day by which m bouquets of k adjacent bloomed flowers can be made, or -1.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try each day from min(bloomDay) to max(bloomDay).
 *  - For each day, scan flowers and count runs of k adjacent bloomed flowers.
 *  - Return the first day where at least m bouquets can be made.
 * Time: O(n * max), Space: O(1)
 * Why not enough: bloom days can reach 10^9; feasibility is monotonic so binary search works.
 *
 * Approach 2: Binary Search on Answer
 * Algorithm:
 *  - If m * k > bloomDay.length, return -1.
 *  - Search days with left = 1 and right = max(bloomDay).
 *  - For mid, isFeasible() scans bloomDay: reset window if day > mid, else window++.
 *  - When window == k, count a bouquet and reset window; feasible if bouquets >= m.
 *  - If feasible set right = mid, else left = mid + 1; return left.
 * Time: O(n log(max)), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - If m * k exceeds the flower count, answer is -1; use long for m * k to avoid overflow.
 *  - Flowers must be adjacent; any unbloomed flower resets the run.
 *  - Search over the sorted distinct bloom days to reduce the range.
 */
public class NumberOfDaysToMakeMBouquets {

    public int minDays(int[] bloomDay, int m, int k) {
        if ((long) m * k > bloomDay.length) {
            return -1;
        }

        int left=1;
        int right= Arrays.stream(bloomDay).max().orElse(0);

        while(left<right){
            int mid= left+ (right-left)/2;
            if(isFeasible(bloomDay,mid,m,k)){
                right=mid;
            }else{
                left=mid+1;
            }
        }

        return left;
    }

    public boolean isFeasible(int[] bloomDay, int mid, int m, int k){
        int bouquets=0;
        int window=0;

        for(int day:bloomDay){

            if(day>mid){ // if the day is greater, then break the window
                window=0;
            }else{
                window++; // increase the window size
                if(window==k){ // if the window size is equal to K end the window, we get one bouquet and reset the window for next
                    bouquets++;
                    window=0;
                }
            }
        }
        return bouquets>=m;
    }
}
