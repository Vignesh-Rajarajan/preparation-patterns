package patterns.strings.stringmatching;

import java.util.Arrays;

/**
 * the key to KMP algo is prefix suffix match i.e the longest prefix which is also a suffix (LPS)
 *
 * for example take a pattern abcdabcd
 *
 * the prefix = [a,ab,abc,abcd,abcda,abcdab,abcdabc,final string]
 * the suffix = [d,cd,bcd,abcd,dabcd,cdabcd,bcdabcd, final string]
 * we will not consider final string because that'll be used in last step for final comparison
 *
 * in the above example index abcd is the longest prefix which is same as suffix.
 *
 * This LPS tells which index should we move back to in case of pattern match failure
 */
/**
 * Problem: Find the first index of needle in haystack (strStr) using linear-time pattern matching.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every start index i in haystack, compare needle character by character.
 *  - On a mismatch, move to i+1 and restart the comparison.
 *  - If all needle characters match, return i.
 *  - Return -1 if no start works.
 * Time: O(n * m), Space: O(1)
 * Why not enough: re-compares characters after a mismatch; KMP reuses the LPS table to avoid that.
 *
 * Approach 2: KMP (Longest Prefix Suffix table)
 * Algorithm:
 *  - Build lps[] with computeKMPTable(needle): lps[i] is the length of the longest proper prefix that is also a suffix of needle[0..i].
 *  - Walk i over haystack and j over needle; when characters match advance both.
 *  - If j == m, return i - m as the match start.
 *  - On a mismatch with j != 0, fall back with j = lps[j - 1]; if j == 0, just do i++.
 *  - Return -1 if no match is found.
 * Time: O(n + m), Space: O(m)
 *
 * Follow-ups / Watch out:
 *  - Empty needle conventionally returns 0.
 *  - Be able to explain how lps[] is built (same fall back logic on the pattern itself).
 *  - Follow-up: find all occurrences - after a full match continue with j = lps[m - 1].
 *  - Alternative with simpler code: Z-function or Rabin-Karp.
 */
public class KMP {

    public static void main(String[] args) {
        String given = "abxabcabcabyasd";
        String pattern = "abcaby";
        System.out.println(strStr(given, pattern));
    }


    public static int strStr( String haystack, String needle) {
        if (needle.isEmpty()) return 0;
        int[] lps = computeKMPTable(needle);
        int i = 0, j = 0, n = haystack.length(), m = needle.length();
        while (i < n) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                ++i; ++j;
                if (j == m) return i - m; // found solution
            } else {
                if (j != 0) j = lps[j - 1]; // try match with longest prefix suffix
                else i++; // don't match -> go to next character of `haystack` string
            }
        }
        return -1;
    }
    private static int[] computeKMPTable(String pattern) {
        int i = 1, j = 0, n = pattern.length();
        int[] lps = new int[n];
        while (i < n) {
            if (pattern.charAt(i) == pattern.charAt(j)) {
                lps[i++] = ++j;
            } else {
                if (j != 0) {
                    j = lps[j - 1]; // try match with longest prefix suffix
                }
                else{
                    i++; // don't match -> go to next character
                }
            }
        }
        return lps;
    }

}
