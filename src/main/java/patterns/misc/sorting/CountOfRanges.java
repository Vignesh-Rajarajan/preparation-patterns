package patterns.misc.sorting;

/**
 * https://leetcode.com/problems/count-of-range-sum/
 */
/**
 * Problem: Count subarray sums that lie within [lower, upper].
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Build prefix sums sum[0..n] using long.
 *  - For each pair left < right, compute sum[right] - sum[left].
 *  - If it lies in [lower, upper], increment count.
 *  - Return count.
 * Time: O(n^2), Space: O(n)
 * Why not enough: n up to 10^5 makes this too slow; merge sort counts pairs while sorting.
 *
 * Approach 2: Prefix Sums + Merge Sort
 * Algorithm:
 *  - Build prefix array sum with sum[i] = sum[i - 1] + nums[i - 1].
 *  - Count pairs (left < right) with lower <= sum[right] - sum[left] <= upper using merge sort on sum.
 *  - In merge(), for each left in the left half advance low while sum[low] - sum[left] < lower.
 *  - Advance high while sum[high] - sum[left] <= upper, then add (high - low) to count.
 *  - Merge into temp (right elements smaller than sum[left] go first) and copy back to sum.
 * Time: O(n log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Overflow: prefix sums must be long; int overflows with values near 2^31.
 *  - Follow-up: alternatives are a BIT or segment tree over compressed prefix sums.
 *  - Edge: empty array returns 0; lower > upper; negative values (rules out sliding window).
 *  - Pitfall: the two pointers low/high only work because both halves are sorted.
 */
public class CountOfRanges {

    int count = 0;
    int lower;
    int upper;

    public int countRangeSum(int[] nums, int lower, int upper) {
        long[] sum = new long[nums.length + 1];
        long[] temp = new long[nums.length + 1];
        sum[0] = 0;
        this.lower = lower;
        this.upper = upper;
        for (int i = 1; i <= nums.length; i++) {
            sum[i] = sum[i - 1] + nums[i - 1];
        }

        mergesort(sum, 0, sum.length - 1, temp);
        return count;
    }

    private void mergesort(long[] sum, int start, int end, long[] temp) {
        if (start >= end) {
            return;
        }
        int mid = start + (end - start) / 2;
        mergesort(sum, start, mid, temp);
        mergesort(sum, mid + 1, end, temp);
        merge(sum, start, mid, end, temp);
    }

    private void merge(long[] sum, int start, int mid, int end, long[] temp) {
        int right = mid + 1;
        int index = start;
        int low = mid + 1, high = mid + 1;
        for (int left = start; left <= mid; left++) {
            while (low <= end && sum[low] - sum[left] < lower) {
                low++;
            }
            while (high <= end && sum[high] - sum[left] <= upper) {
                high++;
            }
            while (right <= end && sum[right] < sum[left]) {
                temp[index++] = sum[right++];
            }
            temp[index++] = sum[left];
            count += high - low;
        }
        while (right <= end) {
            temp[index++] = sum[right++];
        }

        for (int i = start; i <= end; i++) {
            sum[i] = temp[i];
        }
    }
}
