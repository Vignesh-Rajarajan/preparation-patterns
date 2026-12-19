package patterns.twopointers.stringreversal;

/**
 * https://leetcode.com/problems/reverse-words-in-a-string/
 * tricky
 */
/**
 * https://leetcode.com/problems/reverse-words-in-a-string/
 * Problem: Reverse the order of words in a string, treating text inside single quotes as one word.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Split the string by spaces into words (respecting quoted text).
 *  - Store the words in a list.
 *  - Iterate from the last word to the first and join with a single space.
 * Time: O(n), Space: O(n)
 * Why not enough: extra arrays; the char array reverse-twice approach reduces auxiliary structures.
 *
 * Approach 2: In-place Reverse Twice
 * Algorithm:
 *  - Convert s to char[] str and replace spaces inside quotes with '-' (tracked by inQuote) so quoted text acts as one word.
 *  - Reverse the whole array with reverse(str, 0, str.length - 1).
 *  - Scan with end, skip spaces, copy each word to resultPos, add a single space between words and reverse each word back.
 *  - Convert '-' back to spaces for indices below resultPos.
 *  - Return new String(str, 0, resultPos).
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Multiple spaces and leading or trailing spaces: collapse to single spaces and trim.
 *  - Quoted text must be treated as one word - handle unbalanced quotes explicitly.
 *  - A literal '-' in the input would be confused with the placeholder used for quoted spaces.
 *  - Reverse the words in place without extra array is only possible for mutable char[].
 */
public class ReverseString {
    public static void main(String[] args) {
        ReverseString reverseString = new ReverseString();

        String s2 = "  lets go to 'new york'  ";
        System.out.println(reverseString.reverseWords(s2)); // Output: "'new york' to go lets"
    }

    public String reverseWords(String s) {
        // Step 1: Replace spaces inside quotes with hyphens
        char[] str = s.toCharArray();
        boolean inQuote = false;
        for (int i = 0; i < str.length; i++) {
            if (str[i] == '\'') {
                inQuote = !inQuote;
            } else if (inQuote && str[i] == ' ') {
                str[i] = '-';
            }
        }

        // Step 2: Reverse the entire string (your original code)
        reverse(str, 0, str.length - 1);

        int start, end = 0;
        int n = str.length;
        int resultPos = 0;

        // Step 3: Process words (modified to handle hyphens)
        while (end < n) {
            while (end < n && str[end] == ' ') end++;
            if (end == n) break;

            if (resultPos > 0) {
                str[resultPos++] = ' ';
            }

            start = resultPos;
            while (end < n && str[end] != ' ') {
                str[resultPos++] = str[end++];
            }

            reverse(str, start, resultPos - 1);
        }

        // Step 4: Convert hyphens back to spaces
        for (int i = 0; i < resultPos; i++) {
            if (str[i] == '-') {
                str[i] = ' ';
            }
        }

        return new String(str, 0, resultPos);
    }

    private void reverse(char[] arr, int i, int j) {
        while (i < j) {
            char tmp = arr[i];
            arr[i++] = arr[j];
            arr[j--] = tmp;
        }
    }
}

