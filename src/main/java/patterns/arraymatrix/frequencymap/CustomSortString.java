package patterns.arraymatrix.frequencymap;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/custom-sort-string/
 * Problem: Reorder str so its characters follow the character ordering given by order.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each character c in order, scan str and append every occurrence of c.
 *  - Then scan str once more and append characters that are not present in order.
 *  - Return the built string.
 * Time: O(n * m), Space: O(n)
 * Why not enough: scans str once per character of order; counting needs a single pass.
 *
 * Method: customSortStringApproach1(String order, String str)
 * Approach 2: Sort with Custom Comparator
 * Algorithm:
 *  - Store the rank of each character in cache[c - 'a'] = index in order.
 *  - Copy str into a Character[] tmpArr.
 *  - Arrays.sort tmpArr comparing cache[a - 'a'] and cache[b - 'a'].
 *  - Append the sorted chars with a StringBuilder and return.
 * Time: O(n log n), Space: O(n)
 *
 * Method: customSortString(String order, String str)
 * Approach 3: Counting
 * Algorithm:
 *  - Count characters of str in cache[26].
 *  - For each char c in order, append it cache[c - 'a'] times and zero that count.
 *  - Append the remaining characters (counts left in cache) for i from 0 to 25.
 *  - Return the built string.
 * Time: O(n + m), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Characters not in order may appear anywhere, so clarify where to put them (the code appends them at the end).
 *  - The cache array only covers lowercase letters; use a map for general characters.
 *  - Stable sort matters in the comparator version if equal-rank characters have to keep relative order.
 */
public class CustomSortString {

    public String customSortStringApproach1(String order, String str) {
        int[] cache = new int[26];
        //Arrays.fill(cache,Integer.MAX_VALUE-1);
        for (int i = 0; i < order.length(); i++) {
            cache[order.charAt(i) - 'a'] = i;
        }
        Character[] tmpArr = new Character[str.length()];

        for (int i = 0; i < str.length(); i++) {
            tmpArr[i] = str.charAt(i);
        }
        Arrays.sort(tmpArr, (a, b) ->
                Integer.compare(cache[a - 'a'], cache[b - 'a'])
        );
        StringBuilder sb = new StringBuilder();
        for (Character i : tmpArr) {
            sb.append(i);
        }
        return sb.toString();
    }

    public String customSortString(String order, String str) {
        int[] cache = new int[26];
        // take target's char counts
        for (char c : str.toCharArray()) {
            cache[c - 'a']++;
        }
        StringBuilder sb = new StringBuilder();
        // greedily populate the order chars as first
        for (char c : order.toCharArray()) {
            if (cache[c - 'a'] == 0) continue;
            int occurence = cache[c - 'a'];
            while (occurence-- > 0) {
                sb.append(c);
            }
            cache[c - 'a'] = 0;
        }
        // then populate the non order chars
        for (int i = 0; i < 26; i++) {
            int occurrence = cache[i];
            while (occurrence-- > 0) {
                sb.append((char) (i + 'a'));
            }
            cache[i] = 0;
        }
        return sb.toString();
    }
}
