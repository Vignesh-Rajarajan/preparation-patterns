package patterns.twopointers.inplacemodification;

import java.util.Arrays;

/**
 * https://www.geeksforgeeks.org/rearrange-positive-and-negative-numbers-publish/
 *
 * An array contains both positive and negative numbers in random order.
 * Rearrange the array elements so that positive and negative numbers are placed alternatively.
 * If there are more positive numbers they appear at the end of the array.
 * If there are more negative numbers, they too appear in the end of the array.
 * [-1, 2, -3, 4, 5, 6, -7, 8, 9]
 * output [9, -7, 8, -3, 5, -1, 2, 4, 6] or[4, -3, 5, -1, 6, -7, 2, 8, 9]
 */
/**
 * https://www.geeksforgeeks.org/rearrange-positive-and-negative-numbers-publish/
 * Problem: Rearrange an array so positive and negative numbers alternate, with leftovers at the end.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Copy positives and negatives into two separate lists.
 *  - Merge them alternately into the original array.
 *  - Append the leftovers of the longer list at the end.
 * Time: O(n), Space: O(n)
 * Why not enough: uses extra space; in-place swapping achieves O(1).
 *
 * Approach 2: Partition then Swap Alternate
 * Algorithm:
 *  - Partition: scan j over arr and swap arr[j] with arr[i] whenever arr[j] < 0, incrementing i (negatives first).
 *  - Set pos = i (first positive) and negPos = 0.
 *  - While pos < n, negPos < pos and arr[negPos] < 0, swap arr[negPos] with arr[pos].
 *  - Increment pos by 1 and negPos by 2 to leave a gap for the next positive/negative.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Clarify whether the original relative order must be kept (stable) - the swap approach does not preserve it.
 *  - Zero handling: treat 0 as non-negative or non-positive explicitly.
 *  - Decide which sign starts the alternation.
 *  - Leftover elements of the majority sign go at the end.
 */
class AlternateOddAndEvenNumbers {

    static void rearrange(int[] arr, int n) {
        //-1, 2, -3, 4, 5, 6, -7, 8, 9
        int i = 0, temp;
        for (int j = 0; j < n; j++) {
            if (arr[j] < 0) {
                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
            }
        }
        // we have segregated positive and negative elements
        System.out.println(Arrays.toString(arr) + " :i - " + i);
        // now the 'pos' indicates start of positive integer, 'negPos' starts from 0
        int pos = i, negPos = 0;


        while (pos < n && negPos < pos && arr[negPos] < 0) {
            temp = arr[negPos];
            arr[negPos] = arr[pos];
            arr[pos] = temp;
            pos++;
            negPos += 2; // need to skip next element as output should be alternative
        }
    }

    public static void main(String[] args) {
        int arr[] = {-1, 2, -3, 4, 5, 6, -7, 8, 9};
        int n = arr.length;
        rearrange(arr, n);
        System.out.println("Array after rearranging: " + Arrays.toString(arr));
    }
}
