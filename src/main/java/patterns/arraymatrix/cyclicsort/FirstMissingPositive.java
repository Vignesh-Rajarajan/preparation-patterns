package patterns.arraymatrix.cyclicsort;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * https://leetcode.com/problems/first-missing-positive/
 * Method: firstMissingPositive(int[] nums)
 * Problem: Find the smallest missing positive integer in O(n) time and O(1) space.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each candidate k starting at 1, scan the array to see if k is present.
 *  - Return the first k that is absent.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; the answer lies in [1, n + 1], so indexes can mark presence.
 *
 * Approach 2: Cyclic Sort
 * Algorithm:
 *  - For each i, while nums[i] is in [1, n] and nums[nums[i] - 1] != nums[i], swap nums[i] to index nums[i] - 1.
 *  - Scan i from 0 to n-1 and return i + 1 for the first nums[i] != i + 1.
 *  - If every position matches, return n + 1.
 * Time: O(n), Space: O(1)
 *
 * Method: firstMissingPositiveWithExtraSpace(int[] nums)
 * Problem: Same as above, using extra space.
 *
 * Approach 1: Presence Array
 * Algorithm:
 *  - Create arr of size length + 1.
 *  - For each nums[i] in [1, length], mark arr[nums[i] - 1] = -1.
 *  - Scan arr and return the first index i where arr[i] != -1, as i + 1.
 * Time: O(n), Space: O(n)
 *
 * Method: findKMissingPositive(int[] A, int k)
 * Problem: Return the first k missing positive numbers.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each candidate k starting at 1, scan A to check presence.
 *  - Collect absent values until k numbers are found.
 * Time: O(n * (n + k)), Space: O(k)
 * Why not enough: quadratic scans; sorting into place avoids repeated lookups.
 *
 * Approach 2: Cyclic Sort + Extra Numbers Set
 * Algorithm:
 *  - Cyclic sort A so every value v in [1, n] sits at index v - 1.
 *  - Scan A; for each A[i] != i + 1 add i + 1 to missingNumbers and A[i] to extraNumbers.
 *  - While missingNumbers.size() < k, try candidate = n + j and add it if not in extraNumbers.
 *  - Return missingNumbers.
 * Time: O(n + k), Space: O(k)
 *
 * Follow-ups / Watch out:
 *  - Sorting gives O(n log n) with O(1) space but breaks the O(n) requirement.
 *  - Negatives, zeros and values larger than n must be ignored; duplicates would loop forever if the swap guard is missing.
 *  - Answer is always in [1, n + 1], so an array of n + 1 booleans is enough for the extra-space variant.
 */
public class FirstMissingPositive {

    public static void main(String[] args) {
        int[] arr = {3, 4, -1, 1};
        FirstMissingPositive fmp = new FirstMissingPositive();
        System.out.println(fmp.firstMissingPositive(arr));
        System.out.println(fmp.firstMissingPositiveWithExtraSpace(arr));
    }

    public int firstMissingPositive(int[] nums) {
        int n = nums.length;

        // 1. Cyclic Sort: Move each valid integer to its correct index
        for (int i = 0; i < n; i++) {
            //nums[i] > 0 && nums[i] <= n outliers can be skipped
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                swap(nums, i, nums[i] - 1);
            }
        }

        // 2. Find the first index that doesn't match its value
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }

        // 3. If all numbers 1 to n are present, return n + 1
        return n + 1;
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public int firstMissingPositiveWithExtraSpace(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 1;
        }
        int length = nums.length;
        int[] arr = new int[length + 1];
        for (int i = 0; i < length; i++) {
            if (nums[i] <= length && nums[i] > 0) {
                arr[--nums[i]] = -1;
            }
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != -1) {
                return ++i;
            }
        }
        return -1;
    }

    public List<Integer> findKMissingPositive(int[] A, int k) {
        int n = A.length;
        int i = 0;

        // 1. Cyclic Sort: Place numbers in their correct positions (1 at index 0, etc.)
        while (i < n) {
            if (A[i] > 0 && A[i] <= n && A[A[i] - 1] != A[i]) {
                swap(A, i, A[i] - 1);
            } else {
                i++;
            }
        }

        List<Integer> missingNumbers = new ArrayList<>();
        Set<Integer> extraNumbers = new HashSet<>();

        // 2. Find missing numbers within the range [1, n]
        for (i = 0; i < n && missingNumbers.size() < k; i++) {
            if (A[i] != i + 1) {
                missingNumbers.add(i + 1);
                extraNumbers.add(A[i]); // Store the "wrong" number to skip it later
            }
        }

        // 3. Find remaining missing numbers outside the range [1, n]
        for (int j = 1; missingNumbers.size() < k; j++) {
            int candidate = n + j;
            // Only add if this candidate wasn't already seen inside the array
            if (!extraNumbers.contains(candidate)) {
                missingNumbers.add(candidate);
            }
        }

        return missingNumbers;
    }
}