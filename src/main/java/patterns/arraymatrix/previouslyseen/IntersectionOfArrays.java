package patterns.arraymatrix.previouslyseen;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/**
 * https://leetcode.com/problems/intersection-of-two-arrays-ii/discuss/82241/AC-solution-using-Java-HashMap
 * <p>
 * Example 1:
 * <p>
 * Input: nums1 = [1,2,2,1], nums2 = [2,2]
 * Output: [2,2]
 * Example 2:
 * <p>
 * Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
 * Output: [4,9]
 */
/**
 * Problem: Return the intersection of two arrays, counting duplicates (and a 3-array sorted variant).
 * https://leetcode.com/problems/intersection-of-two-arrays-ii/
 *
 * Brute Force (all methods, not implemented here):
 * Algorithm:
 *  - For each element a in nums1, scan nums2 for an unused element equal to a.
 *  - If found, mark that nums2 position as used and add a to the result.
 *  - For the 3-array variant, check each element of arr1 against arr2 and arr3 the same way.
 * Time: O(n * m), Space: O(m) for the used flags
 * Why not enough: quadratic; a hash map or sorted two pointers brings it to linear / near linear.
 *
 * Method: intersect()
 * Approach 1: Hash Map
 * Algorithm:
 *  - Store each value of nums1 in map with a count.
 *  - Iterate nums2; if map has j with count > 0, add j to result.
 *  - Decrement the count for j in map.
 *  - Copy result into an int[] and return it.
 * Time: O(n + m), Space: O(n)
 *
 * Method: intersectSorted()
 * Approach 2: Two Pointers (Sorted)
 * Algorithm:
 *  - Sort nums1 and nums2 and start i = 0, j = 0.
 *  - If nums1[i] == nums2[j], add it to list and advance both.
 *  - Else advance i when a < b, otherwise advance j.
 *  - Convert list to an array and return it.
 * Time: O(n log n + m log m), Space: O(1) extra
 *
 * Method: arraysIntersection()
 * Approach 3: Three Pointers (Sorted)
 * Algorithm:
 *  - Keep i, j, k over the three sorted arrays.
 *  - If arr1[i], arr2[j], arr3[k] are all equal, add to result and advance all three.
 *  - Otherwise advance the pointer at the smallest value (arr1, then arr2, else arr3).
 *  - Stop when any array is exhausted.
 * Time: O(n1 + n2 + n3), Space: O(1) extra
 *
 * Follow-ups / Watch out:
 *  - Fixed: intersect() now increments counts with getOrDefault(j, 0) + 1, so duplicates are kept up to min(count in nums1, count in nums2) (e.g. [4,4,9,5] vs [9,4,9,4] -> [9,4,4]).
 *  - If one array is much smaller, build the map from the smaller one.
 *  - If nums2 is on disk and cannot fit in memory, stream it in chunks against the in-memory counts; if both are huge, external sort then two pointers.
 *  - Return order is not guaranteed; for the unique-element version use a set instead of counts.
 */
public class IntersectionOfArrays {
    public static void main(String[] args) {
        IntersectionOfArrays intersectionOfArrays = new IntersectionOfArrays();
        int[] nums1 = {4, 4, 9, 5};
        int[] nums2 = {9, 4, 9, 4, 2, 3};
        System.out.println(Arrays.toString(intersectionOfArrays.intersect(nums1, nums2)));
    }

    public int[] intersect(int[] nums1, int[] nums2) {
        //The first question is relatively easy, create a hashmap base on number frequency of nums1(whichever one is longer).

        // Then for every element of nums2, look upon the hashmap. If we found an intersection, deduct by 1 to avoid duplicate.
        HashMap<Integer, Integer> map = new HashMap<>();
        ArrayList<Integer> result = new ArrayList<>();
        for (int j : nums1) {
            map.put(j, map.getOrDefault(j, 0) + 1);
        }

        for (int j : nums2) {
            if (map.containsKey(j) && map.get(j) > 0) {
                result.add(j);
                map.put(j, map.get(j) - 1);
            }
        }

        int[] r = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            r[i] = result.get(i);
        }

        return r;
    }

    //What if the given array is already sorted? How would you optimize your algorithm?
    // Classic two pointer iteration, i points to nums1 and j points to nums2.
    // Because a sorted array is in ascending order, so if nums1[i] > nums[j], we need to increment j, and vice versa.
    // Only when nums1[i] == nums[j], we add it to the result array. Time Complexity O(max(N, M))
    public int[] intersectSorted(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int n = nums1.length, m = nums2.length;
        int i = 0, j = 0;
        List<Integer> list = new ArrayList<>();
        while (i < n && j < m) {
            int a = nums1[i], b = nums2[j];
            if (a == b) {
                list.add(a);
                i++;
                j++;
            } else if (a < b) {
                i++;
            } else {
                j++;
            }
        }
        int[] ret = new int[list.size()];
        for (int k = 0; k < list.size(); k++) ret[k] = list.get(k);
        return ret;
    }

    public List<Integer> arraysIntersection(int[] arr1, int[] arr2, int[] arr3) {

        List<Integer> result = new ArrayList<>();

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < arr1.length && j < arr2.length && k < arr3.length) {
            if (arr1[i] == arr2[j] && arr2[j] == arr3[k]) {
                result.add(arr1[i]);
                i++;
                j++;
                k++;
            } else if (arr1[i] < arr2[j]) {
                i++;
            } else if (arr2[j] < arr3[k]) {
                j++;
            } else {
                k++;
            }
        }

        return result;

    }
}