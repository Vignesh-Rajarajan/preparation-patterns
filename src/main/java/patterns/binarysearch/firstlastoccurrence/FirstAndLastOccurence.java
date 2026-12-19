package patterns.binarysearch.firstlastoccurrence;

/**
 * https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/submissions/
 */
/**
 * https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/submissions/
 * Problem: Find the first and last index of target in a sorted array, or [-1, -1] if absent.
 *
 * Method: searchRange()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate through the array with an index i from 0 to n-1.
 *  - Record first = i at the first index where nums[i] == target.
 *  - Keep updating last = i for every later match.
 *  - Return [first, last], or [-1, -1] if never found.
 * Time: O(n), Space: O(1)
 * Why not enough: with many duplicates or large n, two binary searches give O(log n).
 *
 * Approach 2: Lower Bound Twice
 * Algorithm:
 *  - Call binarySearch(nums, target) (lower bound, left < right) to get first.
 *  - If first == nums.length or nums[first] != target, return [-1, -1].
 *  - Call binarySearch(nums, target + 1) to get last, the first index of a larger value.
 *  - Set result[1] = last if nums[last] == target, else last - 1; result[0] = first.
 * Time: O(log n), Space: O(1)
 *
 * Method: searchRangeII()
 * Approach 3: Two Binary Searches (Boundary Search)
 * Algorithm:
 *  - First search with low/high: on nums[mid] == target set ans[0] = mid and move high = mid - 1.
 *  - Otherwise move low = mid + 1 if target > nums[mid], else high = mid - 1.
 *  - Reset low = 0, high = nums.length - 1 for the second search.
 *  - On nums[mid] == target set ans[1] = mid and move low = mid + 1; return ans.
 * Time: O(log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Target + 1 trick can overflow when target == Integer.MAX_VALUE; prefer a dedicated upper-bound search.
 *  - Empty array, target absent, and all elements equal to target must be handled; check first == nums.length before reading nums[first].
 *  - Follow-up: count occurrences as last - first + 1 in O(log n).
 */
public class FirstAndLastOccurence {

    public int[] searchRange(int[] nums, int target) {
        int[] result = new int[]{-1, -1};
        if (nums.length == 0) return result;

        int first = binarySearch(nums, target);

        if (first == nums.length || nums[first] != target) return result;

        result[0] = first;
        int last = binarySearch(nums, target + 1);

        result[1] = nums[last] == target ? last : last - 1;

        return result;

    }

    public int binarySearch(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] >= target) {
                right = mid;
            } else {
                left = mid + 1;

            }
        }

        return left;
    }
    public int[] searchRangeII(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        int[] ans = {-1 , -1};

        if(nums.length < 1){
            return ans;
        }
        while(low <= high){ //Binary search for 1st occurrence
            int mid = (low + high)/2;
            if(target == nums[mid]){
                ans[0] = mid;
                high = mid -1; //searching on the left half
            }
            else if(target > nums[mid]){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }

        low = 0; //Binary search for 2nd occurrence
        high = nums.length - 1;
        while(low <= high){
            int mid = (low + high)/2;
            if(target == nums[mid]){
                ans[1] = mid;
                low = mid + 1; //searching on the right half
            }
            else if(target > nums[mid]){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return ans;
    }
}