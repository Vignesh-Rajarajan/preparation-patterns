package patterns.backtracking.subsets;

//https://leetcode.com/problems/maximum-score-words-formed-by-letters/
/**
 * https://leetcode.com/problems/maximum-score-words-formed-by-letters/
 * Problem: Pick a set of words formable from the given letters (each used once) to maximize the total score.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate all 2^n subsets of words.
 *  - For each subset count the letters needed.
 *  - If the needed counts fit within the available letters, add up the word scores.
 *  - Return the maximum score.
 * Time: O(2^n * L), Space: O(26)
 * Why not enough: each subset recounts letters from scratch; backtracking updates letter counts incrementally and abandons any branch that runs out of letters.
 *
 * Approach 2: Backtracking
 * Algorithm:
 *  - Count available letters in letterCnt.
 *  - In backtrack(start, words), for each i >= start compute currentWordScore via getWordScoreIfPossible (-1 if letters are insufficient).
 *  - If possible: deduct the word's letters from letterCnt, recurse with i + 1, and take currentWordScore + result.
 *  - Restore the letters (backtrack) and keep the best value in max.
 * Time: O(2^n * L), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Words that cannot be formed even alone can be filtered up front.
 *  - Each word is used at most once; letters are shared across the chosen words.
 *  - Bitmask DP is possible for n <= 14, but letter counts make plain backtracking simpler.
 *  - A word with a negative-looking score cannot occur (scores >= 0) so skipping is only needed for feasibility.
 */
public class MaxScoreFormedByLetters {
    int[] letterCnt;
    int[] score;

    public int maxScoreWords(String[] words, char[] letters, int[] score) {
        this.score = score;
        this.letterCnt = new int[26];
        for (char c : letters) {
            letterCnt[c - 'a']++;
        }

        return backtrack(0, words);
    }

    private int backtrack(int start, String[] words) {
        int max = 0;

        // Try every word from the current 'start' position to the end
        for (int i = start; i < words.length; i++) {
            int currentWordScore = getWordScoreIfPossible(words[i]);

            if (currentWordScore > 0) {
                // 1. Choose: Deduct letters
                for (char c : words[i].toCharArray()) letterCnt[c - 'a']--;

                // 2. Explore: Move to 'i + 1' and add current score
                int res = currentWordScore + backtrack(i + 1, words);
                max = Math.max(max, res);

                // 3. Un-choose (Backtrack): Restore letters
                for (char c : words[i].toCharArray()) letterCnt[c - 'a']++;
            }
        }

        return max;
    }

    // Combined check and score calculation for efficiency
    private int getWordScoreIfPossible(String word) {
        int wordScore = 0;
        int[] tempCnt = new int[26];
        boolean canForm = true;

        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            tempCnt[idx]++;
            if (tempCnt[idx] > letterCnt[idx]) {
                canForm = false;
                break;
            }
            wordScore += score[idx];
        }
        return canForm ? wordScore : -1;
    }
}
