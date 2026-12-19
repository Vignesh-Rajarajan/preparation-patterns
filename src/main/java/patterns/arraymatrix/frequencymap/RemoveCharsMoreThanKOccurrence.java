package patterns.arraymatrix.frequencymap;

// given eedaaad  and k=3 return eedaad
/**
 * Method: removeKConsecutiveChars(String s, int k)
 * Problem: Keep at most k-1 consecutive copies of a character (e.g. "eedaaad", k=3 gives "eedaad").
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each index i, walk backwards over s to measure the run of equal characters ending at i.
 *  - Keep s.charAt(i) only if that run length is less than k.
 *  - Append kept characters to the result.
 * Time: O(n * k), Space: O(n)
 * Why not enough: re-measures runs; one counter carries the run length.
 *
 * Approach 2: Single Pass with Run Counter
 * Algorithm:
 *  - Append s.charAt(0) and set cnt = 1.
 *  - For each r from 1, if the char equals s.charAt(r - 1) do cnt++, else reset cnt = 1.
 *  - Append c only while cnt < k.
 *  - Return sb.toString().
 * Time: O(n), Space: O(n)
 *
 * Method: removeDuplicates(String A)
 * Problem: Repeatedly remove adjacent equal pairs.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Repeat: scan the string for two adjacent equal characters and delete them.
 *  - Stop when a full scan removes nothing.
 * Time: O(n^2), Space: O(n)
 * Why not enough: each deletion rescans the string; a stack removes in one pass.
 *
 * Approach 2: In-Place Stack using Pointer stptr
 * Algorithm:
 *  - Use arr as a stack with top index stptr = -1.
 *  - If stptr == -1 or arr[i] != arr[stptr], push: stptr++ and arr[stptr] = arr[i].
 *  - Otherwise pop with stptr--.
 *  - Build the answer from arr[0..stptr].
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Clarify whether removal is applied once or repeatedly (k-duplicate removal with a stack of (char, count) cascades).
 *  - k = 1 would remove every character; k <= 0 is invalid.
 *  - Empty string: the code reads s.charAt(0), so guard it.
 */
public class RemoveCharsMoreThanKOccurrence {

    public static String removeKConsecutiveChars(String s, int k) {
        if (s == null || s.length() == 0) return null;
        StringBuilder sb = new StringBuilder();
        sb.append(s.charAt(0));
        int cnt = 1;
        for (int r = 1; r < s.length(); r++) {
            char c = s.charAt(r);
            if (c == s.charAt(r - 1))
                cnt++;
            else {
                cnt = 1;
            }
            if (cnt < k)
                sb.append(c);
        }
        return sb.toString();


    }

    public static void main(String[] args) {
        String[] inputs = {"eedaaad", "xxxtxxxz", "uuuuxaaaaxuuu"};
        for (String i : inputs) {
            System.out.println(removeKConsecutiveChars(i, 3));
        }

        System.out.println(removeDuplicates("aaabcd"));
    }

    public static String removeDuplicates(String A) {
        int stptr = -1;
        char[] arr = A.toCharArray();
        for (int i = 0; i < A.length(); i++) {
            if (stptr == -1 || arr[i] != arr[stptr]) {
                stptr++;
                arr[stptr] = arr[i];
            } else {
                stptr--;
            }
        }
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i <= stptr; i++) {
            ans.append(arr[i]);
        }
        return new String(ans);
    }


}
