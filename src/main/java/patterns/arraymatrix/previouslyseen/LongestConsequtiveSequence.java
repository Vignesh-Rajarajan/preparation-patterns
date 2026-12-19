package patterns.arraymatrix.previouslyseen;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Given an unsorted array of integers,
 * find the length of the longest consecutive elements sequence.
 * <p>
 * Your algorithm should run in O(n) complexity.
 * Input: [100, 4, 200, 1, 3, 2]
 * Output: 4
 * Explanation: The longest consecutive elements sequence is [1, 2, 3, 4].
 * Therefore its length is 4.
 */
/**
 * Problem: Find the length of the longest run of consecutive integers in an unsorted array.
 *
 * Brute Force (all methods, not implemented here):
 * Algorithm:
 *  - For each number x in nums, set len = 1 and check whether x + 1 exists by scanning the array.
 *  - While x + len exists, increment len (each check is a linear scan).
 *  - Track the maximum len over all starting numbers.
 * Time: O(n^3) worst case, Space: O(1)
 * Why not enough: linear lookups per step; a hash set makes lookups O(1) and sorting avoids lookups entirely.
 *
 * Method: longestConsecutive()
 * Approach 1: Hash Set Expansion
 * Algorithm:
 *  - Load all nums into set.
 *  - For each i, walk left with set.contains(--num), counting and removing entries.
 *  - Reset num = i and walk right with set.contains(++num) likewise.
 *  - Update max = max(max, count) and return max.
 * Time: O(n), Space: O(n)
 *
 * Method: longestConsecutiveSorting()
 * Approach 2: Sorting
 * Algorithm:
 *  - Sort nums.
 *  - Iterate i, skipping equal neighbours (nums[i] == nums[i+1]).
 *  - If nums[i] + 1 == nums[i+1] increment currentStreak; else update longestStreak and reset currentStreak = 1.
 *  - Return max(longestStreak, currentStreak).
 * Time: O(n log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Empty array returns 0; a single element returns 1.
 *  - Duplicates must not extend a streak (hence the nums[i] != nums[i+1] guard and the set).
 *  - Cleaner O(n) variant: only start counting at x when x - 1 is absent from the set.
 *  - Sorting version mutates the input; Integer.MIN_VALUE / MAX_VALUE neighbours can overflow with num - 1 or num + 1 in some variants.
 */
class LongestConsequtiveSequence {

    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int max = 1;
        Set<Integer> set = new HashSet<>();
        for (int i : nums) {
            set.add(i);
        }
        // have a set, go backwards and remove entries, go forward remove entries and calculate Max
        // without removing entries, runtime would be too much
        for (Integer i : nums) {
            int num = i;
            int count = 1;
            // looking left
            while (set.contains(--num)) {
                count++;
                set.remove(num);
            }
            num = i;
            while (set.contains(++num)) {
                count++;
                set.remove(num);
            }

            max = Math.max(max, count);
        }

        return max;
    }

    /**
     * tricky traversal array
     */
    public int longestConsecutiveSorting(int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;

        Arrays.sort(nums);

        int longestStreak = 1;
        int currentStreak = 1;

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] != nums[i + 1]) { // avoid duplicate
                if (nums[i] + 1 == nums[i + 1]) { // if increasing then increase streak count else reset
                    currentStreak += 1;
                } else {
                    longestStreak = Math.max(longestStreak, currentStreak);
                    currentStreak = 1;
                }
            }
        }

        return Math.max(longestStreak, currentStreak);
    }
}