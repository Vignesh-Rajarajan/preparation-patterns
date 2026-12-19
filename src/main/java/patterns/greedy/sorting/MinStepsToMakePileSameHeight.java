package patterns.greedy.sorting;

import java.util.Arrays;

/**
 * Alexa is given n piles of equal or unequal heights. In one step, Alexa can remove any number of boxes from the pile which has the maximum height and try to make it equal to the one which is just lower than the maximum height of the stack.
 * Determine the minimum number of steps required to make all of the piles equal in height.
 *
 * Input: piles = [5, 2, 1]
 * Output: 3
 * Explanation:
 * Step 1: reducing 5 -> 2 [2, 2, 1]
 * Step 2: reducing 2 -> 1 [2, 1, 1]
 * Step 3: reducing 2 -> 1 [1, 1, 1]
 * So final number of steps required is 3.
 */
/**
 * Problem: Minimum steps to make all piles equal when each step lowers the tallest pile to the next lower height.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Simulate step by step: find the tallest pile.
 *  - Lower it to the next smaller distinct height.
 *  - Repeat until all piles are equal, counting steps.
 * Time: O(n^2), Space: O(1)
 * Why not enough: re-scans the array each step; sorting counts levels directly.
 *
 * Approach 2: Sort + Greedy
 * Algorithm:
 *  - Sort arr ascending.
 *  - Scan i from 1 to arr.length - 1.
 *  - If arr[i] != arr[i - 1], increment distinctNumbers (one more level to reduce through).
 *  - Add distinctNumbers to result for every element, as each must be lowered that many times.
 * Time: O(n log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Why distinctNumbers per element? Each pile above the lowest must be lowered once per distinct level beneath it.
 *  - Equal elements are lowered at the same level count, handled by only incrementing on change.
 *  - Edge cases: all equal (0), single pile, descending duplicates.
 *  - Result may be large (use long).
 */
public class MinStepsToMakePileSameHeight {

    public int minSteps(int[]arr){
        int result=0;
        int distinctNumbers=0;
        Arrays.sort(arr);
        //1,2,5
        for(int i=1;i<arr.length;i++){
            if(arr[i]!=arr[i-1]) { // i=1=> 1 != 2, i=2 => 2!=5
                distinctNumbers++; // else increase the distance count
            }

            result+=distinctNumbers; // even if elements are same, we need to add it to result
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] tests= new int[][]{
        {1, 2, 2, 2, 3, 4, 5, 6, 4, 12, 4},
        {1, 2, 3},
        {1, 2, 5},
        {1, 2, 3, 4, 5}};

        for(int[] test: tests){
            System.out.println(new MinStepsToMakePileSameHeight().minSteps(test));
        }
    }


}
