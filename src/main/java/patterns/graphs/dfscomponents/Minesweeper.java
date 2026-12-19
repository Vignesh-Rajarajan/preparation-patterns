package patterns.graphs.dfscomponents;


import java.util.ArrayDeque;
import java.util.Deque;

//https://leetcode.com/problems/minesweeper/
/**
 * https://leetcode.com/problems/minesweeper/
 * Problem: Apply a click on a Minesweeper board and return the updated board.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Reveal the clicked cell, and compute its adjacent mine count.
 *  - If count is zero, mark B and scan the whole board repeatedly for unrevealed E cells adjacent to a revealed B.
 *  - Reveal them and repeat until a full scan makes no change.
 * Time: O((m*n)^2), Space: O(1)
 * Why not enough: repeated full-board scans are wasteful; BFS/DFS only expands from newly revealed blank cells.
 *
 * Approach 2: BFS
 * Algorithm:
 *  - If the clicked cell is a mine 'M', change it to 'X' and return.
 *  - Otherwise offer click to the queue and mark visited.
 *  - Poll a cell and compute minesCount with countMines() over its 8 neighbours.
 *  - If minesCount > 0 write the digit; else write 'B' and enqueue unvisited 'E' neighbours.
 * Time: O(m*n), Space: O(m*n)
 *
 * Follow-ups / Watch out:
 *  - The click on a mine ends the game: mark it 'X' and do not reveal anything else.
 *  - Reveal uses 8 neighbours, not 4.
 *  - Only 'E' cells are expanded; already revealed cells must be skipped to avoid infinite loops.
 *  - Mark visited when enqueuing (not when polling), otherwise cells are enqueued multiple times.
 *  - Clicking an already revealed cell is not expected by the problem.
 */
public class Minesweeper {
    public char[][] updateBoard(char[][] board, int[] click) {
        if (board[click[0]][click[1]] == 'M') {
            board[click[0]][click[1]] = 'X';
            return board;
        }
        int r = click[0], c = click[1];
        Deque<int[]> queue = new ArrayDeque<>();
        queue.offer(click);
        int m = board.length, n = board[0].length;
        boolean[][] visited = new boolean[m][n];
        visited[r][c] = true;
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int currR = cell[0], currC = cell[1];

            int minesCount = countMines(board, currR, currC);
            if (minesCount > 0) {
                board[currR][currC] = (char) (minesCount + '0');
            } else {
                board[currR][currC] = 'B';
                for (int i = -1; i <= 1; i++) {
                    for (int j = -1; j <= 1; j++) {
                        if (i == 0 && j == 0) {
                            continue;
                        }

                        int nr = currR + i;
                        int nc = currC + j;

                        // Check bounds and if it is an unvisited Empty square
                        if (nr >= 0 && nr < m && nc >= 0 && nc < n && !visited[nr][nc] && board[nr][nc] == 'E') {
                            queue.offer(new int[]{nr, nc});
                            visited[nr][nc] = true; // Mark visited immediately when adding to queue
                        }

                    }
                }
            }

        }

        return board;
    }

    private int countMines(char[][] board, int curRow, int curCol) {
        int result = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0)
                    continue;
                int nr = curRow + i;
                int nc = curCol + j;
                if (nr >= 0 && nr < board.length && nc >= 0 && nc < board[0].length) {
                    if (board[nr][nc] == 'M') {
                        result++;
                    }
                }

            }
        }

        return result;
    }
}
