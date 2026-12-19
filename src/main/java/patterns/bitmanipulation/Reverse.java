package patterns.bitmanipulation;

// https://leetcode.com/problems/reverse-bits/
/**
 * Problem: Reverse the bits of a 32-bit integer.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Convert n to a 32-character binary string.
 *  - Reverse the string.
 *  - Parse it back with Integer.parseUnsignedInt(str, 2).
 *  - Return the result.
 * Time: O(32), Space: O(32)
 * Why not enough: uses extra string memory and parsing; bit operations do it in place.
 *
 * Approach 2: Bit-by-Bit
 * Algorithm:
 *  - Initialize ans = 0.
 *  - For i from 0 to 31, extract bit = n >> i & 1.
 *  - Place it at the mirrored position with ans |= (bit << 31 - i).
 *  - Return ans.
 * Time: O(32), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Follow-up: called many times - cache reversed bytes in a lookup table or reverse by swapping halves (16/8/4/2/1 bit masks) for O(log 32).
 *  - Pitfall: use << and | with signed int carefully; use >>> instead of >> if shifting n right to avoid sign extension.
 *  - Edge: 0 stays 0 and -1 (all ones) stays -1.
 */
public class Reverse {

    public int reverseBits(int n) {
        int ans =0;
        for(int i=0;i<=31;i++){
            int bit = n>>i & 1;
            ans|=(bit<<31-i);
        }
        return ans;
    }
}
