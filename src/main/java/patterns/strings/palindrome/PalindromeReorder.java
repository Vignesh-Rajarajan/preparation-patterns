package patterns.strings.palindrome;

/**
 * https://cses.fi/problemset/task/1755
 * https://www.youtube.com/watch?v=ou8Xhp_YO8E&t=767s
 */
/**
 * https://cses.fi/problemset/task/1755
 * Problem: Rearrange the characters of s into a palindrome, or return "" if impossible.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate all permutations of s.
 *  - Check each permutation for being a palindrome.
 *  - Return the first one found, else an empty string.
 * Time: O(n! * n), Space: O(n)
 * Why not enough: factorial growth; a palindrome exists iff at most one letter has an odd count, which a count array decides in O(n).
 *
 * Approach 2: Frequency Count and Mirror Build
 * Algorithm:
 *  - Count each letter into arr[26] using arr[c - 'A']++.
 *  - Scan counts and track oddCharPos; return "" if more than one odd count exists or odd count does not match s.length() parity.
 *  - Build the left half by appending each letter arr[i] / 2 times into sb.
 *  - Keep s1 as the reverse of that half.
 *  - Return left half + odd char (if any) + s1.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - At most one odd-count letter is allowed; the code's odd check uses == 1, so counts of 3, 5, ... are missed - verify with counts like AAA.
 *  - Output must be deterministic if the judge expects a specific palindrome.
 *  - Even length with an odd count letter is impossible, odd length requires exactly one.
 */
public class PalindromeReorder {

    public static String reorderToPalindrome(String s) {

        int[] arr = new int[26];

        for (char c : s.toCharArray()) {
            arr[c - 'A']++;
        }

        int oddCharPos = -1;

        for (int i = 0; i < 26; i++) {
            if (arr[i] == 1 && oddCharPos != -1) {
                return "";
            } else if (arr[i] == 1 && oddCharPos == -1) {
                oddCharPos = i;
            }
        }

        if (oddCharPos == -1 && s.length() % 2 == 1) return "";
        if (oddCharPos != -1 && s.length() % 2 == 0) return "";

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 26; i++) {
            for (int j = 0; j < arr[i] / 2; j++) {
                sb.append(Character.toString(i + 'A'));
            }
        }

        String s1 = sb.reverse().toString();
        sb.reverse();
        if (oddCharPos != -1) {
            sb.append(Character.toString(oddCharPos + 'A'));
        }
        return sb.append(s1).toString();
    }

    public static void main(String[] args) {
        System.out.println(reorderToPalindrome("AAAACACBA"));
    }
}
