package patterns.misc.sorting;

/**
 * Problem: Sort an array of integers in ascending order.
 *
 * Approach 1: Brute Force (Insertion Sort (Adjacent Swaps))
 * Algorithm:
 *  - Iterate i from 1 to arr.length-1 and set index = i.
 *  - For j from i-1 down to 0, compare arr[index] with arr[j].
 *  - If arr[index] < arr[j], swap them and do index--.
 *  - The prefix arr[0..i] becomes sorted after each i.
 * Time: O(n^2), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Follow-up: stable? yes. Best case O(n) on nearly sorted input; good for small arrays or as the base case of hybrid sorts (Timsort).
 *  - Edge: empty array, single element, already sorted, reverse sorted (worst case).
 *  - Variation: use binary search to find the insertion point (fewer comparisons, still O(n^2) moves) or sort a linked list.
 */
public class InsertionSort {

    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6};
        System.out.println(System.currentTimeMillis());

        for (int i = 1; i < arr.length; i++) {
            int index = i;
            for (int j = i - 1; j >= 0; j--) {
                if (arr[index] < arr[j]) {
                    int temp = arr[j];
                    arr[j] = arr[index];
                    arr[index] = temp;
                    index--;
                }
            }
        }
        System.out.println(System.currentTimeMillis());
    }

}
