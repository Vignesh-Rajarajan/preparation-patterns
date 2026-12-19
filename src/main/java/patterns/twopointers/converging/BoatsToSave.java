package patterns.twopointers.converging;

import java.util.Arrays;

/**
 * The i-th person has weight people[i],
 * and each boat can carry a maximum weight of limit.
 * Each boat carries at most 2 people at the same time,
 * provided the sum of the weight of those people is at most limit.
 * Return the minimum number of boats to carry every given person.
 * (It is guaranteed each person can be carried by a boat.)
 */
/**
 * Problem: Find the minimum number of boats (max 2 people, weight limit) to carry everyone.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try pairing every person with every other person who fits together.
 *  - Pair the heaviest unmatched person with the best available partner.
 *  - Count boats until everyone is placed.
 * Time: O(n^2), Space: O(n)
 * Why not enough: searching partners repeatedly; sorting makes the best partner the lightest one.
 *
 * Approach 2: Sort and Two Pointers
 * Algorithm:
 *  - Return 0 if people is empty or limit is 0, then sort people.
 *  - Set i = 0 (lightest) and j = people.length - 1 (heaviest) with res = 0.
 *  - If people[i] + people[j] <= limit, pair them: i++ and j--.
 *  - Otherwise the heaviest goes alone: j--.
 *  - Increment res for each boat and return it when i > j.
 * Time: O(n log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Each boat carries at most two people - for k people per boat the problem is bin packing (NP-hard).
 *  - Each person weighs at most limit, otherwise no answer exists.
 *  - The check people[i] + people[j] can overflow for huge weights - use long.
 */
class BoatsToSave {
    public int numRescueBoats(int[] people, int limit) {
        if (people.length == 0 || limit == 0) return 0;

        Arrays.sort(people);

        int i = 0;
        int j = people.length - 1;
        int res = 0;
        while (i <= j) {
            if (people[i] + people[j] <= limit) {
                res++;
                i++;
                j--;
            } else {
                res++;
                j--;// neglecting people with more weight 
            }

        }

        return res;
    }
}