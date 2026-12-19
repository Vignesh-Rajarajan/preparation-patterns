package patterns.dp.kadane;

/**
 * https://www.geeksforgeeks.org/maximum-product-subarray/
 *
 * Problem: Maximum sum / product of a contiguous subarray (plus the sum subarray's start/end indices).
 *
 * Method: maxProductSubArray()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every start i, set product = 1 and extend j from i to n-1.
 *  - Multiply product *= A[j] and update the best product after each step.
 *  - Return the best product.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; tracking both max and min ending here makes it one pass.
 *
 * Approach 2: Kadane-style DP tracking max and min
 * Algorithm:
 *  - State: maxHerePre / minHerePre = max / min product of a subarray ending at i-1 (min is kept because a negative flips it).
 *  - Base case: maxHerePre = minHerePre = maxsofar = A[0].
 *  - For each i: maxHere = max(A[i], maxHerePre*A[i], minHerePre*A[i]); minHere = min of the same three.
 *  - Update maxsofar = max(maxsofar, maxHere), then roll maxHerePre/minHerePre forward.
 *  - Answer = maxsofar.
 * Time: O(n), Space: O(1)
 *
 * Method: getMaxSubarray()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every start i, extend j from i to n-1 with a running sum of inputArr[i..j].
 *  - Whenever the running sum beats the best, record maxSum, start i and end j.
 *  - Return MaxSubarray(maxSum, start, end).
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; resetting the running sum when it goes negative gives O(n).
 *
 * Approach 2: Kadane's Algorithm with index tracking
 * Algorithm:
 *  - Add inputArr[i] to currSum; if currSum > maxSum, record maxSum, actualStart = start and end = i.
 *  - If currSum < 0, reset currSum = 0 and start = i + 1.
 *  - Return MaxSubarray(maxSum, actualStart, end).
 * Time: O(n), Space: O(1)
 *
 * Method: maxSubArray()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every start i, extend j from i to n-1 with a running sum of nums[i..j].
 *  - Keep the maximum running sum seen across all (i, j).
 *  - Return that maximum.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; Kadane keeps only the best sum ending at the current element.
 *
 * Approach 2: Kadane's Algorithm
 * Algorithm:
 *  - maxHere = best sum ending at the current element, max = best overall.
 *  - For each i in nums: maxHere = max(i, maxHere + i).
 *  - Update max = max(max, maxHere); answer = max.
 * Time: O(n), Space: O(1)
 *
 * Method: maxProduct()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every start i, extend j from i to n-1 with a running product of nums[i..j].
 *  - Keep the maximum product seen across all (i, j).
 *  - Return that maximum.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; prefix/suffix scans cover the optimal subarray in O(n).
 *
 * Approach 2: Prefix and suffix products (forward + reverse scan)
 * Algorithm:
 *  - Keep left = product from the start and right = product from the end, both initialised to 1.
 *  - If left or right becomes 0, reset it to 1 (a zero splits the array).
 *  - Multiply left *= nums[i] and right *= nums[n-i-1].
 *  - ans = max(ans, left, right); the best product is a prefix or suffix of a zero-free segment.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Product: a negative flips max and min, which is why both are tracked; a 0 resets the chain (the prefix/suffix version resets left/right to 1).
 *  - Overflow: products can exceed int range on long arrays; maxProduct already uses double, the others use int - mention long.
 *  - Sum version: all-negative input needs maxSoFar initialised to the first element or MIN_VALUE, not 0; getMaxSubarray resets start to i + 1 after a negative sum.
 *  - Follow-up: return the actual subarray for the product version too (track start index with max/min).
 */
public class MaximumProductSubarray {

    // 1, -2, -3, 0, 8, 7, -2
    public static int maxProductSubArray(int[] A) {

        if (A.length == 0) {
            return 0;
        }

        int maxHerePre = A[0];
        int minHerePre = A[0];
        int maxsofar = A[0];

        for (int i = 1; i < A.length; i++) {
            /**
             * maxHere is updated by taking the maximum value among:
             *
             *     Current number:
             *         This value will be picked if the accumulated product has been awful (even compared to the current number).
             *         This can happen when the current number has a preceding zero (e.g. [0,4]) or is preceded by a single negative number (e.g. [-3,5]).
             *
             *     Product of last max_so_far and current number:
             *         This value will be picked if the accumulated product has been steadily increasing (all positive numbers).
             *
             *     Product of last min_so_far and current number:
             *         This value will be picked if the current number is a negative number
             *         and the combo chain has been disrupted by a single negative number before
             *         (In a sense, this value is like an antidote to an already poisoned combo chain).
             */
            int maxHere = Math.max(Math.max(maxHerePre * A[i], minHerePre * A[i]), A[i]);
            int minHere = Math.min(Math.min(maxHerePre * A[i], minHerePre * A[i]), A[i]);
            maxsofar = Math.max(maxHere, maxsofar);
            maxHerePre = maxHere;
            minHerePre = minHere;
        }
        return maxsofar;
    }

    public static MaxSubarray getMaxSubarray(int[] inputArr) {
        MaxSubarray result;
        int start = 0;
        int end = 0;
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;
        int actualStart = 0;
        for (int i = 0; i < inputArr.length; i++) {

            currSum += inputArr[i];

            if (currSum > maxSum) {
                maxSum = currSum;
                actualStart = start;
                end = i;
            }

            if (currSum < 0) {
                currSum = 0;
                start = i + 1;
            }
        }
        if (start > end) {
            start = end;
        }

        result = new MaxSubarray(maxSum, actualStart, end);
        return result;

    }

    public static int maxSubArray(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int maxHere = 0;
        int max = Integer.MIN_VALUE;
        for (int i : nums) {
            maxHere = Math.max(i, maxHere + i);
            max = Math.max(maxHere, max);
        }

        return max;
    }

    public static void main(String[] args) {
        int arr[] = {1, -2, -3, 0, 8, 7, -2};
        System.out.println("Maximum Sub array sum is " + maxSubArray(arr));
        System.out.println("Maximum Sub array product is " + maxProductSubArray(arr));
    }

    /**
     * Simplest case.
     * Consider this array [1,2,3,-4,5,6].
     * We can think of -4 as dividing the array into 2 halves, [1,2,3] and [5,6].
     * The forward traversal yields the max as 6, while the reverse traversal yields 30.
     * <p>
     * Say the array has even number of negative numbers eg. [1,2,-3,-4,5,6].
     * Both forward and reverse traversals yield the same result, so it doesnt matter.
     * <p>
     * Say the array has multiple odd number of negative integers. eg. [1,2,-3,-4,-5, 6].
     * We can think of the "last" negative number in each traversal breaks the array to 2 halves.
     * In this case , the max array in forward traversal is the maximum of ([1,2,-3,-4] and [6]) which is 24.
     * In the reverse, the split is delimited by -3. So the max subarrray is teh maximum of ([6,-5,-4] and [2])
     * <p>
     * Hence, in the end, its all about the presence of odd or even number of negative integers.
     * In case of even, the product is always positive. In case of odd, the max product is limited by the last negative integer in each traversal.
     *
     * @param nums
     * @return
     */
    public int maxProduct(int[] nums) {

        int n = nums.length;
        double left = 1;
        double right = 1;
        double ans = nums[0];
        for (int i = 0; i < n; i++) {
            left = left == 0 ? 1 : left;
            right = right == 0 ? 1 : right;

            left *= nums[i];
            right *= nums[n - i - 1];
            ans = Math.max(ans, Math.max(left, right));
        }
        return (int) ans;

    }

    static class MaxSubarray {
        int maxSum;
        int startIndex;
        int endIndex;

        public MaxSubarray(int maxSum, int startIndex, int endIndex) {
            this.maxSum = maxSum;
            this.startIndex = startIndex;
            this.endIndex = endIndex;
        }
    }
}


