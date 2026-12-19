package patterns.arraymatrix.frequencymap;

/**
 * https://codepumpkin.com/find-unique-array-element/#XORApproach
 * Problem: Find the unique element when every other element appears an even number of times (twice).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each element, count its occurrences with an inner loop.
 *  - Return the element whose count is odd (exactly once).
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; XOR cancels pairs in one pass.
 *
 * Approach 2: XOR
 * Algorithm:
 *  - Start with result = 0.
 *  - XOR every inputArray[i] into result (equal values cancel out since a ^ a == 0).
 *  - The remaining result is the unique element.
 *  - Return result if result > 0, otherwise -1.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - The code returns -1 if result is 0, so a unique element of 0 is indistinguishable from none.
 *  - Two unique elements: XOR everything, split by a set bit of the xor, XOR each group.
 *  - Every other appears three times: count bits modulo 3.
 */
public class UniqueElementsInArray {

    /**
     * @param inputArray
     *
     * @return returns unique Element in the array.
     * -1 if no unique element is available in the array.
     */
    // 0 0 : 0 || 1 1 : 0
    // returns 0 if both are same
    public static int xorApproach(int[] inputArray) {
        int result = 0;
        for (int i = 0; i < inputArray.length; i++) {
            result ^= inputArray[i];
        }

        return (result > 0 ? result : -1);
    }

    public static void main(String[] args) {
        int[] nums = { 1, 2, 3, 2, 1, 4, 3 };
        xorApproach(nums);
    }
}
