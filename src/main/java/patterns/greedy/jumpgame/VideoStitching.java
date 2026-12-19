package patterns.greedy.jumpgame;

/**
 * https://leetcode.com/problems/video-stitching/
 *
 * Observation 1: We will always pick a clip with the maximum coverage if they have same starting points.
 *
 * eg: [0,3],[0,7],[0,5] -> We pick [0,7] , there is no point of picking others as the problem states that we need to minimize the number of clips picked,
 * and this can only be done if we maximize the gap between start and end point of each clip.
 *
 * Observation 2: Once we start picking the clips from the minimum starting point,
 * we only increase the count if we find a starting point greater than previously selected clip's end,
 * from then on we keep maximizing the reachable end without increasing count.
 */
/**
 * https://leetcode.com/problems/video-stitching/
 * Problem: Find the minimum number of clips needed to cover [0, time], or -1 if impossible.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try every subset of clips.
 *  - Check whether the union covers [0, time].
 *  - Return the smallest covering subset or -1.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: exponential; farthest-end-per-start greedy is linear.
 *
 * Approach 2: Greedy Jump Game
 * Algorithm:
 *  - Build clippings[start] = farthest end among clips with that start (ignore start > time).
 *  - Sweep i from 0 to time; break if i > maxJumIndex (gap).
 *  - Update maxJumIndex = max(maxJumIndex, clippings[i]).
 *  - When i >= currJumpIndex, pick a clip: steps++ and currJumpIndex = maxJumIndex.
 *  - Return steps once maxJumIndex >= time, else -1.
 * Time: O(n + time), Space: O(time)
 *
 * Follow-ups / Watch out:
 *  - Why take the clip with the farthest end among those starting before the current end? It dominates every other candidate.
 *  - Clips starting after the current coverage end mean a gap, so the answer is -1.
 *  - Edge cases: time = 0 (answer is 0 in this formulation, check), clips beyond time, duplicates.
 *  - Sorting clips by start is an alternative greedy.
 */
public class VideoStitching {
    public int videoStitching(int[][] clips, int time) {

        int[] clippings = new int[time + 1];

        for (int[] clip : clips) {
            if (clip[0] > time) continue;

            clippings[clip[0]] = Math.max(clippings[clip[0]], clip[1]);
        }

        int currJumpIndex = 0;
        int maxJumIndex = 0;
        int steps = 0;

        for (int i = 0; i <= time; i++) {

            if (i > maxJumIndex) break;

            maxJumIndex = Math.max(maxJumIndex, clippings[i]);

            if (i >= currJumpIndex) {

                steps++;

                currJumpIndex = maxJumIndex;
                if (maxJumIndex >= time) return steps;
            }
        }

        return maxJumIndex >= time ? steps : -1;
    }
}
