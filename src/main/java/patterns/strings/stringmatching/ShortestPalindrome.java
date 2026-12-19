package patterns.strings.stringmatching;

//https://leetcode.com/problems/shortest-palindrome/
/**
 * https://leetcode.com/problems/shortest-palindrome/
 * Problem: Add characters only at the front of s to make the shortest possible palindrome.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try prefix lengths from n down to 1.
 *  - Check whether s[0..len-1] is a palindrome.
 *  - On the first success, reverse the remaining suffix and prepend it.
 *  - Return the result.
 * Time: O(n^2), Space: O(n)
 * Why not enough: each prefix check is linear; hashing or KMP finds the longest palindromic prefix in linear time.
 *
 * Approach 2: Rolling Hash for Longest Palindromic Prefix
 * Algorithm:
 *  - Keep prefix (forward hash) and suffix (reverse hash) with base = 29, power and mod = 1e9+7.
 *  - For each i, update prefix = prefix * base + c and suffix = suffix + c * power, then power = power * base.
 *  - When prefix == suffix, s[0..i] is a palindrome so set lastIndex = i.
 *  - Take nonPalindromeSuffix = s.substring(lastIndex + 1) and reverse it into reversedSuffix.
 *  - Return reversedSuffix + s.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Equivalent trick: KMP prefix table on s + '#' + reverse(s).
 *  - Rolling hash can have collisions - a second modulus or verification makes it safe.
 *  - Empty and single character strings are already palindromes.
 */
public class ShortestPalindrome {
    //https://youtu.be/niOT-FK1RH8
    //
    public String shortestPalindrome(String s) {
        if (s == null || s.length() == 0) {
            return s;
        }

        long prefix = 0;
        long suffix = 0;
        long base = 29;
        long power = 1;
        // Use a large prime to minimize collisions
        long mod = 1_000_000_007;
        int lastIndex = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a' + 1;

            // Rolling hash from Left -> Right
            prefix = (prefix * base + c) % mod;

            // Rolling hash from Right -> Left (simulated)
            // This effectively calculates the hash of the reverse of s[0...i]
            suffix = (suffix + c * power) % mod;

            power = (power * base) % mod;

            // If the forward hash equals the reverse hash,
            // the substring s[0...i] is a palindrome.
            if (prefix == suffix) {
                lastIndex = i;
            }
        }

        // 1. Get the part of the string strictly AFTER the longest palindromic prefix
        String nonPalindromeSuffix = s.substring(lastIndex + 1);

        // 2. Reverse that part
        String reversedSuffix = new StringBuilder(nonPalindromeSuffix).reverse().toString();

        // 3. Prepend it to the original string
        return reversedSuffix + s;
    }
}
