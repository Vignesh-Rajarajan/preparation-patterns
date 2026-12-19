package patterns.binarysearch.sortedarray;

/**
 * https://leetcode.com/problems/single-element-in-a-sorted-array
 */
/**
 * https://leetcode.com/problems/single-element-in-a-sorted-array
 * Problem: Find the element that appears once in a sorted array where all others appear twice.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate through the array with an index i.
 *  - Compare nums[i] with its neighbors nums[i-1] and nums[i+1].
 *  - Return nums[i] if it differs from both (edges compare with one neighbor).
 * Time: O(n), Space: O(1)
 * Why not enough: O(n) does not meet the required O(log n); an XOR of all elements is O(n) too.
 *
 * Approach 2: Binary Search on Pair Parity
 * Algorithm:
 *  - Handle edges: return nums[0] or nums[last] if they differ from their neighbor.
 *  - Search with left = 1 and right = nums.length - 1; return nums[mid] if it differs from both neighbors.
 *  - If (mid odd and nums[mid] == nums[mid-1]) or (mid even and nums[mid] == nums[mid+1]), the single is on the right so left = mid + 1.
 *  - Otherwise right = mid - 1.
 * Time: O(log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Constraint: the array length is odd and all other elements appear exactly twice; otherwise parity logic fails.
 *  - Cleaner variant: binary search on even indices only, comparing nums[mid] with nums[mid ^ 1].
 *  - Edge cases: single element array, single element at index 0 or n-1.
 *  - Unsorted version: use XOR of all elements, O(n) time and O(1) space.
 */
public class SingleElementInSortedArray {

    // the main idea here is the single element flips the order of the duplicates
    // for example in [1,1,2,2,3,4,4,8,8] before 3 the order is (even,odd) after 3 the order is (odd,even)
    public int singleNonDuplicate(int[] nums) {
        if (nums.length == 1)
            return nums[0];

        int left = 1;
        int right = nums.length - 1;
        if(nums[0]!=nums[1]) return nums[0];
        if(nums[nums.length-1]!=nums[nums.length-2]) return nums[nums.length-1];
        while (left <= right) {
            int mid = left + (right - left) / 2;
            //base case
            if (nums[mid - 1] != nums[mid] && nums[mid + 1] != nums[mid]) {
                return nums[mid];
            }
            // if mid is odd and mid-1 is equal to mid then the single element is on the left
            // if mid is even and mid+1 is equal to mid then the single element is on the left
            //[1,1,2,2,3,4,4,8,8] here if the mid is odd say 3 we check the mid-1
            // if the mid is even we check the mid+1 if the condition meets then we haven't
            // seen the single element which flips the order of the duplicates
            if((mid%2==1 && nums[mid] == nums[mid-1]) || (mid%2==0 && nums[mid]==nums[mid+1])){
                left=mid+1;
            }else{
                right=mid-1;
            }
        }

        return -1;
    }
}