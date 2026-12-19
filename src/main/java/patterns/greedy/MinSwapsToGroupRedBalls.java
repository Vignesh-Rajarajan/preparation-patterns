package patterns.greedy;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Minimum adjacent swaps needed to group all 'R' balls together in the string.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each possible target block start position, compute the swaps to move every R into that block.
 *  - Cost of a ball is its distance to its target slot in the block.
 *  - Take the minimum total over all block positions.
 * Time: O(n * r), Space: O(r)
 * Why not enough: tries every block position; the median gives the optimum directly.
 *
 * Approach 2: Median Greedy
 * Algorithm:
 *  - Collect positions of 'R' in redIndices.
 *  - Choose the median red ball at mid = redIndices.size() / 2 as the gathering point.
 *  - For each red ball i, cost is |redIndices[mid] - redIndices[i]| - |mid - i| (distance minus balls already between).
 *  - Sum these costs into minSwaps.
 * Time: O(n), Space: O(r) where r is the number of red balls
 *
 * Follow-ups / Watch out:
 *  - Why the median? Sum of absolute distances is minimized at the median (classic exchange argument).
 *  - Subtracting |mid - i| compensates for red balls already between, turning positions into compact slots.
 *  - Edge cases: no R (0), a single R, all R, answer may exceed 10^9 in some variants (use long).
 *  - Related: minimum adjacent swaps to group 1s in a binary array.
 */
public class MinSwapsToGroupRedBalls {

    public  int solution(String s) {
        List<Integer> redIndices = getRedIndices(s);
        int mid = redIndices.size() / 2;
        int minSwaps = 0;
        for (int i = 0; i < redIndices.size(); i++) {
            // number of swaps for each R is the distance to mid, minus the number of R's between them
            minSwaps += Math.abs(redIndices.get(mid) - redIndices.get(i)) - Math.abs(mid - i);

        }
        return minSwaps;
    }

    private static List<Integer> getRedIndices(String s) {
        List<Integer> indices = new ArrayList<>(s.length());
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'R') {
                indices.add(i);
            }
        }
        return indices;
    }

    public static void main(String[] args) {
        String[] inputs= new String[] { "RRRWRR", "WRRWWR", "WWRWWWRWR", "WWW"};
        for(String input: inputs){
            System.out.println(input+" - "+new MinSwapsToGroupRedBalls().solution(input));
        }
    }
}
