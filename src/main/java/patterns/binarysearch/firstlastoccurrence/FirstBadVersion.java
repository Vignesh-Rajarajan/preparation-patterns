package patterns.binarysearch.firstlastoccurrence;

/**
 * https://leetcode.com/problems/first-bad-version/
 */
/**
 * https://leetcode.com/problems/first-bad-version/
 * Problem: Find the first bad version among versions 1..n using the isBadVersion API.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate version from 1 to n.
 *  - Call isBadVersion(version) for each.
 *  - Return the first version for which it returns true.
 * Time: O(n), Space: O(1)
 * Why not enough: it makes up to n API calls; binary search minimizes the calls to O(log n).
 *
 * Approach 2: Binary Search (Lower Bound)
 * Algorithm:
 *  - Set left = 1 and right = n.
 *  - While left < right, compute mid = left + (right - left) / 2.
 *  - If isBadVersion(mid) is true, set right = mid; otherwise left = mid + 1.
 *  - Return left, the first bad version.
 * Time: O(log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Compute mid as left + (right - left) / 2 to avoid int overflow when n is near Integer.MAX_VALUE.
 *  - The first bad version is guaranteed to exist; with n = 1 return 1.
 *  - Minimizing isBadVersion calls is the real objective.
 */
public class FirstBadVersion {

    public int firstBadVersion(int n) {
        if(n==0) return 0;
        int left=1;
        int right=n;

        while(left<right){
            int mid=  left+ (right-left)/2;
            if(isBadVersion(mid)) right=mid;
            else left=mid+1;
        }

        return left;
    }

    private boolean isBadVersion(int mid) {
        return true;
    }
}
