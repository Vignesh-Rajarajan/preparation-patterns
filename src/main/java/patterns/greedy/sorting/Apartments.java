package patterns.greedy.sorting;

import java.util.Arrays;

/**
 * Problem: Match applicants to apartments so each size is within diff of the applicant's desired size; maximize matches.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try every assignment of applicants to apartments (each apartment used at most once).
 *  - Count assignments with |size - desired| <= diff.
 *  - Return the maximum number of matches.
 * Time: O(m! / (m - n)!), Space: O(n)
 * Why not enough: factorial; sorted two-pointer greedy is linear after sorting.
 *
 * Approach 2: Sort + Two Pointers Greedy
 * Algorithm:
 *  - Sort apartments and memberReq.
 *  - For applicant i, advance j while apartments[j] < memberReq[i] - diff (too small).
 *  - If |apartments[j] - memberReq[i]| <= diff, increment ans and move both i and j.
 *  - Otherwise the apartment is too large, so move on to the next applicant.
 * Time: O(n log n + m log m), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Why match the smallest unmatched on both sides? If the smallest apartment is too small for the smallest applicant it can serve no one else.
 *  - Inclusive bound <= diff; do not move both pointers on a mismatch.
 *  - Edge cases: diff = 0, no matches, duplicate sizes, empty arrays.
 *  - Large sizes (up to 1e9): the subtraction memberReq - diff may need long.
 */
public class Apartments {

    public static int search(int[] memberReq, int[] apartments, int diff) {
        Arrays.sort(apartments);
        Arrays.sort(memberReq);
        int i = 0;
        int j = 0;
        int ans = 0;
        for (; i < memberReq.length; i++) {
            // if the curr space is less, then try finding a suitable apartment for applicant i
            while (j < apartments.length && apartments[j] < memberReq[i] - diff) {
                j++;
            }
            if (Math.abs(apartments[j] - memberReq[i]) <= diff) {
                ans++;
                i++;
                j++;
            } else {
                // if it's large then move to next applicant
                i++;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        search(new int[]{60,45,80,60},new int[]{30,60,75}, 5);
    }
}
