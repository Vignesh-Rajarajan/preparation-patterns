package patterns.twopointers;

//https://leetcode.com/problems/is-subsequence/
/**
 * https://leetcode.com/problems/is-subsequence/
 * Problem: Subsequence checks between two strings.
 *
 * Method: isSubsequence()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Generate every subsequence of t (2^n choices).
 *  - Compare each with s.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: exponential; a single greedy pass over t decides it.
 * Approach 1: Two Pointers
 * Algorithm:
 *  - Return false if s is longer than t and true if s is empty.
 *  - Keep searchNext as the index in s of the next character to find.
 *  - Loop i over t; when t.charAt(i) == s.charAt(searchNext), do searchNext++.
 *  - Return true once searchNext == s.length(); return false after the loop.
 * Time: O(n), Space: O(1)
 *
 * Method: appendCharacters()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Try appending 0, 1, 2, ... characters of t's tail to s.
 *  - For each choice check the subsequence condition with a scan.
 * Time: O(n * m), Space: O(1)
 * Why not enough: repeated scans; one greedy pass finds the longest matched prefix of t directly.
 * Approach 2: Greedy Matching of t in s
 * https://leetcode.com/problems/append-characters-to-string-to-make-subsequence/
 * Algorithm:
 *  - If s is empty return t.length().
 *  - Loop i over s; when s.charAt(i) == t.charAt(searchNext), do searchNext++.
 *  - If searchNext == t.length(), return 0.
 *  - Otherwise return t.length() - searchNext as the characters to append.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Follow-up: many queries s1..sk against one t - preindex positions per character and binary search (or build a next-occurrence table).
 *  - Empty s is always a subsequence; s longer than t never is.
 *  - appendCharacters matches a PREFIX of t greedily against s; the answer is the unmatched suffix length of t.
 */
public class IsSubsequence {
    // Input: s = "abc", t = "ahbgdc"
    // Output: true
    // Input: s = "axc", t = "ahbgdc"
    // Output: false
    public boolean isSubsequence(String s, String t) {
        if (s.length() > t.length()){
            return false;
        }
        if (s.isEmpty()){
            return true;
        }
        int searchNext = 0;
        for (int i = 0; i < t.length(); i++){
            if (t.charAt(i) == s.charAt(searchNext)){
                searchNext++;
                if (searchNext == s.length()){
                    return true;
                }
            }
        }
        return false;
    }
    // https://leetcode.com/problems/append-characters-to-string-to-make-subsequence/
    public int appendCharacters(String s, String t) {
        if (s.isEmpty()){
            return t.length();
        }

        int searchNext=0;
        for(int i=0;i<s.length();i++){
            if (s.charAt(i) == t.charAt(searchNext)){
                searchNext++;
            }
            if (searchNext==t.length()){
                return 0;
            }
        }

        return t.length()-searchNext;
    }
}