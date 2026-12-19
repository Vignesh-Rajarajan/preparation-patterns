package patterns.backtracking.gridsearch;

/**
 * https://leetcode.com/problems/word-search/
 *
 * tricky dfs
 *
 * I don't think BFS is feasible here.
 * This is because we would need to separately track visited_elements for each entry in the queue which will increase the Space Complexity to skyrocket.
 * Every time you dequeue and move in 3 other directions (worst case), you will be creating clones of the visited array for each of 3 directions.
 * In case of BFS, space complexity will be O(nm3^(n^2 * m^2))
 */
/**
 * https://leetcode.com/problems/word-search/
 * Problem: Check whether a word can be formed by a path of adjacent cells in a grid without reusing a cell.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate every path of word.length() adjacent cells in the grid (up to 4^L per start).
 *  - Allow cells to repeat while generating.
 *  - Compare the characters along each path with the word and reject paths that reuse a cell.
 *  - Return true if any path matches.
 * Time: O(m * n * 4^L), Space: O(L)
 * Why not enough: it builds paths first and checks later; DFS aborts as soon as a character mismatches and excludes the cell it just came from.
 *
 * Approach 2: DFS Backtracking
 * Algorithm:
 *  - For every cell (i, j) equal to word.charAt(0), start search(board, word, i, j, 0).
 *  - Return true when index == word.length(); return false if out of bounds or board[i][j] != word.charAt(index).
 *  - Mark the cell with ' ' and try up, down, left and right with index + 1.
 *  - If none succeed, restore board[i][j] = word.charAt(index) and return false.
 * Time: O(m * n * 3^L), Space: O(L)
 *
 * Follow-ups / Watch out:
 *  - Word longer than the number of cells, or letter counts in the board insufficient: return false early.
 *  - Pruning: if the word's last letter is rarer than the first, search the reversed word.
 *  - Word Search II (many words) needs a Trie to share prefixes.
 *  - Mutating the board with ' ' as the visited mark assumes the board never contains spaces and is not thread-safe.
 */
public class WordSearch {

    public static boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                // to find out first char is in board
                if ((word.charAt(0) == board[i][j]) && search(board, word, i, j, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean search(char[][] board, String word, int i, int j, int index) {
        if (index == word.length()) {
            return true;
        }

        if (i >= board.length || i < 0 || j >= board[i].length || j < 0 || board[i][j] != word.charAt(index)) {
            return false;
        }

        board[i][j] = ' ';
        if (search(board, word, i - 1, j, index + 1) || search(board, word, i + 1, j, index + 1)
                || search(board, word, i, j - 1, index + 1) || search(board, word, i, j + 1, index + 1)) {
            return true;
        }
        // resetting to old char since its DFS

        board[i][j] = word.charAt(index);
        return false;
    }

    public static void main(String[] args) {
        char[][] board = {{'C', 'A', 'A'},
                {'A', 'A', 'A'},
                {'B', 'C', 'D'}};

        System.out.println(exist(board, "AAB"));
    }
}
