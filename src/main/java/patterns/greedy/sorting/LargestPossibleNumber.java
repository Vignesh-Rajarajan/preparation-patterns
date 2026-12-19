package patterns.greedy.sorting;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/**
 * https://www.geeksforgeeks.org/given-an-array-of-numbers-arrange-the-numbers-to-form-the-biggest-number/
 */
/**
 * https://www.geeksforgeeks.org/given-an-array-of-numbers-arrange-the-numbers-to-form-the-biggest-number/
 * Problem: Arrange the numbers to form the largest possible number.
 *
 * Method: largestNumber()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate all permutations of the numbers.
 *  - Concatenate each permutation into a string.
 *  - Return the largest (compare by length, then lexicographically).
 * Time: O(n! * n * L), Space: O(n * L)
 * Why not enough: factorial; comparator sort by concatenation is O(n log n).
 *
 * Approach 2: Custom Comparator Sort
 * Algorithm:
 *  - Convert each nums[i] to a String in arr.
 *  - Sort arr with comparator (b + a).compareTo(a + b) so the better concatenation comes first.
 *  - Append all strings into sb.
 *  - Strip leading zeros from sb (e.g. all zeros gives "0").
 * Time: O(n log n * L), Space: O(n)
 *
 * Method: largestNumber1()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate all permutations of the numbers.
 *  - Concatenate and parse each as a Long.
 *  - Return the maximum.
 * Time: O(n! * n), Space: O(n)
 * Why not enough: factorial and overflows long for big inputs.
 *
 * Approach 2: Custom Comparator Sort (Long compare)
 * Algorithm:
 *  - Convert each number to a String in list.
 *  - Sort list comparing Long.parseLong(b + a) with Long.parseLong(a + b).
 *  - Join the strings and remove leading zeros with replaceFirst.
 * Time: O(n log n * L), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Why is comparing (b + a) vs (a + b) valid? It defines a transitive total order on strings.
 *  - Parsing to Long in largestNumber1 may overflow for long concatenations; the string compare avoids that.
 *  - Edge cases: all zeros (return 0), single number, numbers like 3 and 30.
 *  - Pure numeric or lexicographic sort is wrong (9 vs 91).
 */
class LargestPossibleNumber {

    public static void main(String[] args) {
        int nums[] = { 10, 68, 97, 9, 21, 12 };
        List<String> numbers = Arrays.asList("10", "68", "97", "9", "21", "12");

        numbers.sort((a, b) -> (b + a).compareTo(a + b));
        numbers.forEach(System.out::print);
        System.out.println(new LargestPossibleNumber().largestNumber(nums));
    }

    public String largestNumber(int[] nums) {
        String[] arr = new String[nums.length];
        for (int i = 0; i < nums.length; i++) {
            arr[i] = String.valueOf(nums[i]);
        }

        Arrays.sort(arr, (a, b) -> (b + a).compareTo(a + b));

        StringBuilder sb = new StringBuilder();
        for (String s : arr) {
            sb.append(s);
        }

        while (sb.charAt(0) == '0' && sb.length() > 1)
            sb.deleteCharAt(0);

        return sb.toString();
    }

    public String largestNumber1(int[] nums) {
        if(nums==null || nums.length==0) return null;
        List<String> list= new LinkedList<>();
        for(int i: nums){
            list.add(String.valueOf(i));
        }
        
        list.sort((a, b) -> (int) (Long.parseLong(b + a) - Long.parseLong(a + b)));
        
        return String.join("",list).replaceFirst("^0+(?!$)", "");
        
    }
}