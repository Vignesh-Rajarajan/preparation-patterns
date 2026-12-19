package patterns.graphs.unionfind;


import java.util.*;

/**
 * tricky union find
 * <p>
 * <a href="https://youtu.be/FMwpt_aQOGw">...</a>
 * <a href="https://leetcode.com/problems/accounts-merge/">...</a>
 * <p>
 */
/**
 * https://leetcode.com/problems/accounts-merge/
 * Problem: Merge accounts that share at least one common email and return each merged account with sorted emails.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Compare every pair of accounts and check whether they share an email.
 *  - If they do, merge them (repeat until no more merges are possible).
 *  - Sort the emails of each merged account and prepend the name.
 * Time: O(N^2 * K) per round, Space: O(N * K)
 * Why not enough: pairwise comparisons and repeated merge rounds; mapping emails to account ids with Union Find merges in one pass.
 *
 * Approach 2: Union Find on account indices
 * Algorithm:
 *  - Create UnionFind(accounts.size()) and a TreeMap emailsToIdMapper (email -> account index).
 *  - For each account i and each email (from j = 1), if the email was seen call uf.union(emailsToIdMapper.get(email), i), else store it.
 *  - Iterate emails in sorted order and find parentId = uf.find(id) for each.
 *  - Create the result list for a new parentId with the account name, then append the email.
 * Time: O(N * K log(N * K)), Space: O(N * K)
 *
 * Follow-ups / Watch out:
 *  - Same name does not imply same person - merge only via shared emails.
 *  - Different people may share a name; keep them separate in the output.
 *  - Emails in each account must be sorted and de-duplicated; the name goes first.
 *  - Accounts with a single email still appear in the result.
 */
public class AccountsMerge {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {

        UnionFind uf = new UnionFind(accounts.size());
        Map<String, Integer> emailsToIdMapper = new TreeMap<>();

        for (int i = 0; i < accounts.size(); i++) {
            List<String> emails = accounts.get(i);
            // we are starting j=1 because j=0 will contain the name not the email
            for (int j = 1; j < emails.size(); j++) {
                String email = emails.get(j);
                // we have already seen the email, so we need to merge the last
                // seen value with i
                if (emailsToIdMapper.containsKey(email)) {
                    uf.union(emailsToIdMapper.get(email), i);
                } else {
                    emailsToIdMapper.put(email, i);
                }
            }
        }

        Map<Integer, List<String>> result = new HashMap<>();

        for (String email : emailsToIdMapper.keySet()) {
            int id = emailsToIdMapper.get(email);
            // Find the root parent for the set this email belongs to. This parentId
            // represents the merged account.
            int parentId = uf.find(id);

            // If we haven't seen this parentId before, it means this is the first email
            // for this merged account. We need to initialize its list and add the name.
            // The name is retrieved from the account list corresponding to the parentId.
            if (!result.containsKey(parentId)) {
                result.computeIfAbsent(parentId, x -> new ArrayList<>()).add(accounts.get(parentId).get(0));
            }
            // Add the current email to the list of the merged account.
            // Since emailsToIdMapper is a TreeMap, emails are iterated in sorted order,
            // so they will be added to the result list in sorted order.
            result.get(parentId).add(email);
        }

        return new ArrayList<>(result.values());
    }

    static class UnionFind {
        int[] parent;
        int[] rank;

        public UnionFind(int n) {
            this.parent = new int[n];
            this.rank = new int[n];

            for (int i = 0; i < n; i++) {
                this.parent[i] = i;
            }
        }

        public boolean union(int x, int y) {

            int parentX = find(x);
            int parentY = find(y);

            if (parentX == parentY) return false;

            if (rank[parentX] > rank[parentY]) {
                parent[parentY] = parentX;
            } else if (rank[parentY] > rank[parentX]) {
                parent[parentX] = parentY;
            } else {
                parent[parentY] = parentX;
                rank[parentX]++;
            }

            return true;
        }

        public int find(int x) {
            if (parent[x] == x) return x;

            parent[x] = find(parent[x]);
            return parent[x];
        }

        public boolean isSameComponent(int p, int q) {
            return find(p) == find(q);
        }
    }
}