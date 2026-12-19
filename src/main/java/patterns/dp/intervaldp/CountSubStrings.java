package patterns.dp.intervaldp;

/**
 * Problem: Count palindromic substrings in a string.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate all substrings (i, j).
 *  - Check each with a two-pointer palindrome test.
 *  - Count the palindromic ones.
 * Time: O(n^3), Space: O(1)
 * Why not enough: palindromes share structure: s[i..j] is a palindrome iff its ends match and the inside is one.
 *
 * Method: countSubstrings()   (Expand Around Center)
 * Algorithm:
 *  - For each index i, expand around centers (i, i) for odd and (i, i+1) for even palindromes.
 *  - Expansion continues while s[start] == s[end] within bounds, each match adds 1 to count.
 *  - Sum counts over all centers.
 * Time: O(n^2), Space: O(1)
 *
 * Method: countSubstring()   (Tabulation)
 * Algorithm:
 *  - State: dp[i][j] = true if s[i..j] is a palindrome.
 *  - Base: dp[i][i] = true (count = n); length 2 is a palindrome if the chars are equal.
 *  - Transition: for len >= 3, dp[i][j] = s[i] == s[j] && dp[i+1][j-1]; increment count.
 *  - Answer: count.
 * Time: O(n^2), Space: O(n^2)
 *
 * Follow-ups / Watch out:
 *  - Manacher's algorithm counts all palindromic substrings in O(n).
 *  - Pitfall: count single characters and both odd and even centres; substrings with different positions but equal text are counted separately.
 *  - Space note: the expand-around-center version is O(1) while the dp table is O(n^2).
 *  - Follow-up: longest palindromic substring or minimum palindrome partition.
 */
public class CountSubStrings {
    public int countSubstrings(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++)
            count += countSubstrings(s, i, i) + countSubstrings(s, i, i + 1);
        return count;
    }

    private int countSubstrings(String s, int start, int end) {
        int count = 0;
        while (start >= 0 && end < s.length() && s.charAt(start--) == s.charAt(end++))
            count++;
        return count;
    }

    public static int countSubstring(String s) {
        int n = s.length();
        if (n < 2)
            return n;
        int count = n;
        boolean[][] dp = new boolean[n][n];

        // size 1 substrings are palindromes
        for (int i = 0; i < n; i++)
            dp[i][i] = true;

        // for size 2 substrings, check first and last char
        for (int i = 0; i + 1 < n; i++)
            if (s.charAt(i) == s.charAt(i + 1)) {
                dp[i][i + 1] = true;
                count++;
            }

        // for size = 3+
        for (int len = 2; len < n; len++) // controls the size of the substring
            for (int i = 0; i + len < n; i++) { // controls the start index
                int j = i + len; // end index
                System.out.print(i + " - " + j + " ");
                // if s.charAt(i) == s.charAt(j) means the substring's first and last are equal letters
                // we don't have to check the contents, we just have to check if lower diagonal is true
                // lower diagonal is the result of the content in between s.charAt(i) == s.charAt(j)

                if ((s.charAt(i) == s.charAt(j)) && dp[i + 1][j - 1]) {
                    dp[i][j] = true;
                    count++;
                }
                System.out.println();
            }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countSubstring("aaaa"));
    }
}
