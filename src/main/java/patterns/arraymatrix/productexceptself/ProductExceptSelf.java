package patterns.arraymatrix.productexceptself;

import java.util.Arrays;

/**
 *
 * tricky array manipulation
 *
 * https://leetcode.com/problems/product-of-array-except-self/
 * <p>
 * Given numbers [2, 3, 4, 5], regarding the third number 4,
 * the product of array except 4 is 2*3*5 which consists of two parts: left 2*3 and right 5.
 * The product is left*right. We can get lefts and rights
 * <p>
 * Numbers:     2    3    4     5
 * Lefts:            2  2*3 2*3*4
 * Rights:  3*4*5  4*5    5
 * <p>
 * Let’s fill the empty with 1:
 * <p>
 * Numbers:     2    3    4     5
 * Lefts:       1    2  2*3 2*3*4
 * Rights:  3*4*5  4*5    5     1
 */
/**
 * Problem: Return an array where res[i] is the product of all nums except nums[i], without division.
 * https://leetcode.com/problems/product-of-array-except-self/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each index i, start with product = 1.
 *  - Loop j over the whole array and multiply nums[j] into product when j != i.
 *  - Store product in res[i].
 * Time: O(n^2), Space: O(1) extra
 * Why not enough: quadratic; the "total product / nums[i]" shortcut is forbidden (no division) and fails on zeros.
 *
 * Approach 2: Prefix and Suffix Products
 * Algorithm:
 *  - Set res[0] = 1 and fill res[i] = res[i - 1] * nums[i - 1] (product of everything left of i).
 *  - Keep a running variable right = 1.
 *  - Walk i from n-1 down to 0, doing res[i] *= right.
 *  - Then update right *= nums[i]; return res.
 * Time: O(n), Space: O(1) extra
 *
 * Follow-ups / Watch out:
 *  - Zeros: one zero makes every other result 0, two zeros make all results 0; the prefix/suffix method handles this naturally, division does not.
 *  - If division were allowed, handle zero counts separately.
 *  - Overflow: products can exceed int range for long arrays; ask about guarantees or use long / modulo.
 *  - Empty array would throw on res[0] = 1; a single element returns [1].
 */
public class ProductExceptSelf {
    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        res[0] = 1;
        
        for (int i = 1; i < n; i++) {
            res[i] = res[i - 1] * nums[i - 1];
        }
        // once building the left product instead of having a new array to calculate rightsum
        // we use a variable to store last seen value 
        // for number                 2    3    4     5
        // the left product array is  1    2  2*3 2*3*4

        // for rightProd during step1 2    3    4     5  right is 1 so last product value retained
        //                                         2*3*4   
        // during step 2 the right becomes 5(1*nums[i]=>5)
        // so for value 4(length-2) the left product is 2*3 multiplying with 5 becomes 2*3*5
        // during step 3 the right is updated to (5*nums[i]=>4) 20
        int right = 1;
        for (int i = n - 1; i >= 0; i--) {
            res[i] *= right;
            right *= nums[i];
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(productExceptSelf(new int[] { 1, 2, 3, 4, 5 })));
    }
}