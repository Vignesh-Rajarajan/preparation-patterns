package patterns.binarysearch.onanswer;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/koko-eating-bananas/
 */
/**
 * https://leetcode.com/problems/koko-eating-bananas/
 * Problem: Find the minimum eating speed so Koko finishes all piles within h hours.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try each speed from 1 to max(piles).
 *  - Compute hours = sum of ceil(pile / speed).
 *  - Return the first speed with hours <= h.
 * Time: O(n * max), Space: O(1)
 * Why not enough: max(piles) can be 10^9; hours decrease monotonically with speed so binary search applies.
 *
 * Approach 2: Binary Search on Answer
 * Algorithm:
 *  - Set left = 1 and right = max(piles).
 *  - For mid, isFeasible() sums ceil(p / mid) over piles into time.
 *  - If time <= h, set right = mid; otherwise left = mid + 1.
 *  - Return left, the minimum feasible speed.
 * Time: O(n log(max)), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - h >= piles.length is guaranteed; if h < n no speed works.
 *  - Use long for total hours since it can exceed int range with small speeds.
 *  - Each pile takes at least 1 hour even if it is smaller than speed (ceil, not floor).
 */
public class KokoEatingBananas {

    public int minEatingSpeed(int[] piles, int h) {

        int left = 1;
        // if you feel this would take O(N) then take the max value
        // given as part of problem constraint

        int right = Arrays.stream(piles).max().orElse(0);

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (isFeasible(piles, mid, h)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;

    }

    public boolean isFeasible(int[] piles, int mid, int h) {
        int time = 0;

        for (int p : piles) {
            time += (int) Math.ceil((double) (p) / (double) (mid));
        }

        return time <= h;
    }
}
