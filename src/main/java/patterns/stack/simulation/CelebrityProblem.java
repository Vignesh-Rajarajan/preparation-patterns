package patterns.stack.simulation;

/**
 * tricky
 */
/**
 * Problem: Find the celebrity (known by all, knows nobody) among n people using knows(a, b).
 *
 * Method: findCelebrityGraph()
 * Approach 1: Brute Force - Graph In-degree / Out-degree (check every pair)
 * Algorithm:
 *  - For every pair (j, i) with j != i, if knows(j, i) do outDegree[j]++ and inDegree[i]++.
 *  - The celebrity has inDegree == n - 1 and outDegree == 0.
 *  - Return that index, else -1.
 * Time: O(n^2), Space: O(n)
 *
 * Method: findCelebrity()
 * Approach 2: Elimination (Two Pass)
 * Algorithm:
 *  - Start with candidate = 0; for i from 1 to n-1, if knows(candidate, i) then candidate = i.
 *  - Verify: for every i != candidate, candidate must not know i and i must know candidate.
 *  - Return candidate if verified, else -1.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - At most one celebrity can exist.
 *  - Verification pass is required: elimination only finds a candidate.
 *  - Calls to knows() are the cost metric; elimination uses at most 3(n - 1).
 *  - n == 1 returns that person.
 */
public class CelebrityProblem {
    /**
     * @param n a party with n people
     * @return the celebrity's label or -1
     */
    public int findCelebrity(int n) {
        int candidate = 0;
        for (int i = 1; i < n; i++) {
            if (knows(candidate, i)) {
                candidate = i;
            }
        }

        for (int i = 0; i < n; i++) {
            if (i != candidate && (knows(candidate, i) || !knows(i, candidate))) {
                return -1;
            }
        }

        return candidate;
    }

    public int findCelebrityGraph(int n) {
        int[] inDegree = new int[n];
        int[] outDegree = new int[n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j == i) continue;

                if (knows(j, i)) {
                    outDegree[j]++;
                    inDegree[i]++;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            if (inDegree[i] == n - 1 && outDegree[i] == 0)
                return i;
        }

        return -1;
    }

    public boolean knows(int candidate, int i) {
        return false;
    }
}