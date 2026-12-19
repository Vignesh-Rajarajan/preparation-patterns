package patterns.dp.editdistance;

// https://leetcode.com/problems/edit-distance/
/**
 * Problem: Minimum insert / delete / replace operations to convert word1 into word2.
 * https://leetcode.com/problems/edit-distance/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Compare the last characters of word1 and word2.
 *  - If they are equal recurse on both shortened strings with no cost.
 *  - Otherwise try insert, delete and replace, recursing on the corresponding indices, and add 1.
 *  - Base: if one string is empty the cost is the remaining length of the other.
 * Time: O(3^max(m, n)), Space: O(m + n)
 * Why not enough: the same (i, j) prefix pairs are recomputed many times.
 *
 * Method: dynamicEditDistance() / minDistance()   (Tabulation)
 * Algorithm:
 *  - State: dp[i][j] = edit distance between first i chars of word1 and first j chars of word2.
 *  - Base: dp[i][0] = i and dp[0][j] = j.
 *  - Transition: equal chars dp[i-1][j-1]; else 1 + min(dp[i-1][j-1], dp[i-1][j], dp[i][j-1]).
 *  - Answer: dp[n][m] (dynamicEditDistance also backtracks via printActualEdits()).
 * Time: O(n * m), Space: O(n * m)
 *
 * Method: minDistanceRecursion()   (Memoization)
 * Algorithm:
 *  - State: cache[idx1][idx2] = edit distance of word1[0..idx1] and word2[0..idx2].
 *  - Base: idx2 < 0 returns idx1 + 1; idx1 < 0 returns idx2 + 1.
 *  - Transition: equal chars recurse (idx1-1, idx2-1); else 1 + min(replace, insert, delete) of the three neighbours.
 *  - Answer: recursionUtil(word1, word2, len1-1, len2-1, cache).
 * Time: O(n * m), Space: O(n * m)
 *
 * Follow-ups / Watch out:
 *  - Reconstruct the actual edit script: printActualEdits() backtracks through the table (it currently only walks and does not print the operations).
 *  - Space optimise to two rows (O(min(m, n))), but then the path cannot be reconstructed without Hirschberg's algorithm.
 *  - Variants: different costs per operation, or only insert/delete (then it equals m + n - 2 * LCS).
 *  - Pitfall: row 0 and column 0 must be initialised to i and j; null strings need handling.
 */
public class EditDistance {


    public static void main(String args[]) {
        String str1 = "abcd";
        String str2 = "bcad";
        EditDistance editDistance = new EditDistance();
        int result = editDistance.dynamicEditDistance(str1.toCharArray(), str2.toCharArray());
        System.out.print(result);
    }

    /**
     * Uses bottom up DP to find the edit distance
     */
    public int dynamicEditDistance(char[] str1, char[] str2) {
        int temp[][] = new int[str1.length + 1][str2.length + 1];

        for (int i = 0; i < temp[0].length; i++) {
            temp[0][i] = i; // it's number of edits to make top row empty, remember dp[0][0]="" empty char
        }

        for (int i = 0; i < temp.length; i++) {
            temp[i][0] = i; // it's number of edits to make empty char into first col values, remember dp[0][0]="" empty char
        }

        for (int i = 1; i <= str1.length; i++) {
            for (int j = 1; j <= str2.length; j++) {
                if (str1[i - 1] == str2[j - 1]) {
                    temp[i][j] = temp[i - 1][j - 1];
                } else {
                    temp[i][j] = 1 + min(temp[i - 1][j - 1], temp[i - 1][j], temp[i][j - 1]);
                }
            }
        }
        printActualEdits(temp, str1, str2);
        return temp[str1.length][str2.length];

    }

    /**
     * Prints the actual edits which needs to be done.
     */
    public void printActualEdits(int T[][], char[] str1, char[] str2) {
        int i = T.length - 1;
        int j = T[0].length - 1;
        while (true) {
            if (i == 0 || j == 0) {
                break;
            }
            if (str1[i - 1] == str2[j - 1]) {
                i = i - 1;
                j = j - 1;
            } else if (T[i][j] == T[i - 1][j - 1] + 1) {
                System.out.println("Edit " + str2[j - 1] + " in string2 to " + str1[i - 1] + " in string1");
                i = i - 1;
                j = j - 1;
            } else if (T[i][j] == T[i - 1][j] + 1) {
                System.out.println("Delete in string1 " + str1[i - 1]);
                i = i - 1;
            } else if (T[i][j] == T[i][j - 1] + 1) {
                System.out.println("Delete in string2 " + str2[j - 1]);
                j = j - 1;
            } else {
                throw new IllegalArgumentException("Some wrong with given data");
            }
        }
    }

    public int minDistance(String word1, String word2) {
        if (word1 == null) return word2.length();
        if (word2 == null) return word1.length();

        int[][] dp = new int[word1.length() + 1][word2.length() + 1];

        for (int i = 0; i <= word1.length(); i++) dp[i][0] = i;
        for (int j = 0; j <= word2.length(); j++) dp[0][j] = j;

        for (int i = 1; i <= word1.length(); i++) {
            for (int j = 1; j <= word2.length(); j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
                }
            }
        }

        return dp[word1.length()][word2.length()];
    }

    public int minDistanceRecursion(String word1, String word2) {
        Integer[][] cache = new Integer[word1.length()][word2.length()];
        return recursionUtil(word1, word2, word1.length() - 1, word2.length() - 1, cache);
    }

    int recursionUtil(String word1, String word2, int idx1, int idx2, Integer[][] cache) {
        //When idx2<0, you need to delete all remaining characters in word1 (idx1+1 operations)
        if (idx2 < 0) {
            return idx1 + 1; // Need to add 1 since idx1 is 0-based
        }
        //When idx1<0, you need to insert all remaining characters from word2 (idx2+1 operations)
        if (idx1 < 0) {
            return idx2 + 1; // Need to add 1 since idx2 is 0-based
        }

        if (cache[idx1][idx2] != null) {
            return cache[idx1][idx2];
        }

        if (word1.charAt(idx1) == word2.charAt(idx2)) {
            return cache[idx1][idx2] = recursionUtil(word1, word2, idx1 - 1, idx2 - 1, cache);
        }

        return cache[idx1][idx2] = 1 + Math.min(recursionUtil(word1, word2, idx1 - 1, idx2 - 1, cache),
                Math.min(recursionUtil(word1, word2, idx1, idx2 - 1, cache), recursionUtil(word1, word2, idx1 - 1, idx2, cache)));

    }

    private int min(int a, int b, int c) {
        int l = Math.min(a, b);
        return Math.min(l, c);
    }

}


