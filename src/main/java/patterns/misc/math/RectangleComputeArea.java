package patterns.misc.math;

/**
 * https://leetcode.com/problems/rectangle-area/submissions/
 *
 * Calculate the area of each rectangle at first. Judge whether they have intersection.
 * If not, return the sum area of them.
 * Otherwise, count the intersection area and subtract it by one time of total area.
 */
/**
 * Problem: Compute the total area covered by two axis-aligned rectangles.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Create a set of unit cells covered by rectangle A and add rectangle B's cells.
 *  - Loop over all integer cells of each rectangle and insert them into the set.
 *  - Return the set size.
 * Time: O(area), Space: O(area)
 * Why not enough: areas can be ~10^9+, so cell enumeration is far too slow; inclusion-exclusion is O(1).
 *
 * Approach 2: Inclusion-Exclusion
 * Algorithm:
 *  - Compute rectOneArea and rectTwoArea from their coordinates.
 *  - Build overlapping corners: max of (ax1, bx1), (ay1, by1) and min of (ax2, bx2), (ay2, by2).
 *  - Compute overlapLength and overlapWidth from those corners.
 *  - If either is <= 0 the overlap is 0, otherwise overlapLength * overlapWidth.
 *  - Return rectOneArea + rectTwoArea - overlap area.
 * Time: O(1), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Pitfall: overlap length/width can be negative (no overlap) - clamp at 0 or the area would be subtracted wrongly.
 *  - Overflow: areas up to ~4*10^8 sum can exceed int in variants; use long.
 *  - Edge: one rectangle fully inside the other, and rectangles that only touch.
 *  - Follow-up: union area of n rectangles needs sweep line + segment tree.
 */
public class RectangleComputeArea {

    public int computeArea(int ax1, int ay1, int ax2, int ay2, int bx1, int by1, int bx2, int by2) {


        int rectOneArea = (ax2 - ax1) * (ay2 - ay1);
        int rectTwoArea = (bx2 - bx1) * (by2 - by1);


        int[] overlapping = new int[4];

        overlapping[0] = Math.max(ax1, bx1);
        overlapping[1] = Math.max(ay1, by1);

        overlapping[2] = Math.min(ax2, bx2);
        overlapping[3] = Math.min(ay2, by2);

        int overlapLength = overlapping[2] - overlapping[0];
        int overlapWidth = overlapping[3] - overlapping[1];


        return rectOneArea + rectTwoArea - (overlapLength <= 0 || overlapWidth <= 0 ? 0 : overlapLength * overlapWidth);
    }
}
