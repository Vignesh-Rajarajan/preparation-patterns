package patterns.strings;

import java.util.stream.IntStream;

/**
 * Write a method to replace all the spaces in a string with ‘%20’.
 * You may assume that the string has sufficient space at the end to hold the additional characters,
 * and that you are given the “true” length of the string.
 */
/**
 * Problem: Replace all spaces in a char array with "%20" in place, given the true length.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Count the spaces in the true-length part of the array.
 *  - Allocate a new char array of size trueLength + 2 * spaces.
 *  - Copy characters left to right, replacing each space with %20.
 *  - Return the new array.
 * Time: O(n), Space: O(n)
 * Why not enough: uses extra memory; with enough buffer at the end we can fill in place from the back.
 *
 * Approach 2: Two Pointers from the End
 * Algorithm:
 *  - Set i = str.length - 1 (write pointer) and j = i - extra, where extra = str.length - trueLength (read pointer).
 *  - While i != j, if str[j] is not a space copy str[i--] = str[j--].
 *  - If it is a space, write '0', '2', '%' going backwards using i, and do j--.
 *  - Stop when both pointers meet, since the front part is already in place.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Filling from the back avoids overwriting unread characters - from the front you would need shifting.
 *  - The input must have enough trailing capacity (2 per space); validate or document it.
 *  - Characters other than space (e.g. '&', '%') may also need encoding in real URLs.
 */
public class UrlEncode {
    public void replaceSpaces(char[] str, int trueLength) {
        int i = str.length - 1;
        int extra = str.length - trueLength;
        int j = i - extra;
        while (i != j) {
            if (!Character.isSpaceChar(str[j])) {
                str[i--] = str[j--];
            } else {
                str[i--] = '0';
                str[i--] = '2';
                str[i--] = '%';
                j--;
            }
        }
    }

    public static void main(String[] args) {
        test(new char[17], "Mr John Smith");
        test(new char[12], "Mr John ");
        test(new char[5], "Mr ");
        test(new char[5], " Mr");
        test(new char[8], " Mr ");
        test(new char[3], " ");
        test(new char[20], "Mr  John Smith");
        test(new char[0], "");
    }

    private static void test(char[] str, String s) {
        IntStream.range(0, s.length()).forEach(i -> str[i] = s.charAt(i));
        System.out.print(new String(str) + " - ");
        UrlEncode ob = new UrlEncode();
        ob.replaceSpaces(str, s.length());
        System.out.println(new String(str));
    }
}