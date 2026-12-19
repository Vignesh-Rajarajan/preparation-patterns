package patterns.backtracking.gridsearch;

import java.util.LinkedList;
import java.util.Queue;

/**
 * https://www.techiedelight.com/lee-algorithm-shortest-path-in-a-maze/
 */
/**
 * https://www.techiedelight.com/lee-algorithm-shortest-path-in-a-maze/
 * Problem: Find the shortest path length from a source cell to a destination cell in a binary maze (Lee algorithm).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - DFS (or recursion) trying all 4 directions from the source and recording the length of every path that reaches the destination.
 *  - Mark cells visited while on the current path and unmark when backtracking.
 *  - Return the minimum length over all explored paths.
 * Time: O(4^(M * N)), Space: O(M * N)
 * Why not enough: it explores every simple path; BFS finds the shortest path in the first level where the destination appears, in O(M * N).
 *
 * Approach 2: BFS
 * Algorithm:
 *  - Push the source MazeNode(srcX, srcY, 0) into a queue.
 *  - Process the queue level by level; if a node equals (destX, destY), print the current level count result and stop.
 *  - For each of the 4 directions (row[k], col[k]), if isValid, mark the current cell as visited (0) and enqueue a node with dist + 1.
 *  - Increment result after each level; if the queue empties, the destination is unreachable.
 * Time: O(M * N), Space: O(M * N)
 *
 * Follow-ups / Watch out:
 *  - Source or destination blocked (value 0), or source == destination (answer 0).
 *  - Unreachable destination: the loop ends and a message is printed; note the 'result' counter then holds the number of levels, not infinity.
 *  - Weighted cells need Dijkstra, and diagonal moves change the direction arrays.
 *  - Marking a cell visited when it is dequeued (as here) can enqueue duplicates; marking on enqueue is safer.
 */
public class SearchAMaze {

    private static final int M = 10;
    private static final int N = 10;

    private static final int row[] = {-1, 0, 0, 1};
    private static final int col[] = {0, -1, 1, 0};

    private static boolean isValid(int mat[][], int row, int col) {
        return (row >= 0) && (row < M) && (col >= 0) && (col < N) && mat[row][col] == 1;
    }

    private static void BFS(int mat[][], int srcX, int srcY, int destX, int destY) {

        Queue<MazeNode> q = new LinkedList<>();

        q.add(new MazeNode(srcX, srcY, 0));

        int result = 0;
        while (!q.isEmpty()) {

            int size = q.size();
            for (int i = 0; i < size; i++) {

                MazeNode node = q.poll();

                srcX = node.x;
                srcY = node.y;
                int dist = node.dist;

                if (srcX == destX && srcY == destY) {
                    System.out.print("The shortest path from source to destination " + "has length " + result);
                    return;
                }

                for (int k = 0; k < 4; k++) {
                    if (isValid(mat, srcX + row[k], srcY + col[k])) {
                        mat[srcX][srcY] = 0;
                        MazeNode e = new MazeNode(srcX + row[k], srcY + col[k], dist + 1);
                        q.add(e);
                        System.out.println("Adding to the queue :" + e);
                    }
                }
            }
            result++;
        }

        if (result != Integer.MAX_VALUE) {
            System.out.print("The shortest path from source to destination " + "has length " + result);
        } else {
            System.out.print("Destination can't be reached from source");
        }
    }

    public static void main(String[] args) {
        int[][] mat = {{1, 1, 1, 1, 1, 0, 0, 1, 1, 1}, {0, 1, 1, 1, 1, 1, 0, 1, 0, 1},
                {0, 0, 1, 0, 1, 1, 1, 0, 0, 1}, {1, 0, 1, 1, 1, 0, 1, 1, 0, 1}, {0, 0, 0, 1, 0, 0, 0, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 0, 1, 1, 1}, {0, 0, 0, 0, 1, 0, 0, 1, 0, 1}, {0, 1, 1, 1, 1, 1, 1, 1, 0, 0},
                {1, 1, 1, 1, 1, 0, 0, 1, 1, 1}, {0, 0, 1, 0, 0, 1, 1, 0, 0, 1}};

        BFS(mat, 8, 0, 0, 9);
    }

    static class MazeNode {
        int x, y, dist;

        MazeNode(int x, int y, int dist) {
            this.x = x;
            this.y = y;
            this.dist = dist;
        }

        public String toString() {
            return "(" + x + "," + y + ") -> " + dist;
        }
    }
}

