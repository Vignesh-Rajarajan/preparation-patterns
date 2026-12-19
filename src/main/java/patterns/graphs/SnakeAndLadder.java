package patterns.graphs;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

/**
 * tricky bfs
 * https://leetcode.com/problems/snakes-and-ladders/
 */
/**
 * Problem: Find the minimum dice rolls to reach square n*n on a boustrophedon snakes-and-ladders board (or -1).
 * Link: https://leetcode.com/problems/snakes-and-ladders/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recursively roll 1 to 6 from square 1.
 *  - Follow a snake or ladder when landing on one.
 *  - Return the minimum number of rolls that reaches n * n.
 * Time: O(6^moves), Space: O(moves)
 * Why not enough: cycles through snakes cause infinite recursion; a visited set with BFS fixes it.
 *
 * Approach 2: BFS over square numbers
 * Algorithm:
 *  - Queue {1, 0} (position, moves) and keep a visit set.
 *  - Poll and try each dice roll i from 1 to 6: nextPos = pos + i.
 *  - Use toBoardPos(nextPos, n) to get the (row, col) cell; if board[row][col] != -1, jump to nextPos = board[row][col].
 *  - If nextPos == n * n, return moves + 1.
 *  - If unvisited, mark it and offer {nextPos, moves + 1}; return -1 if never reached.
 * Time: O(n^2), Space: O(n^2)
 *
 * Follow-ups / Watch out:
 *  - The board is boustrophedon, so convert square number to (row, col) with care at row direction flips.
 *  - A snake or ladder is taken only once per roll (no chaining).
 *  - The last square can have a snake; the target is reached only when you land on n * n.
 *  - Unreachable (blocked by snakes) returns -1.
 */
public class SnakeAndLadder {

    public int snakesAndLadders(int[][] board) {
        int n = board.length;
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{1, 0});
        Set<Integer> visit = new HashSet<>();

        while (!queue.isEmpty()) {
            int[] tmp = queue.poll();
            int pos = tmp[0];
            int moves = tmp[1];
            for (int i = 1; i <= 6; i++) {
                int nextPos = pos + i;
                int[] boardPos = toBoardPos(nextPos, n);
                int row = boardPos[0];
                int col = boardPos[1];
                if (board[row][col] != -1) {
                    nextPos = board[row][col];
                }

                if (nextPos == n * n) {
                    return moves + 1;
                }

                if (visit.contains(nextPos)) {
                    continue;
                }

                visit.add(nextPos);
                queue.offer(new int[]{nextPos, moves + 1});

            }
        }

        return -1;
    }

    /**
     * Let nextPos=1
     * 1/6=0
     * 6-0-1=5 <-- this is the row we are at
     * This will work for 1,2,3,4,5 but not for 6
     * 6/6=1
     * 6-1-1=4, but we are still at row 5
     * So the way to tackle this is by using this:
     * int oldRow=(next_step-1)/n;
     * row=n-1-oldRow;
     * This will make 1,2,3,4,5,6 all in the same row.
     * column is easy all u have to do is int oldCol=(next_step-1)%n;
     * 2. For flipping direction  (i.e snake goes upward in zig-zag fashion )all we are going to dow is we have found oldRow in the previous step.
     * so for every odd oldRow we flip the direction and for every even oldRow we maintain our normal direction.
     * <p>
     * if(x%2==1) col =n-1-oldCol;
     */
    public int[] toBoardPos(int nextPos, int n) {
        int row = (nextPos - 1) / n;
        int col = (nextPos - 1) % n;
        if (row % 2 == 1) {
            col = n - 1 - col;
        }
        row = n - 1 - row;

        return new int[]{row, col};
    }
}