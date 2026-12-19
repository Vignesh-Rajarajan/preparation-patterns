package patterns.binarysearch;

/**
 * Problem: Find x in [1, n] such that sum(1..x) equals sum(x..n), or return -1.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate x from 1 to n.
 *  - Compute sum(1..x) = x * (x + 1) / 2 and sum(x..n) = total - sum(1..x-1).
 *  - Return x when both sums are equal.
 *  - Return -1 if none matches.
 * Time: O(n), Space: O(1)
 * Why not enough: sums can be computed in O(1) and x * x == total is monotonic, so O(log n) (or direct sqrt) works.
 *
 * Approach 2: Binary Search on Answer
 * Algorithm:
 *  - Compute total = n * (n + 1) / 2; the condition is x * x == total.
 *  - Set left = 0 and right = n.
 *  - While left < right, mid = (left + right) / 2; if mid * mid < total, left = mid + 1, else right = mid.
 *  - After the loop, return left if left * left - total == 0, otherwise -1.
 * Time: O(log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Closed form: x = sqrt(n * (n + 1) / 2); check it is a perfect square.
 *  - Use long for mid * mid and total when n is large to avoid int overflow.
 *  - n = 1 returns 1.
 */
public class PivotInteger {

    public int pivotInteger(int n) {

        int total = (n * (n + 1)) / 2;

        int left = 0;
        int right = n;

        while (left < right) {
            int mid = (left + right) / 2;

            if ((mid * mid - total) < 0) {
                left = mid + 1;
            } else {
                right = mid;
            }

        }

        return left * left - total == 0 ? left : -1;

    }
}
