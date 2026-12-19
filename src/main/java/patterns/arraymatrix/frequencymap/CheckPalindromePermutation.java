package patterns.arraymatrix.frequencymap;

import java.util.Arrays;

/**
 * Given a string, determine if a permutation of the string could form a palindrome.
 * Input: "code"
 * Output: false
 * Input: "carerac"
   Output: true
 */
/**
 * Problem: Determine whether some permutation of the string can form a palindrome.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate every permutation of the string.
 *  - Check each one for being a palindrome with two pointers.
 *  - Return true if any is.
 * Time: O(n! * n), Space: O(n)
 * Why not enough: factorial time; only parity of character counts matters.
 *
 * Approach 2: Odd-Count Toggle Array
 * Algorithm:
 *  - Keep cache[26] for character parity.
 *  - For each char t, if cache[t - 'a'] > 0 decrement it, otherwise increment it.
 *  - Each entry ends as 1 only when that char occurs an odd number of times; sum the array.
 *  - Return true if the sum <= 1 (at most one odd-count char).
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Clarify case sensitivity, spaces and non-letter characters; the array of 26 only handles lowercase a-z.
 *  - Return one such palindrome (not only a yes/no): put half of each count on both sides and the odd char in the middle.
 *  - Empty string returns true.
 */
public class CheckPalindromePermutation {
    // If a string with an even length is a palindrome, every character in the string must always occur an even number of times. 
    // If the string with an odd length is a palindrome, every character except one of the characters must always occur an even number of times. 
    // Thus, in case of a palindrome, the number of characters with odd number of occurrences can't exceed 1
   
    public boolean canPermutePalindrome(String s) {
        int[] cache = new int[26];

        for(char t: s.toCharArray()){
            if(cache[t-'a']>0){
                cache[t-'a']--;
            }else{
                cache[t-'a']++;
            }
        }

        int result = Arrays.stream(cache).sum();

        return result<=1;
     }
}