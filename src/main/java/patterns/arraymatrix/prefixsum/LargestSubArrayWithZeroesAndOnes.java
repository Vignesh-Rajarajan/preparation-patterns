package patterns.arraymatrix.prefixsum;

import java.util.HashMap;

/**
 * https://www.geeksforgeeks.org/largest-subarray-with-equal-number-of-0s-and-1s/
 * Given an array containing only 0s and 1s, find the largest subarray which contains equal no of 0s and 1s.
 * Expected time complexity is O(n).
 */
/**
 * Problem: Find the largest sub-array of a 0/1 array that has equal numbers of 0s and 1s.
 * https://www.geeksforgeeks.org/largest-subarray-with-equal-number-of-0s-and-1s/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate through the array with an index i from 0 to n-1.
 *  - For each i, extend j from i to n-1, counting zeros and ones in arr[i..j].
 *  - When the counts are equal, update maxLength with j - i + 1.
 * Time: O(n^2), Space: O(1)
 * Why not enough: expected O(n); mapping 0 to -1 turns it into a zero-sum search solvable with a hash map.
 *
 * Approach 2: Prefix Sum + Hash Map
 * Algorithm:
 *  - Replace every 0 in arr with -1 so an equal count means a zero-sum sub-array.
 *  - Iterate i, accumulating sum; if sum == 0 the prefix [0..i] qualifies, so maxLength = i + 1.
 *  - If sum was seen before in map, the span from map.get(sum)+1 to i qualifies; update maxLength and endingIndex.
 *  - Otherwise store the first index of sum in map; finally restore arr and return maxLength.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Only the first occurrence of each prefix sum is stored, otherwise the span would shrink.
 *  - No valid sub-array returns 0 (endingIndex stays -1, so the printed range is meaningless).
 *  - The method mutates the input and restores it afterwards; avoid this by using a +1/-1 delta directly while summing.
 *  - Variation: equal counts of three symbols, or 2D largest square/rectangle with equal 0s and 1s.
 */
class LargestSubArrayWithZeroesAndOnes {
    /**
     * The concept of taking cumulative sum, taking 0’s as -1 will help us in optimising the approach.
     * While taking the cumulative sum, there are two cases when there can be a sub-array with equal number of 0’s and 1’s
     * When cumulative sum=0, which signifies that sub-array from index (0) till present index has equal number of 0’s and 1’s.
     * <p>
     * When we encounter a cumulative sum value which we have already encountered before,
     * which means that sub-array from the previous index+1 till the present index has equal number of 0’s and 1’s as they give a cumulative sum of 0 .
     *
     */
    int maxLen(int[] arr, int n) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLength = 0;
        int endingIndex = -1;

        for (int i = 0; i < n; i++) {
            arr[i] = (arr[i] == 0) ? -1 : 1;
        }

        for (int i = 0; i < n; i++) {
            sum += arr[i];

            if (sum == 0) {  // To handle sum=0 at last index
                maxLength = i + 1;
                endingIndex = i;
            }
            // If this sum is seen before,
            // then update max_len if required
            if (map.containsKey(sum)) {
                if (maxLength < i - map.get(sum)) {
                    maxLength = i - map.get(sum);
                    endingIndex = i;
                }
            } else
                map.put(sum, i);
        }

        for (int i = 0; i < n; i++) {
            arr[i] = (arr[i] == -1) ? 0 : 1;
        }

        int start = endingIndex - maxLength + 1;
        System.out.println(start + " to " + endingIndex);

        return maxLength;
    }

    public static void main(String[] args) {
        LargestSubArrayWithZeroesAndOnes sub = new LargestSubArrayWithZeroesAndOnes();
        int arr[] = {0, 0, 0, 1, 0, 1, 1};
        int n = arr.length;

        sub.maxLen(arr, n);
    }
}