package patterns.strings;

/**
 * https://leetcode.com/problems/shortest-distance-to-a-character
 */
/**
 * https://leetcode.com/problems/shortest-distance-to-a-character
 * Problem: For each index in s, return the distance to the closest occurrence of character c.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each index i, scan left until an occurrence of c is found.
 *  - Scan right until an occurrence of c is found.
 *  - Take the minimum of the two distances.
 *  - Store it in result[i].
 * Time: O(n^2), Space: O(1)
 * Why not enough: each index rescans the string; two passes carry the last seen position.
 *
 * Approach 2: Two Pass Scan
 * Algorithm:
 *  - Create result[] and set lastSeen = Integer.MAX_VALUE.
 *  - Left-to-right: when s.charAt(i) == c set lastSeen = i, then result[i] = |lastSeen - i|.
 *  - Right-to-left: when s.charAt(i) == c set lastSeen = i again.
 *  - Set result[i] = min(result[i], |lastSeen - i|).
 *  - Return result.
 * Time: O(n), Space: O(1) extra
 *
 * Follow-ups / Watch out:
 *  - c is guaranteed to exist in s in the original problem; otherwise handle the missing case.
 *  - Setting lastSeen to Integer.MAX_VALUE makes |lastSeen - i| overflow-prone; prefer a large value like -n or 2n.
 *  - Alternative: one pass collecting positions of c then a pointer sweep.
 */
public class ShortDistanceBetweenChars {

    public int[] shortestToChar(String s, char c) {

        int[] result = new int[s.length()];
        //Before the first C value is reached, there is no index behind it to compute a difference.
        //So letting lastSeen = Integer.MAX_VALUE assures that the computed difference on the first pass before the first C value is reached is higher than what would be computed on the way back.
        int lastSeen = Integer.MAX_VALUE;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c) {
                lastSeen = i;
            }

            result[i] = Math.abs(lastSeen - i);
        }

        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == c) {
                lastSeen = i;
            }
            result[i] = Math.min(result[i], Math.abs(lastSeen - i));
        }

        return result;
    }
}
