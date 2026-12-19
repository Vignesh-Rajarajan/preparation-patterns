package patterns.twopointers;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/push-dominoes
 */
/**
 * https://leetcode.com/problems/push-dominoes
 * Problem: Return the final state of dominoes after all pushes ('L', 'R') have settled.
 *
 * Method: pushDominoes()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Simulate second by second with a copy of the array.
 *  - Each second, a '.' with exactly one pushing neighbour falls that way; two opposing neighbours cancel.
 *  - Repeat until no change.
 * Time: O(n^2), Space: O(n)
 * Why not enough: many rounds, each O(n); forces can be computed in one or two linear passes.
 * Approach 1: Two Pointers over Dot Regions
 * Algorithm:
 *  - Add sentinels: dominoes = "L" + dominoes + "R" and convert to char[] dom.
 *  - Use slow pointer i and fast pointer j to find the next non-dot character after i.
 *  - If dom[i] == dom[j], fill dom[i..j) with dom[i].
 *  - If dom[i] == 'R' and dom[j] == 'L', set effect = (j - i - 1) / 2, fill the left part with 'R' and the right part with 'L'.
 *  - Move i = j and return dom without the sentinels.
 * Time: O(n), Space: O(n)
 *
 * Method: pushDominoesAnother()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Same naive second-by-second simulation.
 * Time: O(n^2), Space: O(n)
 * Why not enough: the nearest-force arrays compute the final state directly.
 * Approach 2: Nearest Force Arrays
 * Algorithm:
 *  - Build leftForce[i] by scanning right to left: nearest 'L' index, reset to -1 on an 'R'.
 *  - Build rightForce[i] by scanning left to right: nearest 'R' index, reset to -1 on an 'L'.
 *  - For each '.', compute leftDiff and rightDiff from these indices (MAX_VALUE if -1).
 *  - Equal distances stay '.', smaller leftDiff gives 'L', otherwise 'R'; non-dots are copied.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Equal distance to the nearest R on the left and L on the right means the domino stays upright.
 *  - Sentinels 'L' at the start and 'R' at the end avoid special cases at boundaries.
 *  - A pair 'R...R' fills all with 'R'; 'L...L' fills with 'L'; 'L...R' leaves dots untouched.
 */
public class PushDominoes {

    /**
     * // if there is NO dot (meaning every domino is pushed), then the final state is the initial state
     * //   for example, all "LLL" => "LLL", all "RRR" => "RRR",
     * //                mixed "LLLRR" => "LLLRR" (falling domino having no effect on already-fallen domino)
     * // if there is only ONE dot, we have a few possibilities:
     * //   "L.R" => "L.R", "R.L" => "R.L" (center-one standing), "L.L" => "LLL", "R.R" => "RRR"
     * // if there are Three dots, we have the following possibilities:
     * //   "L..R" => "L..R", "R..L" => "RRLL" (center-one standing), "L..L" => "LLLL", "R..R" => "RRRR"
     * // if there are TWO dots, we have the following possibilities:
     * //   "L...R" => "L...R", "R...L" => "RR.LL" (center-one standing), "L...L" => "LLLLL", "R...R" => "RRRRR"
     * // Therefore the rule is:
     * // for each region of dots (a substring "P....Q"), check its left and right
     * //   if left is "L" and right is "R", the substring remains as is;
     * //   if left is "R" and right is "L", the substring is converted into either "RRRLLL" or "RR.LL"
     * //   if left and right are the same, the substring is converted into either "RRRRR" or "LLLLL"
     *
     * @param dominoes
     * @return
     */
    public String pushDominoes(String dominoes) {
        // place a sentinel "L" + dominoes + "R", as this does not impact the final outcome
        dominoes = "L" + dominoes + "R";
        char[] dom = dominoes.toCharArray();

        int i = 0; // slow pointer
        int j = 0;
        while (i < dominoes.length() - 1) {
            j = i + 1; // fast pointer
            while (j < dominoes.length() && dominoes.charAt(j) == '.') j++;

            if (dom[i] == dom[j]) Arrays.fill(dom, i, j, dom[i]);

            else if (dom[i] == 'R' && dom[j] == 'L') {
                int effect = (j - i - 1) / 2;
                /**
                 *                  // half R
                 *                 for (int count = 0; count < effect / 2; count++) {
                 *                     builder.append('R');
                 *                 }
                 *                 if (1 == countDots % 2) {
                 *                     // center dot
                 *                     builder.append('.');
                 *                 }
                 *                 // half L
                 *                 for (int count = 0; count < effect / 2; count++) {
                 *                     builder.append('L');
                 *                 }
                 */
                Arrays.fill(dom, i, i + effect + 1, 'R');
                Arrays.fill(dom, j - effect, j + 1, 'L');
            }

            i = j;
        }

        return new String(Arrays.copyOfRange(dom, 1, dom.length - 1));
    }

    public String pushDominoesAnother(String dominoes) {
        int[] leftForce = new int[dominoes.length()];
        int[] rightForce = new int[dominoes.length()];
        int lastSeen = -1;
        for (int i = dominoes.length() - 1; i >= 0; i--) {
            if (dominoes.charAt(i) == 'L') lastSeen = i;
            else if (dominoes.charAt(i) == 'R') lastSeen = -1;

            leftForce[i] = lastSeen;
        }
        lastSeen = -1;
        for (int i = 0; i < dominoes.length(); i++) {
            if (dominoes.charAt(i) == 'R') lastSeen = i;
            else if (dominoes.charAt(i) == 'L') lastSeen = -1;

            rightForce[i] = lastSeen;
        }
        char[] result = new char[dominoes.length()];

        for (int i = 0; i < dominoes.length(); i++) {
            if (dominoes.charAt(i) == '.') {

                int nearestLeft = leftForce[i];
                int nearestRight = rightForce[i];

                int leftDiff = nearestLeft == -1 ? Integer.MAX_VALUE : Math.abs(nearestLeft - i);
                int rightDiff = nearestRight == -1 ? Integer.MAX_VALUE : Math.abs(nearestRight - i);

                if (leftDiff == rightDiff) {
                    result[i] = '.';
                } else if (leftDiff < rightDiff) {
                    result[i] = 'L';
                } else if (leftDiff > rightDiff) {
                    result[i] = 'R';
                }

            } else {
                result[i] = dominoes.charAt(i);
            }

        }

        return new String(result);
    }
}
