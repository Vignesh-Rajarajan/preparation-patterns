package patterns.greedy;

/**
 * https://leetcode.com/problems/can-place-flowers/
 */
/**
 * https://leetcode.com/problems/can-place-flowers/
 * Problem: Check whether n new flowers can be planted in flowerbed without two being adjacent.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate every subset of empty positions to plant (2^n choices).
 *  - Keep only subsets with no two adjacent flowers (and none next to an existing 1).
 *  - Track the maximum subset size.
 *  - Return true if the maximum >= n.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: exponential; a single left-to-right greedy pass is enough.
 *
 * Approach 2: Greedy Plant (canPlaceFlowers)
 * Algorithm:
 *  - Scan i while flowerCounts < n.
 *  - If flowerbed[i] == 0, read prev (0 at left edge) and next (0 at right edge).
 *  - If both are 0, plant: flowerbed[i] = 1 and flowerCounts++.
 *  - Return flowerCounts == n.
 * Time: O(n), Space: O(1)
 *
 * Approach 3: Gap Counting, Non-Mutating (canPlaceFlowersNonMutating)
 * Algorithm:
 *  - Start count = 1 (virtual 0 before the first slot) and count consecutive zeros.
 *  - On hitting a 1, add (count - 1) / 2 to result and reset count = 0.
 *  - After the loop add count / 2 for the trailing gap.
 *  - Return result >= n.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Why is planting at the earliest legal slot optimal? Planting leftmost never blocks more future slots than skipping it (exchange argument).
 *  - canPlaceFlowers mutates the input array; ask whether that is allowed, otherwise use the non-mutating gap version.
 *  - Edge cases: n == 0 (always true), single-element bed [0] with n = 1, zeros at both borders, flowerbed already full of 1s.
 *  - Gap formula: interior gap of k zeros fits (k - 1) / 2; border gaps fit k / 2 (virtual 0 outside the bed).
 */
public class CanPlaceFlower {

    public boolean canPlaceFlowers(int[] flowerbed, int n) {

        int flowerCounts = 0;
        for (int i = 0; i < flowerbed.length && flowerCounts < n; i++) {
            if (flowerbed[i] == 0) {
                int prev = i > 0 ? flowerbed[i - 1] : 0;
                int next = i < flowerbed.length - 1 ? flowerbed[i + 1] : 0;

                if (prev == 0 && next == 0) {
                    flowerbed[i] = 1;
                    flowerCounts++;
                }
            }
        }


        return flowerCounts == n;
    }

    //1. The Core Idea: The "Gap" Rule
    //When you find a sequence of zeros (a gap) between two ones, you are looking for how many flowers can fit.
    //If you have 3 zeros (1, 0, 0, 0, 1), you can only fit 1 flower in the middle.
    //If you have 5 zeros (1, 0, 0, 0, 0, 0, 1), you can fit 2 flowers (1, 0, **X**, 0, **X**, 0, 1).
    //The formula (count - 1) / 2 is just a mathematical way of saying:
    // "Take the gap, subtract the mandatory buffers needed next to the existing flowers, and see what's left."

    //Scenario A: The Middle [1, 0, 0, 0, 1]
    //The formula (3 - 1) / 2 gives you 1.
    //You can only plant 1 flower: [1, 0, X, 0, 1].
    //Why? You need a space after the first 1 and a space before the last 1.
    //Scenario B: The End [1, 0, 0, 0]
    //The final check count / 2 (which is 3 / 2) gives you 1.
    //Wait, let's look at [1, 0, 0, 0, 0]. Here, count is 4.
    //The final check 4 / 2 gives you 2.
    //You can plant 2 flowers: [1, 0, X, 0, X].
    //Why? Because there is no 1 at the end to block you, you can put a flower right in the very last slot.
    public boolean canPlaceFlowersNonMutating(int[] flowerbed, int n) {
        int count = 1;
        int result = 0;
        for (int j : flowerbed) {
            if (j == 0) {
                count++;
            } else {
                result += (count - 1) / 2;
                count = 0;
            }
        }
        //In the loop, your code only calculates result when it hits a 1 (a flower).
        //If the flowerbed ends with a bunch of zeros,
        //the loop finishes without ever hitting that else block to do the math for that last gap.
        if (count != 0) result += count / 2;
        return result >= n;
    }
}
