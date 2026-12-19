package patterns.binarysearch.onanswer;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/capacity-to-ship-packages-within-d-days
 */
/**
 * https://leetcode.com/problems/capacity-to-ship-packages-within-d-days
 * Problem: Find the minimum ship capacity to deliver all weights in order within D days.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try each capacity from max(weights) up to sum(weights).
 *  - Simulate loading packages in order, starting a new day when the next package does not fit.
 *  - Return the first capacity needing at most D days.
 * Time: O(n * sum), Space: O(1)
 * Why not enough: sum can be large; the days needed decrease monotonically with capacity so binary search applies.
 *
 * Approach 2: Binary Search on Answer
 * Algorithm:
 *  - Set lowerBound = max(weights) and upperBound = sum(weights).
 *  - For mid, binarySearchUtil() greedily loads packages, starting a new day when sum + weight > mid.
 *  - If daysToCarry <= D, set upperBound = mid; otherwise lowerBound = mid + 1.
 *  - Return lowerBound as the minimum capacity.
 * Time: O(n log(sum)), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Packages must be shipped in order (no reordering), which is why the greedy simulation is valid.
 *  - Lower bound must be max(weights); D = 1 gives sum and D = n gives max.
 *  - Same pattern as Split Array Largest Sum and Allocate Books.
 */
public class ShipPackageWithNDays {
    public static int shipWithinDays(int[] weights, int D) {
        if (weights.length == 0 || D == 0) return 0;

        // this is because the ship should carry atleast the max weight
        // else the max would be rejected
        int lowerBound = Arrays.stream(weights).max().orElse(0);
        int upperBound = Arrays.stream(weights).sum();
        int mid = 0;
        while (lowerBound < upperBound) {
            mid = (lowerBound + upperBound) / 2;
            int daysToCarry = binarySearchUtil(weights, mid);
            // if mid can carry weight then increase the upperBound to mid
            if (daysToCarry<=D) upperBound = mid;
            else  lowerBound = mid + 1;

        }

        return lowerBound;
    }


    public static int binarySearchUtil(int[] weights, int mid) {
        int sum = 0; // weight of current ship
        int currentDay = 1; // number of days estimated
        for (int weight : weights) {
            if (sum + weight > mid) {
                currentDay += 1;
                sum = 0;

            }
            sum += weight;

            // currentWeight += weight
            //if (currentWeight > estimatedCapacity) {
            //    	estimatedDays += 1       // current weight on the ship over estimated capacity so we need one more day
            //    	currentWeight = weight   // move the latest over weighted package to the ship on the following day
            //    }
        }

        return currentDay;
    }

    public static void main(String[] args) {
        System.out.println(shipWithinDays(new int[]{1,2,3,4,5,6,7,8,9,10}, 5));
    }
}