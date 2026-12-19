package patterns.stack.simulation;

/**
 * https://www.geeksforgeeks.org/recursively-remove-adjacent-duplicates-given-string/
 */
/**
 * https://www.geeksforgeeks.org/recursively-remove-adjacent-duplicates-given-string/
 *
 * Problem: Repeatedly remove adjacent duplicate characters from a string.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Repeat until no change.
 *  - Scan for the first pair of adjacent equal characters.
 *  - Delete both characters.
 *  - Restart the scan from the beginning.
 * Time: O(n^2), Space: O(n)
 * Why not enough: Restarting after each deletion is quadratic; the stack handles cascades in one pass.
 *
 * Approach 2: Stack (in-place using char array)
 * Algorithm:
 *  - Use res as the stack and i as its top pointer; j scans the input.
 *  - Copy res[i] = res[j].
 *  - If i > 0 and res[i - 1] == res[i], pop both by i -= 2.
 *  - Return new String(res, 0, i).
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - This removes pairs ("aaa" becomes "a"); the k-duplicates version needs counts on the stack.
 *  - Removal can cascade, e.g. "abba" becomes empty.
 *  - Empty result returns an empty string.
 *  - In place on a char array uses O(1) extra space apart from the array.
 */
public class RemoveAdjacentDuplicates {


    public static void main(String[] args) {
        System.out.println(removeDuplicatesLee("azxxzy"));
        System.out.println(removeDuplicatesLee("aaaa"));
        System.out.println(removeDuplicatesLee("abbaca"));
    }

    public static String removeDuplicatesLee(String s) {
        int i = 0;
        int n = s.length();
        char[] res = s.toCharArray();
        for (int j = 0; j < n; j++, i++) {
            res[i] = res[j];
            if (i > 0 && res[i - 1] == res[i]) {
                i -= 2;
            }
        }
        return new String(res, 0, i);
    }
}