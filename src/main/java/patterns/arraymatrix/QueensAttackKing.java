package patterns.arraymatrix;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//https://leetcode.com/problems/queens-that-can-attack-the-king/

/**
 * On an 8x8 chessboard, there can be multiple Black Queens and one White King.
 * <p>
 * Given an array of integer coordinates queens that represents the positions of the Black Queens,
 * and a pair of coordinates king that represent the position of the White King,
 * return the coordinates of all the queens (in any order) that can attack the King.
 */
/**
 * https://leetcode.com/problems/queens-that-can-attack-the-king/
 * Problem: On an 8x8 board, return all black queens that can attack the white king.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each queen, check if it shares a row, column or diagonal with the king.
 *  - If so, scan all other queens to see whether one lies between it and the king.
 *  - Add the queen to result only if nothing blocks it.
 * Time: O(q^2), Space: O(1)
 * Why not enough: quadratic in queens; walking out from the king stops at the first queen per direction.
 *
 * Approach 2: Walk Outwards from King in 8 Directions
 * Algorithm:
 *  - Mark every queen position in the boolean[8][8] visited.
 *  - For each direction in dirs, start at king + dir and step by (xDir, yDir) while inside the board.
 *  - Stop at the first cell where visited[newX][newY] is true and add that [newX, newY] to result.
 *  - Directions where no queen is met add nothing; return result.
 * Time: O(1) (fixed 8x8 board), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Result order is not important, but there can be at most 8 answers.
 *  - Pitfall: stop at the first queen in a direction, because queens behind it are blocked.
 *  - If the board is larger than 8x8, replace the hard-coded 8 by a parameter.
 */
class QueensAttackKing {
    public List<List<Integer>> queensAttacktheKing(int[][] queens, int[] king) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[][] visited = new boolean[8][8];
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {-1, -1}, {1, 1}, {1, -1}, {-1, 1}};
        // first marking all queen positions
        for (int[] qu : queens) {
            visited[qu[0]][qu[1]] = true;
        }

        for (int[] dir : dirs) {
            List<Integer> temp = findQueensPositions(king, dir[0], dir[1], visited);
            if (temp != null) result.add(temp);
        }

        return result;

    }

    public List<Integer> findQueensPositions(int[] king, int xDir, int yDir, boolean[][] visited) {
        int newX = xDir + king[0];
        int newY = yDir + king[1];
        // going to walk along x,y only not 8 directions at same time
        while (newX < 8 && newY < 8 && newX >= 0 && newY >= 0) {
            if (visited[newX][newY]) {
                return Arrays.asList(newX, newY); // returns when first queen is met in row or column
            }

            newX += xDir;
            newY += yDir;

        }

        return null;
    }

    public static void main(String[] args) {
        int[][] queens = {{0, 1}, {1, 0}, {4, 0}, {0, 4}, {3, 3}, {2, 4}};
        int[] king = {0, 0};
        new QueensAttackKing().queensAttacktheKing(queens, king);
    }
}