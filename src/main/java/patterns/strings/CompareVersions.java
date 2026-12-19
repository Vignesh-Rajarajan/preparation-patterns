package patterns.strings;

/**
 * https://leetcode.com/problems/compare-version-numbers/
 */
/**
 * https://leetcode.com/problems/compare-version-numbers/
 * Problem: Compare two dotted version strings and return 1, -1 or 0.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Split both versions on '.' into level arrays.
 *  - Pad the shorter array logically with zeros up to the longer length.
 *  - Compare level by level numerically from left to right.
 *  - Return 1 or -1 at the first difference, else 0.
 * Time: O(n), Space: O(n)
 * Why not enough: already linear; the only gain is avoiding the split arrays by parsing in place with two index pointers.
 *
 * Approach 2: Split and Compare
 * Algorithm:
 *  - Split version1 and version2 on "." into levels1 and levels2.
 *  - Let length = max(levels1.length, levels2.length) and loop i from 0 to length-1.
 *  - Parse each level into v1 / v2, using 0 when a version has no level at index i.
 *  - If v1.compareTo(v2) != 0, return that comparison result immediately.
 *  - If all levels are equal, return 0.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Levels may have leading zeros ("01" == "1") and a version like "1.0" equals "1" - trailing zero levels must be ignored.
 *  - Parse each level as int; very large levels can overflow, so confirm limits or use long/BigInteger.
 *  - Follow-up: avoid split() by walking both strings with two pointers and parsing digits on the fly for O(1) space.
 */
public class CompareVersions {

    public static void main(String[] args) {
        String str1 = "1.3.4";
        String str2 = "1.3.1.7";
        System.out.println(compareVersion(str1, str2));
    }

    public static int compareVersion(String version1, String version2) {
        String[] levels1 = version1.split("\\.");
        String[] levels2 = version2.split("\\.");

        int length = Math.max(levels1.length, levels2.length);
        for (int i = 0; i < length; i++) {
            Integer v1 = i < levels1.length ? Integer.parseInt(levels1[i]) : 0;
            Integer v2 = i < levels2.length ? Integer.parseInt(levels2[i]) : 0;
            int compare = v1.compareTo(v2);
            if (compare != 0) {
                return compare;
            }
        }

        return 0;
    }

}
