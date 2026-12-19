package patterns.stack.monotonicstack;

import java.util.*;

/**
 * Problem: Next greater / smaller element variants using stacks.
 *
 * Method: nextGreaterElementBruteForce()
 * Approach 1: Brute Force
 * Algorithm:
 *  - Map each value of nums2 to its index in hash.
 *  - For each nums1[i], scan j from hash.get(nums1[i]) + 1 to the end of nums2.
 *  - First nums2[j] > nums1[i] is the answer, else -1.
 * Time: O(n * m), Space: O(m)
 *
 * Method: nextGreaterElementCircularBruteForce()
 * Approach 2: Brute Force (doubled array)
 * Algorithm:
 *  - Copy nums twice into doublenums.
 *  - For each i, scan j from i + 1 over doublenums.
 *  - First doublenums[j] > doublenums[i] is res[i]; default -1.
 * Time: O(n^2), Space: O(n)
 *
 * Method: printNGE()
 * Approach 3: Monotonic Stack (right to left)
 * Algorithm:
 *  - Iterate i from n-1 to 0.
 *  - Pop while s.peek() <= arr[i].
 *  - nge[i] = stack empty ? -1 : s.peek(); push arr[i].
 * Time: O(n), Space: O(n)
 *  - Brute force (not implemented here): for each i scan right until a larger element is found. Time: O(n^2), Space: O(1).
 *
 * Method: nextGreaterElementCircular()
 * Approach 4: Monotonic Stack (circular, 2n pass)
 * Algorithm:
 *  - Iterate i from 2n-1 down to 0 using index i % nums.length.
 *  - Pop while nums[deque.peek()] <= nums[i % nums.length].
 *  - result[i % n] = deque empty ? -1 : nums[deque.peek()]; push i % n.
 * Time: O(n), Space: O(n)
 *
 * Method: prevSmallerElement()
 * Approach 5: Monotonic Stack (left to right)
 * Algorithm:
 *  - Pop while nums[stack.peek() % n] > nums[i % n].
 *  - res[i % n] = stack empty ? -1 : nums[stack.peek() % n].
 *  - Push i.
 * Time: O(n), Space: O(n)
 *  - Brute force (not implemented here): for each i scan left until a smaller element is found. Time: O(n^2), Space: O(1).
 *
 * Method: count_NGEs()
 * Approach 6: Monotonic Stack (stack size)
 * Algorithm:
 *  - Iterate i from N-1 to 0, popping while arr[stack.peek()] <= arr[i].
 *  - result[i] = stack.size() (number of greater elements to the right); push i.
 *  - Answer each query with result[indices[i]].
 * Time: O(N + queries), Space: O(N)
 *  - Brute force (not implemented here): for each query index scan right and count elements greater than arr[index]. Time: O(N * queries), Space: O(1).
 *
 * Method: nextGreaterElement()
 * Approach 7: Monotonic Stack + HashMap
 * Algorithm:
 *  - Scan nums2 from the end, pop while arrayDeque.peek() <= nums2[i].
 *  - cache.put(nums2[i], stack empty ? -1 : peek) and push nums2[i].
 *  - result[i] = cache.get(nums1[i]).
 * Time: O(n + m), Space: O(m)
 *
 * Follow-ups / Watch out:
 *  - Strictly greater versus greater-or-equal changes the pop condition when duplicates exist.
 *  - Circular arrays need a 2n pass with index modulo n.
 *  - In the nums1 subset-of-nums2 variant values are distinct, so a HashMap works.
 *  - count_NGEs relies on the stack size equalling the number of greater elements to the right.
 */
class NextGreaterElement {

    static int arr[] = {1, 3, 4, 2};

    // 9,1,2,3,4,5,6,7
    public static void printNGE() {
        Stack<Integer> s = new Stack<>();
        int[] nge = new int[arr.length];

        for (int i = arr.length - 1; i >= 0; i--) {

            while (!s.empty() && s.peek() <= arr[i]) {
                s.pop();
            }
            nge[i] = s.empty() ? -1 : s.peek();
            s.push(arr[i]);

        }
        for (int i = 0; i < arr.length; i++)
            System.out.println(arr[i] + " --> " + nge[i]);

    }

    //     Input: [1,2,1]
    // Output: [2,-1,2]
    // Explanation: The first 1's next greater number is 2
    // The number 2 can't find next greater number;
    // The second 1's next greater number needs to search circularly, which is also 2.
    public static int[] nextGreaterElementCircular(int[] nums) {
        if (nums == null || nums.length == 0) return new int[0];
        int[] result = new int[nums.length];
        Arrays.fill(result, -1);
        Deque<Integer> deque = new ArrayDeque<>();
        // to mimic the circular array we iterate for 2*n because input [1,2,1] will be like [1,2,1,1,2,1]
        // and we take mod of 'n' to update the correct index
        for (int i = 2 * nums.length - 1; i >= 0; --i) {

            while (!deque.isEmpty() && nums[deque.peek()] <= nums[i % nums.length]) {
                deque.pop();
            }
            // The stack is either empty, when no "greater element" is found to the right of nums[i],
            // or contains the next greater element of nums[i] at the top.
            result[i % nums.length] = deque.isEmpty() ? -1 : nums[deque.peek()];

            // Push i into stack, so that nums[i-1] will compare with nums[i] first, before falling back to
            // the next greater element of nums[i]
            deque.push(i % nums.length);
        }

        return result;
    }

    public static int[] prevSmallerElement(int[] nums) {
        int[] res = new int[nums.length];
        Arrays.fill(res, -1);
        int n = nums.length;
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < nums.length; i++) {
            while (!stack.isEmpty() && nums[stack.peek() % n] > nums[i % n]) {
                stack.pop();
            }
            res[i % n] = stack.isEmpty() ? -1 : nums[stack.peek() % n];
            stack.push(i);
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(prevSmallerElement(new int[]{4, 5, 2, 10, 8})));

    }

    public static int[] count_NGEs(int N, int arr[], int queries, int indices[]) {
        int[] result = new int[N];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = N - 1; i >= 0; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] <= arr[i]) {
                stack.pop();
            }
            result[i] = stack.size();
            stack.push(i);
        }
        int[] ans = new int[queries];
        for (int i = 0; i < queries; i++) {
            ans[i] = result[indices[i]];
        }
        return ans;
    }

    // https://leetcode.com/problems/next-greater-element-i/
    // We process nums2 from end to beginning because the "next greater element" for any number is to its right
    // By starting from the end, we maintain information about elements we've already seen
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Deque<Integer> arrayDeque = new ArrayDeque<>();
        int[] result = new int[nums1.length];
        Map<Integer, Integer> cache = new HashMap<>();
        for (int i = nums2.length - 1; i >= 0; i--) {
            while (!arrayDeque.isEmpty() && arrayDeque.peek() <= nums2[i]) {
                arrayDeque.pop();
            }
            if (arrayDeque.isEmpty()) {
                cache.put(nums2[i], -1);
            } else {
                cache.put(nums2[i], arrayDeque.peek());
            }
            arrayDeque.push(nums2[i]);
        }

        //The solution works because:
        //All elements of nums1 are guaranteed to be in nums2 (problem constraint)
        //We've precomputed next greater elements for EVERY element in nums2
        for (int i = 0; i < nums1.length; i++) {
            result[i] = cache.get(nums1[i]);
        }

        return result;
    }

    public int[] nextGreaterElementBruteForce(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> hash = new HashMap<>();
        for (int i = 0; i < nums2.length; i++) {
            hash.put(nums2[i], i);
        }

        int[] res = new int[nums1.length];
        int j;

        for (int i = 0; i < nums1.length; i++) {
            for (j = hash.get(nums1[i]) + 1; j < nums2.length; j++) {
                if (nums1[i] < nums2[j]) {
                    res[i] = nums2[j];
                    break;
                }
            }
            if (j == nums2.length) {
                res[i] = -1;
            }
        }

        return res;
    }

    public int[] nextGreaterElementCircularBruteForce(int[] nums) {
        int[] res = new int[nums.length];
        int[] doublenums = new int[nums.length * 2];
        System.arraycopy(nums, 0, doublenums, 0, nums.length);
        System.arraycopy(nums, 0, doublenums, nums.length, nums.length);
        for (int i = 0; i < nums.length; i++) {
            res[i] = -1;
            for (int j = i + 1; j < doublenums.length; j++) {
                if (doublenums[j] > doublenums[i]) {
                    res[i] = doublenums[j];
                    break;
                }
            }
        }
        return res;
    }
}
