package patterns.bitmanipulation;

// https://leetcode.com/problems/bitwise-and-of-numbers-range/
/**
 * Problem: Return the bitwise AND of all numbers in the range [left, right].
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Initialize result = left.
 *  - Loop num from left+1 to right.
 *  - AND result with num each step: result &= num.
 *  - Return result (can stop early once result == 0).
 * Time: O(right - left), Space: O(1)
 * Why not enough: range can be ~2^31 wide, far too slow.
 *
 * Approach 2: Common Prefix Shift
 * Algorithm:
 *  - Start with shift = 0.
 *  - While left < right, right-shift both left and right by 1.
 *  - Increment shift on each iteration.
 *  - When left == right, the common binary prefix remains.
 *  - Return left << shift to restore the prefix with trailing zeros.
 * Time: O(log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Edge: left == right returns left; left == 0 returns 0; right = Integer.MAX_VALUE must not overflow a loop counter (use long in the brute force).
 *  - Variation: Brian Kernighan style - keep doing right &= right - 1 while right > left; same answer in O(log n).
 *  - Pitfall: the code assumes left <= right; the main() call passes (1024, 512), which silently returns a wrong result.
 */
public class BitwiseRange {


    // https://www.youtube.com/watch?v=j3XRFREnPWI
    // the reason here is there is a common prefix between the two numbers
    // we find the common prefix and then shift it to the left
    // this is a property of bitwise and

    public static int rangeBitwiseAnd(int left, int right) {
        int shift = 0;
        System.out.println("le: " + Integer.toBinaryString(left));
        System.out.println("ri: " + Integer.toBinaryString(right));
        System.out.println("#########");
        while (left < right) {
            left >>= 1;
            right >>= 1;
            System.out.println("le : " + Integer.toBinaryString(left));
            System.out.println("ri : " + Integer.toBinaryString(right));
            shift++;
        }

        return left << shift;
    }

    public static void main(String[] args) {
        System.out.println(rangeBitwiseAnd(1024, 512));
    }
}
