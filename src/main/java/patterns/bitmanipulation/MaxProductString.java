package patterns.bitmanipulation;

/**
 * Problem: Find the maximum product of lengths of two words that share no common letters.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each pair of words i < j, compare them character by character.
 *  - Use a boolean[26] (or nested loops) to detect any shared letter.
 *  - If no letter is shared, update max with len(i) * len(j).
 *  - Return max.
 * Time: O(n^2 * L), Space: O(1) where L = word length
 * Why not enough: comparing characters per pair repeats work; bitmasks make each pair check O(1).
 *
 * Approach 2: Bitmask per Word
 * Algorithm:
 *  - For each word, build num by setting num |= 1 << (ch - 'a') for each character.
 *  - Store the mask in checker[i].
 *  - For each pair i < j, check (checker[i] & checker[j]) == 0.
 *  - If no common letters, update max = Math.max(max, words[i].length() * words[j].length()).
 *  - Return max.
 * Time: O(L + n^2), Space: O(n) where L = total characters
 *
 * Follow-ups / Watch out:
 *  - Edge: fewer than 2 words or all words sharing letters returns 0.
 *  - Follow-up: words with duplicate masks - keep only the longest word per mask to shrink n (at most 2^26 masks).
 *  - Pitfall: mask uses 26 bits so int is enough; uppercase or Unicode input needs a wider mask or a map.
 */
public class MaxProductString {

    public int maxProduct(String[] words) {
        int[] checker = new int[words.length];
        int max = 0;
        // populating the checker array with their respective numbers
        for (int i = 0; i < checker.length; i++) {
            int num = 0;
            for (int j = 0; j < words[i].length(); j++) {

                // a 1->1
                // b 2->10
                // c 4->100
                // ab 3->11
                // ac 5->101
                // abc 7->111
                // az 33554433->10000000000000000000000001

                num |= 1 << (words[i].charAt(j) - 'a');
                //System.out.println(words[i].charAt(j)+"->"+num+ "->"+Integer.toBinaryString(num) );
            }

            checker[i] = num;
        }

        for (int i = 0; i < words.length; i++) {
            for (int j = i + 1; j < words.length; j++) {
                // bitwise and operation between two numbers
                // if the result is 0, then there is no common character
                // if the result is not 0, then there is a common character
                if ((checker[i] & checker[j]) == 0)
                    max = Math.max(max, words[i].length() * words[j].length());
            }
        }
        System.out.println(max);
        return max;
    }


    public static void main(String[] args) {
        MaxProductString m = new MaxProductString();
        m.maxProduct(new String[]{"abcw", "baz", "foo", "bar", "xtfn", "abcdef"});
        m.maxProduct(new String[]{"a", "ab", "abc", "d", "cd", "bcd", "abcd"});
        m.maxProduct(new String[]{"a", "aa", "aaa", "aaaa"});
    }
}