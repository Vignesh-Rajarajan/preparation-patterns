package patterns.design.general;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Problem: Design a data structure with add(number) and find(value) checking whether any two numbers sum to value.
 *
 * Approach 1: Brute Force - List + Nested Loop (not implemented here)
 * Algorithm:
 *  - Keep a list of all added numbers.
 *  - add(number): append to the list.
 *  - find(value): iterate with i from 0 to n-2 and j from i+1 to n-1.
 *  - Return true if list[i] + list[j] == value, otherwise false.
 * Time: add O(1), find O(n^2), Space: O(n)
 * Why not enough: quadratic find per query.
 *
 * Approach 2: List + HashMap of Counts with Range Pruning
 * Algorithm:
 *  - add(number): append to list, update min and max, and increment map[number].
 *  - find(value): return false early if value < 2 * min or value > 2 * max.
 *  - For each num in list, compute num2 = value - num.
 *  - Return true if num == num2 and map[num] > 1, or num != num2 and map contains num2; otherwise false.
 * Time: add O(1), find O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Duplicates: num == value - num needs count >= 2.
 *  - Choose between fast add/slow find (this) and slow add/fast find (keep all sums in a set) depending on call ratio.
 *  - Sorted list + two pointers gives O(n) find if the data is kept sorted.
 *  - Overflow: use long for value - num when ints may be near limits.
 */
public class TwoSum {

    // record max and minimum value
    int max, min;
    // all numbers
    private List<Integer> list = new ArrayList<>();
    // every number's occurrence
    private Map<Integer, Integer> map = new HashMap<>();

    /**
     * Initialize your data structure here.
     */
    public TwoSum() {
    }

    /**
     * Add the number to an internal data structure..
     */
    public void add(int number) {
        list.add(number);

        min = Math.min(number, min);
        max = Math.max(number, max);

        map.put(number, map.getOrDefault(number, 0) + 1);
    }

    /**
     * Find if there exists any pair of numbers which sum is equal to the value.
     */
    public boolean find(int value) {
        if (value < 2 * min || value > 2 * max) {
            return false;
        }

        for (int num : list) {
            int num2 = value - num;

            if ((num == num2 && map.getOrDefault(num, 0) > 1) ||
                    (num != num2 && map.containsKey(num2))) {
                return true;
            }
        }

        return false;
    }
}
