package patterns.strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * tricky- string hash
 */
/**
 * tricky- string hash
 * Problem: Group strings that are isomorphic to each other (same character-pattern).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Compare every string with every other string using an isomorphism check.
 *  - Put strings into an existing group if isomorphic to the group's first member.
 *  - Otherwise start a new group.
 *  - Return all groups.
 * Time: O(n^2 * L), Space: O(n * L)
 * Why not enough: pairwise comparison is quadratic in the number of strings; hashing each pattern groups them in one pass.
 *
 * Approach 2: Hash Map of Pattern Hash
 * Algorithm:
 *  - For each string, build hash(string): assign each new character the next number (count++) in a map.
 *  - Append the mapped number of every character to a StringBuilder (apple -> 12234).
 *  - Use the hash as a key in hashToList and add the string to its list.
 *  - Return hashToList.values() as the groups.
 * Time: O(n * L), Space: O(n * L)
 *
 * Follow-ups / Watch out:
 *  - The numeric hash "12234" is ambiguous for multi-digit indices (1,12 vs 11,2) - use a delimiter such as commas.
 *  - Strings of different lengths can never be isomorphic, so they fall in different buckets automatically.
 *  - Clarify whether the mapping must be one-to-one (it is for isomorphism) and the character set.
 */
public class GroupIsomorphicString {
    public Collection<List<String>> groupIsomorphicStrings(List<String> strings) {
        if (strings == null || strings.isEmpty()) {
            return Collections.emptyList();
        }

        Map<String, List<String>> hashToList = new HashMap<>();

        for (String string : strings) {
            String hash = hash(string);
            hashToList.putIfAbsent(hash, new ArrayList<>());
            hashToList.get(hash).add(string);
        }
        return hashToList.values();
    }

    // this method returns a hash value for every string passed in
    // apple = 12234
    // apply = 12234
    // dog = 123
    // cog = 123
    // romi = 1234
    private String hash(String s) {
        if (s.isEmpty()) {
            return "";
        }
        int count = 1;
        StringBuilder hash = new StringBuilder();

        Map<Character, Integer> map = new HashMap<>();

        for (char c : s.toCharArray()) {
            map.putIfAbsent(c, count++);
            hash.append(map.get(c));
        }
        return hash.toString();
    }

    public static void main(String[] args) {
        Collection<List<String>> result = new GroupIsomorphicString()
                .groupIsomorphicStrings(Arrays.asList("apple", "apply", "dog", "cog", "romi"));
        result.stream().forEach(System.out::println);
    }
}
