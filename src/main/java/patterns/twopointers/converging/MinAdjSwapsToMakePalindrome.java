package patterns.twopointers.converging;

/**
 * https://leetcode.com/discuss/interview-question/351783/
 * https://www.youtube.com/watch?v=zXpYs8j5oI8&ab_channel=Insidecode
 *
 * TODO
 */
/**
 * https://leetcode.com/discuss/interview-question/351783/
 * Problem: Find the minimum number of adjacent swaps to turn a string into a palindrome (-1 if impossible).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try every possible adjacent swap sequence using BFS over string states.
 *  - Stop when a palindrome appears.
 *  - Return the number of swaps taken.
 * Time: exponential, Space: exponential
 * Why not enough: state space explodes; greedy matching from the outside in is O(n^2).
 *
 * Approach 2: Greedy Two Pointers
 * Algorithm:
 *  - Use isShuffledPalindrome (letter counts with at most one odd) and return -1 if false.
 *  - Set left = 0 and right = chars.length - 1; if chars[left] == chars[right] move both inward.
 *  - Otherwise search searcher from right down to find a char matching chars[left].
 *  - If none is found (searcher == left), swap left with left + 1 and count a swap.
 *  - Else bubble chars[searcher] to right with adjacent swaps, counting each, then left++ and right--.
 * Time: O(n^2), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - First check feasibility: at most one character with an odd count.
 *  - The odd-count middle character needs special handling (swap toward the center by one).
 *  - The swap count is the sum of distances moved; it is O(n^2) because of the inner bubbling.
 */
public class MinAdjSwapsToMakePalindrome {

    private int getNoOfSwaps(String s) {
        if (s == null || s.length() == 0) return -1;
        int totalSwaps = 0;

        if (isShuffledPalindrome(s)) {
            char[] chars = s.toCharArray();
            int left = 0, right = chars.length - 1;

            while (right > left) {
                if (chars[left] != chars[right]) {
                    int searcher = right;
                    while (searcher > left && chars[searcher] != chars[left]) searcher--;

                    if (searcher == left) { //When no matching character found
                        swap(chars, left, left + 1);
                        totalSwaps++;

                    } else { //When Matching character found swap until K reaches p2 position
                        while (searcher < right) {
                            swap(chars, searcher, searcher + 1);
                            totalSwaps++;
                            searcher++;
                        }
                        left++;
                        right--;
                    }
                } else {
                    left++;
                    right--; //When the characters are equal move on
                }
            }
            return totalSwaps;
        } else return -1;
    }

    private static void swap(char[] chars, int k, int i) {
        char temp = chars[k];
        chars[k] = chars[i];
        chars[i] = temp;
    }

    private boolean isShuffledPalindrome(String s) {
        int[] occurrence = new int[26];
        int oddCount = 0;

        for (int i = 0; i < s.length(); i++) occurrence[s.charAt(i) - 'a']++;
        for (int value : occurrence) if (value % 2 != 0) oddCount++;
        return oddCount <= 1;
    }
}
