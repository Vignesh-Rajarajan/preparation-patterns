package patterns.twopointers.converging;

/**
 * https://leetcode.com/problems/container-with-most-water/
 * tricky
 * <p>
 * "Notice that you may not slant the container": A Staff Engineer might ask why this constraint exists.
 * Does it imply we are strictly looking for the area of a rectangle, rather than a trapezoid
 */
/**
 * https://leetcode.com/problems/container-with-most-water/
 * Problem: Find two lines that together with the x-axis hold the most water.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate i from 0 to n-2.
 *  - For each i iterate j from i+1 to n-1.
 *  - Compute area = (j - i) * min(height[i], height[j]).
 *  - Keep the maximum.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; moving the shorter pointer discards pairs that cannot be better, giving O(n).
 *
 * Approach 2: Two Pointers Greedy
 * Algorithm:
 *  - Set i = 0 and j = height.length - 1 with result = 0.
 *  - Compute waterVol = (j - i) * Math.min(height[i], height[j]) and update result.
 *  - Move the pointer at the shorter line: j-- if height[i] > height[j], else i++.
 *  - Repeat while i < j and return result.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Why move the shorter side: the width shrinks, so only a taller wall can improve the area.
 *  - Use long if heights and widths are large.
 *  - Variant: Trapping Rain Water computes water on top of bars rather than between two lines.
 *  - Fewer than 2 bars gives 0.
 */
public class ContainerWithMostWater {

    public int maxArea(int[] height) {
        if (height == null || height.length == 0) return 0;
        int i = 0;
        int j = height.length - 1;
        int result = 0;

        while (i < j) {

            int waterVol = (j - i) * Math.min(height[i], height[j]); // width * height
            result = Math.max(waterVol, result);

            //This is a Greedy Strategy. By moving the pointer at the shorter line,
            //you are effectively saying: "This short pole is currently my bottleneck.
            //Since I'm losing width anyway, I might as well gamble on finding a taller pole to replace this bottleneck."
            if (height[i] > height[j]) { // the reason we are moving lesser side is
                // j-i is going to be decreasing, so we need to
                // maintain higher side to have max value
                j--;
            } else {
                i++;
            }
        }
        return result;
    }
}
