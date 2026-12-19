package patterns.graphs;

//https://leetcode.com/problems/find-the-town-judge/
/**
 * Problem: Find the town judge: trusts nobody and is trusted by all other N-1 people (-1 if none).
 * Link: https://leetcode.com/problems/find-the-town-judge/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each person i from 1 to N, scan the whole trust list to check that i never appears as a truster.
 *  - Count how many pairs have i as the trusted person.
 *  - If the count equals N-1, return i.
 * Time: O(N * T), Space: O(1)
 * Why not enough: rescanning the trust list per person is wasteful; one pass with degree counts is enough.
 *
 * Approach 2: In-degree / Out-degree counting
 * Algorithm:
 *  - Return 1 if trust is empty and N == 1.
 *  - For each pair val in trust, increment outEdge[val[0]] and inEdge[val[1]].
 *  - Iterate i from 1 to N and check outEdge[i] == 0 and inEdge[i] == N-1.
 *  - Return the first such i, otherwise -1.
 * Time: O(N + T), Space: O(N)
 *
 * Follow-ups / Watch out:
 *  - Directed graph: the judge has out-degree 0 and in-degree N-1; one net counter (in minus out) per person also works.
 *  - N == 1 with empty trust returns 1.
 *  - Duplicate trust pairs are not allowed by the problem; if they were, in-degree counting would break.
 *  - Judge is unique if it exists, so return on the first match.
 */
public class FindJudge {
    public int findJudge(int N, int[][] trust) {
        if(trust.length==0 && N==1) return 1;
        int[] inEdge= new int[N+1];
        int[] outEdge= new int[N+1];

        for(int[] val: trust){
            outEdge[val[0]]++;
            inEdge[val[1]]++;
        }

        for(int i=1;i<=N;i++){
            if(outEdge[i]==0 && inEdge[i]==N-1) return i;
        }

        return -1;
    }
}
