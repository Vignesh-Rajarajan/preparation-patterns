package patterns.strings;


import java.util.Arrays;

/**
 * https://leetcode.com/problems/total-appeal-of-a-string
 */
/**
 * https://leetcode.com/problems/total-appeal-of-a-string
 * Problem: Return the total appeal (number of distinct characters) summed over all substrings of s.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every substring with indices i and j.
 *  - Count its distinct characters using a set or 26-slot array.
 *  - Add the count to the total appeal.
 * Time: O(n^2), Space: O(1)
 * Why not enough: too slow for large n; contribution counting by last occurrence is linear.
 *
 * Approach 2: Contribution Counting
 * Algorithm:
 *  - Keep lo[26] with the last occurrence index of each character, initialised to -1.
 *  - For each i, compute right = l - i - 1 and the character index cc.
 *  - If the character is new, left = i; otherwise left = (i - lo[cc]) - 1.
 *  - Add (left + 1) * (right + 1) to ans.
 *  - Set lo[cc] = i and return ans.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Contribution of s[i] is (i - last[s[i]]) * (n - i); the code splits this as (left+1)*(right+1).
 *  - Answer can exceed int - use long.
 *  - Contrast with the sibling problem that counts characters appearing exactly once.
 */
public class UniqueCharactersInSubStringII {


    /**
     * Consider string "bcde"
     * <p>
     * 🎯 lets talk about character 'c' that in how many substrings this 'c' will be counted as unique string
     * ::: left no of characters on L.H.S of 'c' = left
     * ::: left no of characters on R.H.S of 'c' = right
     * Then total possible substrings containing this 'c' = (left+1) x (right+1)
     * <p>
     * Thus contributions for c = 2 * 3 = 6
     * and those 6 substrings are ( bc, bcd, bcde, c, cd, cde )
     * <p>
     * So we can say that every character will have contribution of (left+1)x(right+1) to the ans.
     * <p>
     * 🎯 But there is one small catch here !
     * What if characters are same ?? then only one of those characters will have contribution in any substring containing them.
     * "acca"
     * Here first 'c' will for sure have a contribution = (left+1)x(right+1) = 2 x 3 = 6
     * but for second 'c' Left region will be reduced till the rightmost 'c' on leftside. So the value of left for second 'c' will be = 0 !!
     * Right will have no change.
     * So contribution for second 'c' = 1 x 2 = 2;
     * <p>
     * This way we can calculate the contribution for each and every character in just one for loop.
     */
    public long appealSum(String s) {
        int l = s.length();
        int[] lo = new int[26];  //store the last occurrence index of every character
        Arrays.fill(lo, -1);
        long ans = 0;
        for (int i = 0; i < l; i++) {
            int cc = s.charAt(i) - 'a';
            int right = l - i - 1;
            int left;

            int last = lo[cc];
            if (last == -1) left = i;
            else
                left = (i - last) - 1; // this is to ensure that contribution for duplicate char will skip from the prev last seen position
            ans += (left + 1) * (right + 1);
            lo[cc] = i;
        }
        return ans;

    }
}
