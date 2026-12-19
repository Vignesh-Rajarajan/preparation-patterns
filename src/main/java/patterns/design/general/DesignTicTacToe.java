package patterns.design.general;
/*
Design a Tic-tac-toe game that is played between two players on a n x n grid.

You may assume the following rules:

A move is guaranteed to be valid and is placed on an empty block.
Once a winning condition is reached, no more moves is allowed.
A player who succeeds in placing n of their marks in a horizontal, vertical, or diagonal row wins the game.

Given n = 3, assume that player 1 is "X" and player 2 is "O" in the board.

TicTacToe toe = new TicTacToe(3)

toe.move(0, 0, 1); -> Returns 0 (no one wins)
|X| | |
| | | |    // Player 1 makes a move at (0, 0).
| | | |

toe.move(0, 2, 2); -> Returns 0 (no one wins)
|X| |O|
| | | |    // Player 2 makes a move at (0, 2).
| | | |

toe.move(2, 2, 1); -> Returns 0 (no one wins)
|X| |O|
| | | |    // Player 1 makes a move at (2, 2).
| | |X|

toe.move(1, 1, 2); -> Returns 0 (no one wins)
|X| |O|
| |O| |    // Player 2 makes a move at (1, 1).
| | |X|

toe.move(2, 0, 1); -> Returns 0 (no one wins)
|X| |O|
| |O| |    // Player 1 makes a move at (2, 0).
|X| |X|

toe.move(1, 0, 2); -> Returns 0 (no one wins)
|X| |O|
|O|O| |    // Player 2 makes a move at (1, 0).
|X| |X|

toe.move(2, 1, 1); -> Returns 1 (player 1 wins)
|X| |O|
|O|O| |    // Player 1 makes a move at (2, 1).
|X|X|X|
 */
/**
 * Problem: Design an n x n Tic-Tac-Toe game and report the winner after each move.
 *
 * Approach 1: Brute Force - Scan the Whole Board (not implemented here)
 * Algorithm:
 *  - Keep an n x n grid filled with the player id.
 *  - After each move, place the mark at (row, col).
 *  - Scan row, column and both diagonals (when applicable) to check whether all n cells equal the player.
 *  - Return the player on a win, else 0.
 * Time: O(n) per move, Space: O(n^2)
 * Why not enough: the O(n) line scan per move and O(n^2) board are avoidable with counters.
 *
 * Approach 2: Row/Column/Diagonal Counters
 * Algorithm:
 *  - Keep int arrays rows[n], cols[n] and counters diagonal and antiDiagonal.
 *  - In move(row, col, player), set toAdd = +1 for player 1 and -1 for player 2.
 *  - Add toAdd to rows[row] and cols[col]; also to diagonal if row == col and to antiDiagonal if row + col == n - 1.
 *  - If the absolute value of any of these four counters equals n, return player (that player owns the whole line).
 *  - Otherwise return 0 (no winner yet).
 * Time: O(1) per move, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Moves are guaranteed valid; if not, you must reject occupied cells and moves after the game ended.
 *  - Anti-diagonal test is row + col == n - 1; on odd n the centre cell belongs to both diagonals.
 *  - Using +1/-1 per player works only for two players; for more players use a count per player per line.
 *  - A draw detection needs a total move counter == n * n.
 */
public class DesignTicTacToe {
    private int[] rows;
    private int[] cols;
    private int diagonal;
    private int antiDiagonal;

    /** Initialize your data structure here. */
    public DesignTicTacToe(int n) {
        rows = new int[n];
        cols = new int[n];
    }

    /** Player {player} makes a move at ({row}, {col}).
    @param row The row of the board.
    @param col The column of the board.
    @param player The player, can be either 1 or 2.
    @return The current winning condition, can be either:
            0: No one wins.
            1: Player 1 wins.
            2: Player 2 wins. */
    public int move(int row, int col, int player) {
        int toAdd = player == 1 ? 1 : -1;
        // if A player makes a move on 0,0 we are going to increment index position of row and col at 0,0
        // if B player makes a move on 0,2  we are going to decrement index position at row and col at 0,2
        // after that the count of row at 0 will be 0(balanced moves) like wise if a row or col has value n only
        // a player can be adjudged a winner
        rows[row] += toAdd;
        cols[col] += toAdd;
        if (row == col) {
            diagonal += toAdd;
        }

        if (col + row == cols.length - 1) {
            antiDiagonal += toAdd;
        }

        int size = rows.length;
        if (Math.abs(rows[row]) == size ||
            Math.abs(cols[col]) == size ||
            Math.abs(diagonal) == size  ||
            Math.abs(antiDiagonal) == size) {
            return player;
        }

        return 0;
    }

    public static void main(String[] args) {
        DesignTicTacToe toe=new DesignTicTacToe(3);
        toe.move(0, 0, 1);
        toe.move(0, 2, 2);
        toe.move(2, 2, 1);
        toe.move(1, 1, 2);
        toe.move(2, 0, 1);
        toe.move(1, 0, 2);
        toe.move(2, 1, 1);
    }
}