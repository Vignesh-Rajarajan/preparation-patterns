package patterns.binarysearch;

/**
 * Problem: Reference template for binary search on a range [left, right] using a monotonic condition.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate x from min_val to max_val.
 *  - Evaluate condition(x) for each value.
 *  - Return the first x for which condition is true.
 * Time: O(range * cost of condition), Space: O(1)
 * Why not enough: the condition is monotonic, so binary search cuts the range checks to O(log range).
 *
 * Approach 2: Binary Search (Lower-Bound Template)
 * Algorithm:
 *  - Set left = min_val and right = max_val.
 *  - While left < right, compute mid = left + (right - left) / 2.
 *  - If condition(mid) is true, shrink to the left half with right = mid.
 *  - Otherwise discard mid with left = mid + 1.
 *  - When the loop ends, left is the smallest value satisfying the condition.
 * Time: O(log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Choose the template by shape: lower bound (left < right, right = mid) versus exact match (left <= right); mixing them causes infinite loops.
 *  - If searching for the maximum feasible value, use mid = left + (right - left + 1) / 2 and left = mid to avoid an infinite loop.
 *  - Ensure the answer actually lies in [left, right] and condition is monotonic; use long for large ranges.
 */
public class BinarySearchTemplate {

    /**
     * while (left < right):
     * This condition is typically used when you want to find the insertion point or a specific boundary in a sorted array.
     * It's often used when you're not necessarily looking for an exact match,
     * but rather a position where an element should be inserted to maintain the sorted order.
     * while (left <= right):
     * This condition is used when you're searching for a specific element in the array
     * and want to return its index if found.
     * It allows the search to continue until the pointers cross each other, ensuring that every element is checked.

     * The key differences are:
     *
     * Termination condition:
     *
     * left < right will terminate when left == right
     * left <= right will terminate when left > right
     *
     * Final state:
     *
     * With left < right, left will be the insertion point or boundary you're looking for
     * With left <= right, you need to check if the element was found after the loop ends
     *
     * Use case:
     *
     * left < right is often used for problems like finding the first/last occurrence of an element, or finding an insertion point
     * left <= right is typically used when you're searching for a specific element and want to return its index
     *
     */

//    public <T> T template(int n) {
//
//        int left= min_val;
//        int right= max_val;
//
//        while(left<right){
//            int mid=  left+ (right-left)/2;
//            if(condition) right=mid;
//            else left=mid+1;
//        }
//
//        return left;
//    }

}
