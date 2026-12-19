package patterns.greedy.sorting;

import java.util.TreeMap;


//https://leetcode.com/problems/hand-of-straights/description/
//
/**
 * https://leetcode.com/problems/hand-of-straights/description/
 * Problem: Check whether the cards in nums can be split into groups of k consecutive values.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try all ways to partition cards into groups of size k.
 *  - Check each group is consecutive.
 *  - Return true if any partition works.
 * Time: O(exponential), Space: O(n)
 * Why not enough: exponential; always starting a group from the smallest card is forced.
 *
 * Approach 2: TreeMap Greedy
 * Algorithm:
 *  - Return false if nums.length % k != 0.
 *  - Store counts of each number in the sorted numFrequencyMap.
 *  - Repeatedly take start = firstKey() as the smallest remaining card.
 *  - For i in 0..k-1 require start + i to exist and decrement its count (remove at zero).
 *  - Return false on any missing card, true once the map is empty.
 * Time: O(n log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Why start at the smallest remaining card? It cannot be in any group except one starting at it.
 *  - Check n % k == 0 first.
 *  - Edge cases: k = 1 (always true), duplicates, k = n.
 *  - Hash map + sorted keys or a min-heap are alternatives.
 */
public class HandOfStraight {
    public boolean isPossibleDivide(int[] nums, int k) {
        // If the total number of elements is not divisible by k, it's impossible to divide.
        if (nums.length % k != 0) {
            return false;
        }

        // Use a TreeMap to store the frequency of each number in sorted order.
        TreeMap<Integer, Integer> numFrequencyMap = new TreeMap<>();
        for (int num : nums) {
            numFrequencyMap.put(num, numFrequencyMap.getOrDefault(num, 0) + 1);
        }

        // Try to form groups of size k.
        while (!numFrequencyMap.isEmpty()) {
            // Get the smallest number available in the map.
            int start = numFrequencyMap.firstKey();

            // Attempt to form a consecutive sequence of length k starting from 'start'.
            for (int i = 0; i < k; i++) {
                int currentNum = start + i; // this iterates through the consecutive sequence.

                // If the current number is missing, return false.
                if (!numFrequencyMap.containsKey(currentNum)) {
                    return false;
                }

                // Decrease the frequency of the current number.
                int count = numFrequencyMap.get(currentNum);
                if (count == 1) {
                    numFrequencyMap.remove(currentNum); // Remove the number if its count becomes zero.
                } else {
                    numFrequencyMap.put(currentNum, count - 1); // Otherwise, decrease the count.
                }
            }
        }

        // If all groups are successfully formed, return true.
        return true;
    }
}
