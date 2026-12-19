package patterns.slidingwindow.variablesize;

/**
 * https://www.geeksforgeeks.org/find-zeroes-to-be-flipped-so-that-number-of-consecutive-1s-is-maximized/
 * <p>
 * https://www.techiedelight.com/find-maximum-sequence-of-continuous-1s-can-formed-replacing-k-zeroes-ones/
 */
/**
 * https://www.geeksforgeeks.org/find-zeroes-to-be-flipped-so-that-number-of-consecutive-1s-is-maximized/
 *
 * Problem: Find the longest run of 1s that can be formed by flipping at most k zeroes.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each start i from 0 to n-1, set zeros = 0.
 *  - Extend j from i; when A[j] == 0, increment zeros.
 *  - Stop extending when zeros > k.
 *  - Otherwise update the longest length j - i + 1 and its start index.
 * Time: O(n^2), Space: O(1)
 * Why not enough: Each start rescans overlapping ranges; two pointers reuse the zero count.
 *
 * Approach 2: Sliding Window (variable size)
 * Algorithm:
 *  - Move right over A; if A[right] == 0, count++.
 *  - While count > k, if A[left] == 0 then count--; left++.
 *  - The window [left..right] now has at most k zeroes.
 *  - If right - left + 1 > window, update window and leftIndex = left, then print the result.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - To print which zeroes to flip, collect indices of 0 inside the best window.
 *  - k >= number of zeroes means the whole array; k == 0 is the plain longest run of 1s.
 *  - Ties: only a strictly longer window updates, so the first best window is reported.
 *  - Streaming bits: the window slides online, only the zero count is needed.
 */
class FlipZeroesToFormConsecutiveMaximumOnes {

    public static void longestSeq(int[] A, int k) {
        int left = 0;
        int count = 0;
        int window = 0;

        int leftIndex = 0;

        // 1, 1, 0, 1, 1, 0, 1, 1, 1, 1, 0, 0
        for (int right = 0; right < A.length; right++) {
            // if current element is 0, increase count of zeros in the
            // current window by 1
            if (A[right] == 0) {
                count++;
            }

            // window becomes unstable if number of zeros in it becomes
            // more than
            while (count > k) {
                // if we have found zero, decrement number of zeros in the
                // current window by 1
                if (A[left] == 0) {
                    count--;
                }
                left++;
            }

            // when we reach here, the window [left..right] contains at-most
            // k zeroes, and we update max window size and leftmost index
            // of the window
            if (right - left + 1 > window) {
                window = right - left + 1;
                leftIndex = left;
            }
        }

        System.out.println(
                "The longest sequence has length " + window + " from index " + leftIndex + " to " + (leftIndex + window
                        - 1));
    }

    // main function
    public static void main(String[] args) {
        int[] A = {1, 1, 0, 1, 1, 0, 1, 1, 1, 1, 0, 0};
        int k = 2;

        longestSeq(A, k);
    }
}
