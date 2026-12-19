package patterns.binarysearch.onanswer;

/**
 * https://leetcode.com/problems/sqrtx
 */
/**
 * https://leetcode.com/problems/sqrtx
 * Problem: Return the integer square root (floor) of x.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate i from 1 upward while i * i <= x.
 *  - Track the last i that satisfies i * i <= x.
 *  - Return that i.
 * Time: O(sqrt(x)), Space: O(1)
 * Why not enough: sqrt(x) iterations are too slow for large x; squares are monotonic so binary search needs O(log x).
 *
 * Approach 2: Binary Search on Answer
 * Algorithm:
 *  - If x <= 1, return x; otherwise search min = 1 to max = x / 2.
 *  - Compute mid = (max + min) / 2 and compare mid * mid with x.
 *  - If equal return mid; if mid * mid <= x record ans = mid and set min = mid + 1.
 *  - Otherwise set max = mid - 1; finally return ans.
 * Time: O(log x), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Use long for mid * mid (or compare mid <= x / mid) to avoid int overflow near 2^31 - 1.
 *  - x = 0 and x = 1 return x.
 *  - Variation: precision to d decimals or Newton method for faster convergence.
 */
public class Sqrt {

    /**
     * square root of any number can not be greater than half of the number
     * since 3 is a number but sqrt 3 is greater than its half.
     */
    public int mySqrt(int x) {
        if(x <= 1)return x;
        long min = 1, max = x / 2, ans = -1, mid;
        while(min <= max){
            mid =  (max + min) / 2;
            if (mid*mid == x)return (int)mid;
            if (mid*mid <= x){
                ans = mid;
                min = mid + 1;
            }
            else max = mid - 1;
        }
        return (int)ans;
    }
}
