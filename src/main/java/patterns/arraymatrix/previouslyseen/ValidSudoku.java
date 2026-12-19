package patterns.arraymatrix.previouslyseen;

import java.util.HashSet;
import java.util.Set;

/**
 * Problem: Determine whether a 9x9 Sudoku board is valid (no repeats in any row, column or 3x3 block).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each filled cell (i, j), scan its whole row, whole column and 3x3 block.
 *  - Compare the digit with every other cell in those three groups.
 *  - If the same digit appears elsewhere, return false.
 *  - Return true if no conflicts are found.
 * Time: O(81 * 27) = O(1) for a fixed board, Space: O(1)
 * Why not enough: it re-scans the same groups for every cell; one pass with seen-keys is cleaner and generalises to N x N as O(N^2).
 *
 * Approach 2: Hash Set of Seen Keys
 * Algorithm:
 *  - Iterate every cell (i, j) of board and skip '.'.
 *  - Build keys for number in its row i, column j and block (i / 3, j / 3).
 *  - Use seen.add(key); if any add returns false, the number was seen before, so return false.
 *  - If all cells pass, return true.
 * Time: O(1) (fixed 81 cells), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Valid is not the same as solvable: this only checks the filled cells, a follow-up is to solve the board with backtracking.
 *  - Faster variant: replace string keys with three boolean[9][9] arrays or bitmasks per row, column and block.
 *  - Block index must be (i / 3, j / 3); using i / 3 + j alone collides across blocks.
 *  - Generalise to N x N with sqrt(N) blocks.
 */
public class ValidSudoku
{
    public boolean isValidSudoku(char[][] board) {
        Set<String> seen = new HashSet<>();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] != '.') {
                    char number = board[i][j];
                    if (!seen.add(number + "seen in row" + i) || !seen.add(number + "seen in col" + j)
                            || !seen.add(number + "seen in block" + i / 3 + "-" + j / 3)) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
    public static void main(String[] args) {
        char[][] board = { { '5', '3', '.', '.', '7', '.', '.', '.', '.' },
                { '6', '.', '.', '1', '9', '5', '.', '.', '.' }, { '.', '9', '8', '.', '.', '.', '.', '6', '.' },
                { '8', '.', '.', '.', '6', '.', '.', '.', '3' }, { '4', '.', '.', '8', '.', '3', '.', '.', '1' },
                { '7', '.', '.', '.', '2', '.', '.', '.', '6' }, { '.', '6', '.', '.', '.', '.', '2', '8', '.' },
                { '.', '.', '.', '4', '1', '9', '.', '.', '5' }, { '.', '.', '.', '.', '8', '.', '.', '7', '9' } };

        ValidSudoku vs = new ValidSudoku();
        System.out.println(vs.isValidSudoku(board));
    }
}