package patterns.backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * Return all non-negative integers of length N such that the absolute difference between every two consecutive digits is K.
 *
 * Note that every number in the answer must not have leading zeros except for the number 0 itself.
 * For example, 01 has one leading zero and is invalid, but 0 is valid.
 *
 * You may return the answer in any order.
 *
 * Input: N = 3, K = 7
 * Output: [181,292,707,818,929]
 * Explanation: Note that 070 is not a valid number, because it has leading zeroes.
 *
 * Input: N = 2, K = 1
 * Output: [10,12,21,23,32,34,43,45,54,56,65,67,76,78,87,89,98]
 */
/**
 * https://leetcode.com/problems/numbers-with-same-consecutive-differences/
 * Problem: Return all N-digit numbers (no leading zeros) where adjacent digits differ by exactly K.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate over every N-digit number from 10^(N-1) to 10^N - 1 (plus 0 when N == 1).
 *  - For each number check every pair of adjacent digits for an absolute difference of K.
 *  - Add the number to the result if all pairs pass.
 * Time: O(10^N * N), Space: O(1)
 * Why not enough: it scans all 9 * 10^(N-1) numbers, while the DFS only extends digits by +K or -K and generates just the valid ones.
 *
 * Approach 2: DFS over digit tree
 * Algorithm:
 *  - If N == 1, add 0 to result; start dfs(N - 1, K, result, i) for each leading digit i in 1..9.
 *  - In dfs, when N == 0 add num to result.
 *  - Let lastDigit = num % 10; if lastDigit >= K recurse with num * 10 + lastDigit - K.
 *  - If K > 0 and K + lastDigit < 10 recurse with num * 10 + lastDigit + K (K > 0 avoids duplicates).
 * Time: O(9 * 2^N), Space: O(N)
 *
 * Follow-ups / Watch out:
 *  - K == 0 makes +K and -K identical, so only one branch is taken; otherwise numbers like 11 would be duplicated.
 *  - N == 1 must include 0 (and every digit 1..9 is also valid) because the leading-zero rule excludes only multi-digit numbers.
 *  - Result order is not required; BFS level by level gives the same set.
 *  - Result is converted to an int[] at the end; for large N this fits int only up to N = 9.
 */
public class NumberWithSameConsequtiveDifference {

    // the idea is to create a tree with dfs of depth N and in each step(level) we add and subract the K to
    // the last element and check if it falls under the boundray (0> && <10)
    // for N=3 and K=2
    //        1
    //  -K   / \ +K
    //    -2    3
    //         / \
    //        1   5 --> end of tree because N=3

    public int[] numsSameConsecDiff(int N, int K) {
        List<Integer> result= new ArrayList<>();
        if(N==1) result.add(0);

        for(int i=1;i<10;i++){
            dfs(N-1, K, result, i);
        }
        int[] ret = new int[result.size()];
        for(int i = 0;i < ret.length;i++)
            ret[i] = result.get(i);
        return ret;
    }

    public void dfs(int N, int K, List<Integer> result, int num){
        if(N==0) {
            result.add(num);
            return;
        }
        int lastDigit= num%10;

        if(lastDigit>=K) dfs(N-1,K,result,num*10+lastDigit-K);
        if(K>0 && K+lastDigit<10) dfs(N-1,K,result,num*10+lastDigit+K);
    }


}
