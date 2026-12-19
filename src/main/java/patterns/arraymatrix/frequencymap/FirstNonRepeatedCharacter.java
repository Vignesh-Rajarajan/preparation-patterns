package patterns.arraymatrix.frequencymap;

//https://leetcode.com/problems/first-unique-character-in-a-string/description/
/**
 * https://leetcode.com/problems/first-unique-character-in-a-string/description/
 * Problem: Return the index of the first non-repeating character in s, or -1.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each index i, scan the whole string for another occurrence of s.charAt(i).
 *  - Return i for the first character with no other occurrence.
 *  - Return -1 if none.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; counting first then scanning is two linear passes.
 *
 * Approach 2: Two-Pass Frequency Array
 * Algorithm:
 *  - Count each character of s in freq[26].
 *  - Loop through s again from index 0.
 *  - Return the first i where freq[s.charAt(i) - 'a'] == 1.
 *  - Return -1 if none.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Array of 26 assumes lowercase; use int[256] or a LinkedHashMap for arbitrary characters.
 *  - Stream version needs a queue or linked list (see the stream problem).
 *  - Empty string returns -1.
 */
public class FirstNonRepeatedCharacter {
    public static int firstUniqChar(String s) {
        int freq[] = new int[26];
        for (int i = 0; i < s.length(); i++)
            freq[s.charAt(i) - 'a']++;
        // loop the same string again to find first occurrence not freq array
        for (int i = 0; i < s.length(); i++)
            if (freq[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        return -1;
    }

    public static void main(String args[]) {
        String str = "practiceproblems";

        int index = firstUniqChar(str);
        if (index == -1) {
            System.out.print("Either all characters are repeating or string is empty");
        } else {
            System.out.print("First non-repeating character" + " is " + str.charAt(index));
        }
    }
}
