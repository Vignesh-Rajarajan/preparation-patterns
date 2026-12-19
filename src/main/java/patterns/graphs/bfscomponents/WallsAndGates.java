package patterns.graphs.bfscomponents;

import java.util.Deque;
import java.util.LinkedList;

//https://neetcode.io/solutions/walls-and-gates
/**
 * https://neetcode.io/solutions/walls-and-gates
 * Problem: Fill each empty room (INF) with the distance to its nearest gate (0), leaving walls untouched.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each empty room (INF), run a BFS to the nearest gate.
 *  - Walls block the search.
 *  - Store the distance, or leave INF if no gate is reachable.
 * Time: O((m * n)^2), Space: O(m * n)
 * Why not enough: one BFS per room; a BFS from all gates at once does it in O(m * n)
 *
 * Approach 2: Multi-source BFS
 * Algorithm:
 *  - Offer every cell equal to GATE into the deque q.
 *  - Process q level by level, incrementing d at the start of each level.
 *  - For each polled p, check 4 neighbors using dirX and dirY.
 *  - If the neighbor is in bounds and rooms[x][y] == INF, set rooms[x][y] = d and offer it.
 * Time: O(m * n), Space: O(m * n)
 *
 * Follow-ups / Watch out:
 *  - Rooms with no reachable gate remain INF.
 *  - Seeding all gates together guarantees the first visit is the shortest.
 *  - Gates act as sources only; walls are never entered.
 *  - Mark/update at enqueue time so a room is not enqueued twice.
 */
public class WallsAndGates {
    public void wallsAndGates(int[][] rooms) {
        int m = rooms.length;
        int n = rooms[0].length;
        Deque<int[]> q = new LinkedList<>();
        final int GATE = 0;
        final int INF = Integer.MAX_VALUE;

        int[] dirX = {-1, 0, 1, 0};
        int[] dirY = {0, 1, 0, -1};

        // Enqueue all gates
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (rooms[i][j] == GATE) {
                    q.offer(new int[]{i, j});
                }
            }
        }

        int d = 0;
        while (!q.isEmpty()) {
            ++d;
            int size = q.size();
            for (int i = 0; i < size; ++i) {
                int[] p = q.poll();
                for (int j = 0; j < 4; ++j) {
                    int x = p[0] + dirX[j];
                    int y = p[1] + dirY[j];
                    if (x >= 0 && x < m && y >= 0 && y < n && rooms[x][y] == INF) {
                        rooms[x][y] = d;
                        q.offer(new int[]{x, y});
                    }
                }
            }
        }
    }
}
