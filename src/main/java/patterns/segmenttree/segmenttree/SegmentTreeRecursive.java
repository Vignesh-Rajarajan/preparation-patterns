package patterns.segmenttree.segmenttree;

/**
 * Problem: Support point updates and range maximum queries on an array.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Keep the plain array data.
 *  - update(index, val): set data[index] = val.
 *  - query(l, r): loop k from l to r tracking the max.
 *  - Return the max.
 * Time: O(1) update, O(n) query, Space: O(1) extra
 * Why not enough: O(n) per query is too slow for many queries; the tree gives O(log n).
 *
 * Approach 2: Recursive Segment Tree
 * Algorithm:
 *  - build(): at a leaf (start == end) store data[start]; else recurse on leftNode = 2*node+1 and rightNode = 2*node+2 with mid.
 *  - Set tree[node] = Math.max(tree[leftNode], tree[rightNode]).
 *  - update(): descend to the leaf by comparing index with mid, set val, then recompute max on the way back.
 *  - query(l, r): return Integer.MIN_VALUE on no overlap and tree[node] on total overlap.
 *  - On partial overlap, return Math.max of leftMax and rightMax from both children.
 * Time: O(n) build, O(log n) update/query, Space: O(4n)
 *
 * Follow-ups / Watch out:
 *  - Pitfall: array size 4n is required for a recursive tree built on arbitrary n.
 *  - No-overlap must return the identity (Integer.MIN_VALUE for max), not 0.
 *  - Follow-up: range updates need lazy propagation; also compare against sparse table for static range max (O(1) query, no updates).
 *  - Edge: l > r or out-of-range indices should be rejected.
 */
public class SegmentTreeRecursive {
    private int[] tree;
    private int n;

    // Constructor to initialize and build the tree
    public SegmentTreeRecursive(int[] data) {
        if (data != null && data.length > 0) {
            this.n = data.length;
            this.tree = new int[4 * n];
            build(data, 0, 0, n - 1);
        }
    }

    // Helper method to recursively build the tree
    private void build(int[] data, int node, int start, int end) {
        if (start == end) {
            tree[node] = data[start];
            return;
        }
        int mid = start + (end - start) / 2;
        int leftNode = 2 * node + 1;
        int rightNode = 2 * node + 2;

        build(data, leftNode, start, mid);
        build(data, rightNode, mid + 1, end);
        tree[node] = Math.max(tree[leftNode], tree[rightNode]);
    }

    // Public method to update a value at a specific index
    public void update(int index, int val) {
        if (index >= 0 && index < n) {
            update(0, 0, n - 1, index, val);
        }
    }

    // Helper method to recursively execute point updates
    private void update(int node, int start, int end, int index, int val) {
        if (start == end) {
            tree[node] = val;
            return;
        }
        int mid = start + (end - start) / 2;
        int leftNode = 2 * node + 1;
        int rightNode = 2 * node + 2;

        if (index <= mid) {
            update(leftNode, start, mid, index, val);
        } else {
            update(rightNode, mid + 1, end, index, val);
        }
        tree[node] = Math.max(tree[leftNode], tree[rightNode]);
    }

    // Public method to query the maximum in range [l, r]
    public int query(int l, int r) {
        if (l < 0 || r >= n || l > r) {
            return Integer.MIN_VALUE;
        }
        return query(0, 0, n - 1, l, r);
    }

    // Helper method to recursively evaluate overlap scenarios
    private int query(int node, int start, int end, int l, int r) {
        // Scenario 1: No overlap
        if (r < start || end < l) {
            return Integer.MIN_VALUE;
        }
        // Scenario 2: Total overlap
        if (l <= start && end <= r) {
            return tree[node];
        }
        // Scenario 3: Partial overlap
        int mid = start + (end - start) / 2;
        int leftMax = query(2 * node + 1, start, mid, l, r);
        int rightMax = query(2 * node + 2, mid + 1, end, l, r);

        return Math.max(leftMax, rightMax);
    }
}
