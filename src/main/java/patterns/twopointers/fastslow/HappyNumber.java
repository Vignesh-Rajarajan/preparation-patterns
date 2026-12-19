package patterns.twopointers.fastslow;

import java.util.HashSet;
import java.util.Set;

/**
 * https://leetcode.com/problems/happy-number/
 */
/**
 * https://leetcode.com/problems/happy-number/
 * Problem: Determine whether repeatedly replacing n by the sum of squares of its digits reaches 1.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Simulate the digit-square process repeatedly.
 *  - Stop with true when the value reaches 1.
 *  - Stop with false after a fixed large iteration cap (e.g. 1000 steps) since a cycle must exist.
 * Time: O(cap * log n), Space: O(1)
 * Why not enough: relies on a heuristic cap; a set or Floyd's algorithm detects the cycle exactly.
 *
 * Approach 2: Hash Set Cycle Detection (isHappy)
 * Algorithm:
 *  - Return true if n == 1 and create a Set<Integer> seen.
 *  - Compute result as the sum of squares of the digits of n using n % 10 and n /= 10.
 *  - If seen.add(result) fails, a cycle exists so return false.
 *  - If result == 1 break and return true; otherwise set n = result and repeat.
 * Time: O(log n), Space: O(log n)
 *
 * Approach 3: Fast-Slow Pointers (isHappyOpt)
 * Algorithm:
 *  - Set slowRunner = n and fastRunner = getNext(n).
 *  - While fastRunner != 1 and slowRunner != fastRunner, move slowRunner = getNext(slowRunner).
 *  - Move fastRunner = getNext(getNext(fastRunner)).
 *  - Return fastRunner == 1.
 * Time: O(log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Known unhappy numbers all end in the cycle containing 4, so checking == 4 is a shortcut.
 *  - The sequence is bounded after the first step (max about 81 * digits), so cycle detection is cheap.
 *  - n <= 0 is not happy by definition - clarify input range.
 */
class HappyNumber {
    public boolean isHappy(int n) {
        if (n == 1) return true;

        Set<Integer> seen = new HashSet<>();

        while (true) {
            int result = 0;
            while (n > 0) {
                int temp = n % 10;
                result += temp * temp;
                n /= 10;
            }
            if (!seen.add(result)) return false;
            if (result == 1) break;
            seen.add(result);
            n = result;
        }

        return true;
    }

    public int getNext(int n) {
        int res = 0;
        while (n > 0) {
            int t = n % 10;
            res += t * t;
            n /= 10;
        }
        return res;
    }

    public boolean isHappyOpt(int n) {
        int slowRunner = n;
        int fastRunner = getNext(n);

        while (fastRunner != 1 && slowRunner != fastRunner) {
            slowRunner = getNext(slowRunner);
            fastRunner = getNext(getNext(fastRunner));
        }
        return fastRunner == 1;
    }

    public static void main(String[] args) {
        HappyNumber hn = new HappyNumber();
        System.out.println(hn.isHappyOpt(19));
    }
}