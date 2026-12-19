package patterns.binarysearch.onanswer;

// https://takeuforward.org/data-structure/aggressive-cows-detailed-solution/

import java.util.Arrays;

/**
 * Example 1:
 * Input Format:
 *  N = 6, k = 4, arr[] = {0,3,4,7,10,9}
 * Result:
 *  3
 * Explanation:
 *  The maximum possible minimum distance between any two cows will be 3 when 4 cows are placed at positions {0, 3, 7, 10}.
 *  Here the distances between cows are 3, 4, and 3 respectively.
 *  We cannot make the minimum distance greater than 3 in any ways.
 */
/**
 * https://takeuforward.org/data-structure/aggressive-cows-detailed-solution/
 * Problem: Place cows in stalls to maximize the minimum distance between any two cows.
 *
 * Method: aggressiveCowsBruteForce()
 * Approach 1: Brute Force
 * Algorithm:
 *  - Sort stalls and set limit = stalls[last] - stalls[0].
 *  - Try each distance i from 1 to limit-1.
 *  - Use isPossible() to greedily place cows, counting one when stalls[j] - lastPosition >= distance.
 *  - Return i-1 at the first i that fails to fit all cows.
 * Time: O(n log n + n * maxDist), Space: O(1)
 *
 * Method: aggressiveCows()
 * Approach 2: Binary Search on Answer
 * Algorithm:
 *  - Sort stalls; set left = 1 and right = stalls[last] - stalls[0].
 *  - For mid, isPossible(stalls, mid, cows) greedily counts placements.
 *  - If possible, try a larger gap with left = mid + 1; otherwise right = mid.
 *  - Return right as the largest feasible minimum distance.
 * Time: O(n log n + n log(maxDist)), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - The binary-search answer range is [1, max - min]; when the cows equal the stalls count the answer is the min adjacent gap.
 *  - Stalls must be sorted first and the greedy must place the first cow at the leftmost stall.
 *  - Cows greater than stalls is invalid; k = 1 or 2 edge cases (k = 2 gives max - min).
 *  - Related: same pattern as Magnetic Force Between Two Balls and Allocate Books.
 */
public class AggressiveCows {

    public int aggressiveCows(int[] stalls, int cows){
        //To arrange the cows in a consecutive manner while ensuring a certain distance between them,
        // the initial step is to sort the stalls based on their positions.
        // In a sorted array, the minimum distance will always be obtained from any two consecutive cows
        Arrays.sort(stalls);
        //The minimum possible distance between two cows is 1 as the minimum distance between 2 consecutive stalls is 1.
        //The maximum possible distance between two cows is = max(stalls[])-min(stalls[]). This case occurs when we place 2 cows at two ends of the sorted stalls array.
        int right = stalls[stalls.length-1] - stalls[0];
        int left=1;

        while(left<right){
            int mid= left+ (right-left)/2;
            if(isPossible(stalls,mid,cows)){
                left=mid+1;
            }else{
                right=mid;
            }
        }
        //When the binary search ends, right will be the largest distance that satisfies the condition, and left will be one more than this value.
        return right;
    }

    public int aggressiveCowsBruteForce(int[] stalls, int cows){
        Arrays.sort(stalls);
        int limit = stalls[stalls.length-1] - stalls[0];

        for(int i=1; i<limit; i++){
            if(!isPossible(stalls, i, cows)){
                return i-1;
            }
        }

        return -1;
    }

    private boolean isPossible(int[] stalls, int distance, int cows) {
        int count = 1;
        int lastPosition = stalls[0];
        for(int j=1; j<stalls.length; j++){
            if(stalls[j] - lastPosition >= distance){
                count++;
                lastPosition = stalls[j];
            }
        }

        return count >= cows;
    }
}
