package patterns.design.tries;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Problem: Design a search autocomplete system returning the top 3 hot sentences for each typed prefix.
 *
 * Approach 1: Brute Force - HashMap + Stream Filter/Sort
 * Algorithm:
 *  - Constructor stores every sentence with its count in the cache map.
 *  - input(c): if c == '#', increment cache[input] (default 0), reset input and return an empty list.
 *  - Otherwise append c to input and stream cache entries, keeping those whose key startsWith(input).
 *  - Sort by count descending, then by key lexicographically, limit to 3 and collect the keys.
 * Time: O(n * L + n log n) per input, Space: O(n * L)
 *
 * Follow-ups / Watch out:
 *  - Same tie-break rules: count descending, then lexicographic ascending.
 *  - Re-streaming over all entries each keystroke is the bottleneck; a trie with prefix nodes narrows the search.
 *  - '#' stores the completed sentence and resets input.
 *  - Caching the matched candidate list between keystrokes (narrowing it) avoids repeated full scans.
 */
class AutocompleteSystemV2 {
    private final Map<String, Integer> cache = new HashMap<>();
    private String input = "";

    public AutocompleteSystemV2(String[] sentences, int[] times) {
        for (int i = 0; i < sentences.length; i++) {
            cache.put(sentences[i], times[i]);
        }
    }

    public List<String> input(char c) {
        if (c == '#') {
            Integer count = cache.getOrDefault(input, 0);
            cache.put(input, ++count);
            input = "";
            return Collections.emptyList();
        }

        input += c;
        return cache.entrySet().stream()
                .filter(e -> e.getKey().startsWith(input))
                .sorted(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder())
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(3)
                .map(Map.Entry::getKey)
                .collect(Collectors.toCollection(ArrayList::new));
    }
}
