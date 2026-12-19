package patterns.arraymatrix.cyclicsort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/
//
// Questions I'd ask before answering:
//
// 1. Is every nums[i] guaranteed in [1, n], with n = nums.length?
//    Cyclic sort and the sign-bit scan both index with nums[i] - 1.
//    A 0, a negative, or a value > n is an ArrayIndexOutOfBounds, and a
//    pre-existing negative makes the sign bit useless as a "seen" flag.
//    A hard guarantee means I can skip validation. A soft one means I don't
//    use the value as an index.
//
// 2. May I mutate nums?
//    Cyclic sort permutes the array. The sign-bit scan overwrites each
//    value with its negation. If the caller still needs the original
//    contents, both O(1)-extra solutions are out and the answer is a
//    HashSet or a boolean[n].
//
// 3. Is the O(1) extra-space follow-up actually required?
//    The published bound is n <= 1e5. A HashSet is correct, simpler to
//    prove, and fast enough at that size. I only take the in-place
//    solution when an n-sized structure is forbidden, or the follow-up
//    is the actual requirement. Confirm that the returned list does not
//    count: if most values are missing, that list is the allocation.
//
// 4. What does the result contract look like?
//    Each missing value once? Any order, or sorted? n == 0 returns an
//    empty list? The cyclic-sort path special-cases empty; the sign-bit
//    path does not. I want one contract before there are two methods.
//
// 5. Which problem is this class solving?
//    findDisappearedNumbers: every missing value in [1, n], duplicates
//    allowed. missingNumber: the single missing value in [0, n],
//    elements distinct, and n itself may be the answer so it is not a
//    valid index. Placement is value v at index v - 1 versus index v,
//    and v == n must be left alone in the second. Those are different
//    contracts; one cyclic-sort loop does not serve both.
//
// 6. After the call, does nums have to be restored?
//    Sign-bit marking reverses with abs. Cyclic sort does not, unless I
//    keep a copy, which spends the space the follow-up just saved.
//    Restore-required selects the sign-bit approach.
//
// 7. Who else can read nums during the call?
//    Both in-place writes race with another reader. Exclusive ownership
//    for the duration of the call belongs in the contract, next to
//    "mutation is allowed."

/**
 * https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/
 * Method: findDisappearedNumbers(int[] nums)
 * Problem: Return all numbers in [1, n] that do not appear in nums.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each v from 1 to n, scan the whole array looking for v.
 *  - If v is not found, add it to result.
 * Time: O(n^2), Space: O(1) extra
 * Why not enough: quadratic; marking presence by index is linear.
 *
 * Approach 2: Cyclic Sort
 * Algorithm:
 *  - For each i, compute j = nums[i] - 1; if nums[i] == nums[j] do i++, otherwise swap nums[i] and nums[j].
 *  - After sorting, every present value v sits at index v - 1.
 *  - Scan i; whenever i + 1 != nums[i], add i + 1 to result.
 * Time: O(n), Space: O(1)
 *
 * Method: findDisappearedNumbersAlter(int[] nums)
 * Problem: Same as above.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each v from 1 to n, linear scan nums for v.
 *  - Add v to result when it is absent.
 * Time: O(n^2), Space: O(1) extra
 * Why not enough: same quadratic scan; negative marking reuses the array as a hash.
 *
 * Approach 2: Negative Marking
 * Algorithm:
 *  - For each num, set i = Math.abs(num) - 1 and mark nums[i] = -Math.abs(nums[i]).
 *  - Positive values remain only at indices whose number never appeared.
 *  - Scan nums and add i + 1 to res where nums[i] > 0.
 * Time: O(n), Space: O(1)
 *
 * Method: missingNumber(int[] nums)
 * Problem: Find the single missing number in [0, n].
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each v from 0 to n, linear scan nums for v.
 *  - Return the v that is not found.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; sum formula, XOR or cyclic sort give O(n).
 *
 * Approach 2: Cyclic Sort (value v at index v)
 * Algorithm:
 *  - While index < n, let correct = nums[index]; if nums[index] < n and nums[index] != nums[correct], swap them; else index++.
 *  - Values equal to n are ignored (no slot for them).
 *  - Scan i and return the first i where nums[i] != i.
 *  - If none, return n.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Cyclic sort and negative marking both mutate the input; ask if modification is allowed, otherwise use a HashSet.
 *  - Duplicates are why this is harder than the single missing number; missingNumber can use the sum formula n(n+1)/2 or XOR instead.
 *  - Pitfall: in the cyclic loop compare values (nums[i] == nums[j]) to avoid an infinite swap on duplicates.
 */
public class FindMissingNumbers {

    //Brute Force
    // Set<Integer> set = new HashSet<>();
    // for (int i = 0; i < nums.length; i++) set.add(i + 1);
    // for (int i = 0; i < nums.length; i++) set.remove(nums[i]);
    // return new ArrayList<>(set);
    public List<Integer> findDisappearedNumbers(int[] nums) {
        if (nums.length == 0) return Collections.emptyList();
        int i = 0;
        // cyclic sort begins
        while (i < nums.length) {
            int j = nums[i] - 1;
            if (nums[i] == nums[j]) {
                i++;
                continue;
            }
            swap(nums, i, j);
        }
        // cyclic sort ends
        // when cyclic sort ends the i+1 element will be in correct index
        List<Integer> result = new ArrayList<>();
        i = 0;
        while (i < nums.length) {
            if (i + 1 != nums[i]) result.add(i + 1);
            i++;
        }
        return result;
    }
    public List<Integer> findDisappearedNumbersAlter(int[] nums) {
        for (int num : nums) {
            int i = Math.abs(num) - 1;
            nums[i] = -Math.abs(nums[i]);
        }

        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) {
                res.add(i + 1);
            }
        }
        return res;
    }

    public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public int missingNumber(int[] nums) {
        //using a bit modify version of cyclic sort
        int index = 0;
        int n = nums.length;
        while (index < n) {
            int correct = nums[index];
            if (nums[index] < n && nums[index] != nums[correct]) //ignore if value is equal to n
            {
                int temp = nums[index];
                nums[index] = nums[correct];
                nums[correct] = temp;

            } else {
                index++;
            }
        }

        //now search
        for (int i = 0; i < n; i++) {
            if (nums[i] != i)//we know every element should equal to its index
            {
                return i;
            }
        }
        //case 2 , when missing number is not in array
        return n;


    }
}