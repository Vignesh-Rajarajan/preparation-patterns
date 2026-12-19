package patterns.bitmanipulation.hammingweight;

/**
 * https://leetcode.com/problems/number-of-1-bits/discuss/55099/Simple-Java-Solution-Bit-Shifting
 */
/**
 * Problem: Count the number of set bits (1s) in an integer.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Initialize count = 0.
 *  - Loop i from 0 to 31.
 *  - If (n >> i & 1) == 1, increment count.
 *  - Return count.
 * Time: O(32), Space: O(1)
 * Why not enough: always runs 32 iterations even when few bits are set; Kernighan's trick runs once per set bit.
 *
 * Approach 2: Brian Kernighan's Algorithm
 * Algorithm:
 *  - Initialize count = 0.
 *  - While n != 0, apply n &= (n - 1) which clears the lowest set bit.
 *  - Increment count on each iteration.
 *  - Return count.
 * Time: O(k) where k = number of set bits, Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Follow-up: called many times - precompute a 256 or 65536 entry table, or use Integer.bitCount (hardware popcnt).
 *  - Pitfall: for negative n use n != 0 with n &= n - 1 (works) but not a loop with n >> 1 (infinite loop due to sign extension); use >>> instead.
 *  - Edge: n = 0 returns 0, n = -1 (all ones) returns 32.
 */
public class SetBitCount {
    public static int hammingWeight(int n) {
        int count = 0;

        while (n != 0) {
            n &= (n - 1);
            count++;
        }

        return count;
    }

    public static void main(String[] args) {
        System.out.println(hammingWeight(00000000000000000000000000001011));
    }
}
