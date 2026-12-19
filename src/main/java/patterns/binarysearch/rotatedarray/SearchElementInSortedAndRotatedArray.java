package patterns.binarysearch.rotatedarray;

/**
 * https://leetcode.com/problems/search-in-rotated-sorted-array/
 * https://leetcode.com/problems/search-in-rotated-sorted-array-ii/
 */
/**
 * https://leetcode.com/problems/search-in-rotated-sorted-array/
 * https://leetcode.com/problems/search-in-rotated-sorted-array-ii/
 * Problem: Search a target in a rotated sorted array (distinct values, then with duplicates).
 *
 * Method: searchI()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate through the array with an index i from 0 to n-1.
 *  - Return i if nums[i] == target.
 *  - Return -1 if the loop ends.
 * Time: O(n), Space: O(1)
 * Why not enough: it ignores the sorted halves, which allow O(log n).
 *
 * Approach 2: Binary Search (one sorted half)
 * Algorithm:
 *  - Use start/end and mid; return mid if nums[mid] == target.
 *  - If nums[mid] >= nums[start], the left half is sorted: go left (end = mid - 1) if nums[start] <= target < nums[mid].
 *  - Otherwise the right half is sorted: go right (start = mid + 1) if nums[mid] < target <= nums[end].
 *  - Else search the other half; return -1 if not found.
 * Time: O(log n), Space: O(1)
 *
 * Method: searchII()
 * Approach 3: Binary Search with Duplicate Handling
 * Algorithm:
 *  - Use left/right and mid; return true if nums[mid] == target.
 *  - If nums[left] == nums[mid] == nums[right], the sorted half is unknown so ++left and --right.
 *  - Else if nums[left] <= nums[mid], check target in [nums[left], nums[mid]) to pick the half.
 *  - Otherwise check target in (nums[mid], nums[right]] to pick the half.
 * Time: O(log n) average, O(n) worst case, Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - searchII with duplicates: when nums[left] == nums[mid] == nums[right] shrink both ends, so worst case degrades to O(n) (e.g. all 1s with one 2).
 *  - Two-step alternative: find the pivot first, then binary search the correct sorted part.
 *  - Single element, target absent, and arrays not rotated (rotation by n) must be handled.
 */
public class SearchElementInSortedAndRotatedArray {

    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};

        SearchElementInSortedAndRotatedArray search = new SearchElementInSortedAndRotatedArray();
        System.out.println(search.searchI(arr, 0));

        int[] nums = {2, 5, 6, 0, 0, 1, 2};
        System.out.println(search.searchII(nums, 2));
    }

    // 4, 5, 0, 1, 2, 3
    public int searchI(int[] nums, int target) {
        int start = 0, end = nums.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] == target) return mid;

            else if (nums[mid] >= nums[start]) {
                if (target >= nums[start] && target < nums[mid]) {
                    end = mid - 1;
                }
                else {
                    start = mid + 1;
                }
            }
            else {
                if (target <= nums[end] && target > nums[mid]) {
                    start = mid + 1;
                }
                else {
                    end = mid - 1;
                }
            }
        }
        return -1;
    }

    // with duplicates
    //[2,5,6,0,0,1,2]
    //        0
    //duplicates, we know nums[mid] != target, so nums[start] != target //based on current information,
    // we can only move left pointer to skip one cell
    // thus in the worst case, we would have target: 2, and array like 11111111,
    // then the running time would be O(n)

    public boolean searchII(int[] nums, int target) {
        int left = 0, right = nums.length - 1, mid;

        while (left <= right) {
            mid = (left + right) / 2;
            if (nums[mid] == target) return true;

            // the only difference from the first one, tricky case, just update left and right
            if ((nums[left] == nums[mid]) && (nums[right] == nums[mid])) {
                ++left;
                --right;
            } else if (nums[left] <= nums[mid]) {
                if ((nums[left] <= target) && (nums[mid] > target)) right = mid - 1;
                else left = mid + 1;
            } else {
                if ((nums[mid] < target) && (nums[right] >= target)) left = mid + 1;
                else right = mid - 1;
            }
        }
        return false;
    }

}
