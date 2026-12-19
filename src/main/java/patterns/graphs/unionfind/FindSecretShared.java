package patterns.graphs.unionfind;

import java.util.*;

// https://leetcode.com/problems/find-all-people-with-secret/description/
/**
 * https://leetcode.com/problems/find-all-people-with-secret/description/
 * Problem: Find all people who eventually know a secret that is shared at meetings sorted by time.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each time, repeatedly loop through that time's meetings.
 *  - If either person in a meeting knows the secret, mark the other as knowing too.
 *  - Repeat the loop until nothing changes before moving to the next time.
 * Time: O(M * (number of meetings in a time slot)), Space: O(n)
 * Why not enough: quadratic inside a time slot; a graph search (or Union Find with reset) per time slot handles it linearly.
 *
 * Approach 2: Group by time + DFS
 * Algorithm:
 *  - Start with secrets = {0, firstPerson}.
 *  - Group meetings by time in a TreeMap timeMap, each time having an adjacency list of src <-> dst.
 *  - For each time t, create a fresh visit set and run dfs from every src already in secrets.
 *  - dfs adds every person reachable in that time's graph to secrets; return secrets as a list.
 * Time: O(M log M + M), Space: O(M + n)
 *
 * Follow-ups / Watch out:
 *  - People in meetings at the same time share information in both directions and instantly through chains, hence a graph search per time slot.
 *  - Meetings that do not involve a secret holder must not leave people connected (Union Find needs a reset for non-informed ones).
 *  - Person 0 starts with the secret and shares it with firstPerson at time 0.
 *  - Meetings in the input are unsorted - sort/group by time.
 */
public class FindSecretShared {
    public List<Integer> findAllPeople(int n, int[][] meetings, int firstPerson) {
        Set<Integer> secrets = new HashSet<>(), visit;
        secrets.add(0);
        secrets.add(firstPerson);
        Map<Integer, Map<Integer, List<Integer>>> timeMap = new TreeMap<>();

        for (int[] meet : meetings) {
            int src = meet[0], dst = meet[1], t = meet[2];
            timeMap.putIfAbsent(t, new HashMap<>());
            timeMap.get(t).putIfAbsent(src, new ArrayList<>());
            timeMap.get(t).putIfAbsent(dst, new ArrayList<>());
            timeMap.get(t).get(src).add(dst);
            timeMap.get(t).get(dst).add(src);
        }

        for (int t : timeMap.keySet()) {
            //If you don't reset visit, you are essentially saying:
            // "If Person 1 attended a meeting at 5:00 PM, they are banned from doing anything at 10:00 PM."
            visit = new HashSet<>();
            for (int src : timeMap.get(t).keySet()) {
                if (secrets.contains(src)) {
                    dfs(src, timeMap.get(t), secrets, visit);
                }
            }
        }

        return new ArrayList<>(secrets);
    }

    public void dfs(int src, Map<Integer, List<Integer>> adjList, Set<Integer> secrets, Set<Integer> visit) {
        if (!visit.add(src)) return; // duplicate addition returns false

        secrets.add(src);
        for (int nei : adjList.getOrDefault(src, new ArrayList<>())) {
            dfs(nei, adjList, secrets, visit);
        }

    }
}
