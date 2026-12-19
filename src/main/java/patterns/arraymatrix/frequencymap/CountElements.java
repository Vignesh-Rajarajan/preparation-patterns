package patterns.arraymatrix.frequencymap;

/**
 * https://leetcode.com/problems/counting-elements/
 * Given an integer array arr, count how many elements x there are, such that x + 1 is also in arr.
 * If there are duplicates in arr, count them separately.
 * Input: arr = [1,3,2,3,5,0]
 * Output: 3
 * Explanation: 0, 1 and 2 are counted cause 1, 2 and 3 are in arr.
 */
/**
 * https://leetcode.com/problems/counting-elements/
 * Problem: Count elements x in arr such that x + 1 is also in arr (duplicates counted separately).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each element x in arr, scan arr for x + 1.
 *  - If found, increment res.
 *  - Return res.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; a frequency array or set gives O(1) lookup.
 *
 * Approach 2: Frequency Array
 * Algorithm:
 *  - Build freq[1002] where freq[num]++ for each num in arr.
 *  - Iterate over arr again.
 *  - If freq[num + 1] > 0, increment res.
 *  - Return res.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Frequency array of size 1002 relies on the 0..1000 bound; use a HashSet or HashMap if values are unbounded or negative.
 *  - Duplicates of x are all counted when x + 1 exists.
 *  - Sorted input allows a two-pointer scan with O(1) space.
 */
public class CountElements {

    public static int countElements(int[] arr) {
        int[] freq = new int[1002];
        for(int num : arr) {
            freq[num]++;
        }

        int res = 0;
        for(int num : arr) {
            if (freq[num + 1] > 0) res++;
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(countElements(new int[]{1, 3, 2, 3, 5, 0}));
    }
}