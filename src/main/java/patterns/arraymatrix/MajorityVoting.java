package patterns.arraymatrix;

import java.util.ArrayList;
import java.util.List;

/*https://leetcode.com/problems/majority-element/*/
/**
 * https://leetcode.com/problems/majority-element/
 * Method: majorityElementI(int[] nums)
 * Problem: Find the element that appears more than n/2 times.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each element nums[i], run an inner loop over the whole array counting its occurrences.
 *  - If the count is greater than n / 2, return nums[i].
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic time; a HashMap fixes time but costs O(n) space, Boyer-Moore gets both.
 *
 * Approach 2: Boyer-Moore Voting
 * Algorithm:
 *  - Keep majorElem and count = 0.
 *  - For each i in nums, if count == 0 set majorElem = i.
 *  - If i == majorElem do count++, otherwise count--.
 *  - After the loop majorElem is the majority element.
 * Time: O(n), Space: O(1)
 *
 * Method: majorityElementII(int[] nums)
 * Problem: Find all elements that appear more than n/3 times.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each element nums[i], count its occurrences with an inner loop over the whole array.
 *  - If the count is greater than n / 3 and it is not already in result, add it to result.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic time; Boyer-Moore keeps O(n) time with O(1) space.
 *
 * Approach 2: Extended Boyer-Moore Voting (two candidates)
 * Algorithm:
 *  - Keep candidate1/candidate2 with count1/count2; for each num, increment the matching candidate's count.
 *  - Otherwise if a count is 0, take num as that candidate with count 1; else decrement both counts.
 *  - Reset count1 and count2 to 0 and do a second pass to count the real occurrences of each candidate.
 *  - Add a candidate to result only if its count is > len / 3.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - If the majority element is not guaranteed to exist, majorityElementI needs a second verification pass like majorityElementII has.
 *  - Generalisation to n/k: keep k - 1 candidates (a map of at most k - 1 counters), O(n * k) time.
 *  - Candidate initialisation in majorityElementII: both candidates start equal to nums[0], so the else-if order matters to avoid counting the same value twice.
 */
public class MajorityVoting {

    public static List<Integer> majorityElementII(int[] nums) {
        if (nums == null || nums.length == 0) {
            return new ArrayList<>();
        }
        List<Integer> result = new ArrayList<>();
        int candidate1 = nums[0];
        int candidate2 = nums[0];
        int count1 = 0;
        int count2 = 0;
        int len = nums.length;
        for (int num : nums) {
            if (num == candidate1) {
                count1++;
            } else if (num == candidate2) {
                count2++;
            } else if (count1 == 0) {
                candidate1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                candidate2 = num;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }
        count1 = 0;
        count2 = 0;
        for (int num : nums) {
            if (num == candidate1) {
                count1++;
            } else if (num == candidate2) {
                count2++;
            }
        }
        if (count1 > len / 3) {
            result.add(candidate1);
        }
        if (count2 > len / 3) {
            result.add(candidate2);
        }
        return result;
    }

    public static int majorityElementI(int[] nums) {
        int count = 0;
        int majorElem = 0;

        for (int i : nums) {
            if (count == 0) {
                majorElem = i;
            }
            if (i == majorElem) {
                count++;
            } else {
                count--;
            }

        }

        return majorElem;
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 1, 1, 1, 2, 2, 4, 4, 4, 4, 4, 2, 2};
        System.out.println(majorityElementI(arr));
        System.out.println(majorityElementII(arr));

    }

}
