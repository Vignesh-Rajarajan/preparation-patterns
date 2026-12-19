package patterns.bitmanipulation.hammingweight;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

// https://leetcode.com/problems/number-of-excellent-pairs/
/**
 * https://leetcode.com/problems/number-of-excellent-pairs/
 * Problem: Count distinct pairs (a, b) from nums where bitCount(a OR b) + bitCount(a AND b) >= k.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Dedupe nums into a set (pairs are over distinct values).
 *  - For every ordered pair (a, b) in the set, compute bitCount(a | b) + bitCount(a & b).
 *  - If the sum >= k, increment the answer.
 *  - Return the answer.
 * Time: O(n^2), Space: O(n)
 * Why not enough: n can be 10^5, so n^2 pairs is too slow; only the set-bit counts matter, so bucket by bitCount.
 *
 * Approach 2: Set Bit Count Buckets
 * Algorithm:
 *  - Dedupe nums into a set, since pairs are over distinct values.
 *  - For each a in set, increment count[Integer.bitCount(a)].
 *  - Use the identity bits(OR) + bits(AND) = bits(a) + bits(b).
 *  - For each i and j in 1..29, if i + j >= k add count[i] * count[j] to result.
 *  - Return result.
 * Time: O(n + 30^2), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Edge: (a, a) is a valid pair if 2 * bitCount(a) >= k; ordered pairs (a, b) and (b, a) both count.
 *  - Pitfall: answer needs long (up to ~10^10); duplicates in nums must be removed first.
 *  - Follow-up: k larger than 60 returns 0; bucket loop can use prefix sums of counts to avoid the 30 x 30 loop.
 */
public class ExcellentList {
    /**
     https://leetcode.com/problems/number-of-excellent-pairs/solutions/2370663/c-logic-explained-with-pictures/
     * If there are x set bits in a number and y set bits in b number
     * then the OR component is x+y-k where k is the number of set bits common in a&b
     * the AND component is k
     * so the final answer (AND+OR) is x+y-k+k = x+y
     * @param nums
     * @param k
     * @return
     */
    public long countExcellentPairs(int[] nums, int k) {
        long[] count = new long[30]; // 30 instead of 32 because the constraint of the problem is
                                    // 1E9 which can be considered as 2^30
        Set<Integer> set = Arrays.stream(nums).collect(HashSet::new, Set::add, Set::addAll);
        for (int a: set){
            count[Integer.bitCount(a)]++;
        }
        long result = 0L;
        for (int i=1;i<30;++i){
            for (int j=1;j<30;++j){
                if (i+j >= k){
                    // the reason we are multiplying the count[i] and count[j] is because
                    // if we have 2 elements with i bits and 3 elements with j bits, then
                    // we can have 2*3 = 6 excellent pairs
                    /**
                     * Array: nums = [4, 6, 7, 10]
                     * k = 5
                     * Count Array:
                     * count[2] = 2 (two numbers with 2 1s: 4 and 6)
                     * count[3] = 1 (one number with 3 1s: 7)
                     * count[4] = 1 (one number with 4 1s: 10)
                     * Multiplication:
                     * count[2] * count[3] = 2 * 1 = 2 (pairs: (4, 7), (6, 7))
                     * count[2] * count[4] = 2 * 1 = 2 (pairs: (4, 10), (6, 10))
                     * Total potential excellent pairs: 4
                     */
                    result+=count[i]*count[j];
                }
            }
        }
        return result;
    }
}
