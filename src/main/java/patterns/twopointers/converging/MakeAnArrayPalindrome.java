package patterns.twopointers.converging;

import java.util.Arrays;

/**
 * tricky palindrome
 * https://www.geeksforgeeks.org/find-minimum-number-of-merge-operations-to-make-an-array-palindrome/
 */
/**
 * https://www.geeksforgeeks.org/find-minimum-number-of-merge-operations-to-make-an-array-palindrome/
 * Problem: Find the minimum number of merge operations (adding adjacent elements) to make an array a palindrome.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try all ways of merging adjacent elements recursively.
 *  - After each merge, check whether the array is a palindrome.
 *  - Return the minimum number of merges across all attempts.
 * Time: exponential, Space: O(n)
 * Why not enough: exponential search; the greedy rule (merge the smaller side) is optimal in O(n).
 *
 * Approach 2: Converging Two Pointers with Merge
 * Algorithm:
 *  - Start with i = 0 and j = n - 1 and ans = 0.
 *  - If arr[i] == arr[j], move inward: i++ and j--.
 *  - If arr[i] > arr[j], merge the right pair: j-- then arr[j] += arr[j + 1] and ans++.
 *  - Otherwise merge the left pair: i++ then arr[i] += arr[i - 1] and ans++.
 *  - Repeat while i <= j and return ans.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Works because all numbers are positive; zero or negative values break the greedy argument.
 *  - Merging happens on the side with the smaller end value.
 *  - The input array is modified in place - copy it if the caller needs the original.
 */
class MakeAnArrayPalindrome {

    static int findMinOps(int[] arr, int n) {
        int ans = 0;

        // Start from two corners
        for (int i = 0, j = n - 1; i <= j; ) {
            // If corner elements are same, problem reduces arr[i+1..j-1]
            if (arr[i] == arr[j]) {
                i++;
                j--;
            }
            // If left element is greater, then we merge right two elements
            else if (arr[i] > arr[j]) {
                // need to merge from tail.
                j--;
                arr[j] += arr[j + 1];
                ans++;
            }
            // Else we merge left two elements
            else {
                i++;
                arr[i] += arr[i - 1];
                ans++;
            }
        }
        System.out.println(Arrays.toString(arr));
        return ans;
    }

    public static void main(String[] args) {
        int arr[] = new int[]{1, 4, 5, 9, 1};
        System.out.println("Count of minimum operations is " + findMinOps(arr, arr.length));

    }
}