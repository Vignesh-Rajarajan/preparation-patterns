package patterns.arraymatrix.prefixsum;

import java.util.HashMap;
import java.util.Map;

/**
 *  let's take an array with random values and K=5
 *   Si = sum till 0,.. ith pos
 *   Sj = sum till 0,..jth pos
 *
 *           [x,x,x,x,x,x,x,x,x,x,x,x,x]
 *                   Si           Sj
 *                   22           52
 *     at Si the remainder/surplus is 2
 *     at Sj the remainder/surplus is still 2
 *     that means  in between the subarry i...j the sum is divisible by K
 */
/**
 * Problem: Count sub-arrays whose sum is divisible by K.
 *
 * Brute Force (all methods, not implemented here):
 *  - Iterate through the array with an index i from 0 to n-1.
 *  - For each i, extend j from i to n-1 while maintaining a running sum of A[i..j].
 *  - If the running sum % K == 0, increment the result.
 *  - Time: O(n^2), Space: O(1)
 *  - Why not enough: n up to 3 * 10^4; two equal prefix remainders already imply a divisible span, so count remainders.
 *
 * Method: subarraysDivByK()
 * Approach 1: Prefix Sum Modulo + Hash Map
 * Algorithm:
 *  - Start with count = {0: 1} so prefixes divisible by K are counted.
 *  - For each a in A, update prefix = (prefix + a % K + K) % K (keeps it non-negative).
 *  - Add count.getOrDefault(prefix, 0) to res (equal remainders bound a divisible span).
 *  - Increment count for prefix.
 * Time: O(n), Space: O(K)
 *
 * Method: subarraysDivByKOptimised()
 * Approach 2: Prefix Sum Modulo + Count Array
 * Algorithm:
 *  - Use int[] map of size K with map[0] = 1.
 *  - Update prefix = (prefix + a % K + K) % K per element.
 *  - Add map[prefix] to res before incrementing it.
 *  - Increment map[prefix] and return res.
 * Time: O(n), Space: O(K)
 *
 * Follow-ups / Watch out:
 *  - Negative numbers: Java's % can return a negative remainder, hence the + K normalisation.
 *  - Seed the count with remainder 0 once, so prefixes that are themselves divisible get counted.
 *  - Result can reach n*(n+1)/2, which fits int for the stated limits but needs long beyond them.
 *  - Variation: longest or shortest sub-array divisible by K (store first index of each remainder instead of counts).
 */
public class SubArraySumDivisibleByK {

    public int subarraysDivByK(int[] A, int K) {
        Map<Integer, Integer> count = new HashMap<>();
        count.put(0, 1); //if the first prefix sum is 0, it need to be counted as a mod of K, right?
        // Rest of prefix sum from 1 to K-1 don't include the first prefix sum
        int prefix = 0, res = 0;
        for (int a : A) {
            //(prefix+a%K+K)%K is just a trick to make the remainder positive.
            prefix = (prefix + a % K + K) % K;
            res += count.getOrDefault(prefix, 0);
            count.put(prefix, count.getOrDefault(prefix, 0) + 1);
        }
        return res;
    }

    // A = [4,5,0,-2,-3,1], K = 5
    // step 1 : {0:1}          a=4    sum=4  mod=4  count = 0+0 =0
    // step 2 : {0:1,4:1}      a=5    sum=9  mod=4  count = 0+1 =1
    // step 3 : {0:1,4:2}      a=0    sum=9  mod=4  count = 1+2 =3
    // step 4 : {0:1,4:3}      a=-2   sum=7  mod=2  count = 3+0 =3  
    // step 6 : {0:1,4:3,2:1}  a=-3   sum=4  mod=4  count = 3+3 =6
    // step 7 : {0:1,4:4,2:1}  a=1    sum=5  mod=0  count = 6+1 =7
    public int subarraysDivByKOptimised(int[] A, int K) {
        int[] map = new int[K]; // this optimisation is when we do % we can have result at most K

        map[0] = 1;
        int prefix = 0, res = 0;
        for (int a : A) {
            prefix = (prefix + a % K + K) % K;
            // trick is to add the map[prefix] to result before incrementing it

            res += map[prefix];
            map[prefix]++;
        }
        return res;
    }
}
