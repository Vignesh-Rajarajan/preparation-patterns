package patterns.heap.topk;

import java.util.*;

/**
 * Given a list of reviews, a list of keywords and an integer k.
 * Find the most popular k keywords in order of most to least frequently mentioned.
 * The comparison of strings is case-insensitive.
 * Multiple occurrences of a keyword in a review should be considered as a single mention.
 * If keywords are mentioned an equal number of times in reviews, sort alphabetically.
 */
/**
 * Problem: Return the k most frequently mentioned keywords across reviews (case-insensitive, once per review, ties alphabetical).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Put the keywords in a set and lower-case every review word.
 *  - For each keyword scan every review and count the reviews that mention it (once per review).
 *  - Sort keywords by count descending, then alphabetically, and take the first k.
 * Time: O(m * W) (m keywords, W total words), Space: O(m)
 * Why not enough: rescans all reviews for every keyword; one pass with a map is O(W).
 *
 * Approach 2: HashMap + Max-Heap
 * Algorithm:
 *  - Put keywords in a set; for each review split on "\\W" and lower-case each word s.
 *  - If s is a keyword and not yet in the per-review set added, increment map[s].
 *  - Add all map entries to maxHeap ordered by count descending, then key ascending.
 *  - Poll maxHeap k times, adding each key to res.
 * Time: O(W + m log m) (W = total words, m = distinct keywords), Space: O(m)
 *
 * Follow-ups / Watch out:
 *  - A keyword counts once per review, so a per-review set is required (done with the added set).
 *  - Ties are broken alphabetically, which the comparator must encode explicitly.
 *  - Keywords mentioned in no review never enter the map, so fewer than k results may come back.
 *  - Splitting on \\W handles punctuation; multi-word keywords or keywords with symbols need a different tokenizer (and the debug println should go).
 */
public class KmostFrequentLetters {
    public static void main(String[] args) {
//        String[] keywords1 = {"anacell", "cetracular", "betacellular"};
//        String[] reviews1 = {"Anacell provides the best services in the city", "betacellular has awesome services",
//                "Best services provided by anacell, everyone should use anacell",};
        int k2 = 2;
        String[] keywords2 = {"anacell", "betacellular", "cetracular", "deltacellular", "eurocell"};
        String[] reviews2 = {"I love anacell Best services; Best services provided by anacell",
                "betacellular has great services", "deltacellular provides much better services than betacellular",
                "cetracular is worse than anacell", "Betacellular is better than deltacellular.",};
        System.out.println(solve(k2, keywords2, reviews2));
    }

    private static List<String> solve(int k, String[] keywords, String[] reviews) {
        List<String> res = new ArrayList<>();
        Set<String> set = new HashSet<>(Arrays.asList(keywords));
        Map<String, Integer> map = new HashMap<>();
        for (String r : reviews) {
            String[] strs = r.split("\\W");
            Set<String> added = new HashSet<>(); // creating a set per review to avoid duplicate within a review
            for (String s : strs) {
                s = s.toLowerCase();
                if (set.contains(s) && !added.contains(s)) {
                    map.put(s, map.getOrDefault(s, 0) + 1);
                    added.add(s);
                }
            }
        }
        PriorityQueue<Map.Entry<String, Integer>> maxHeap = new PriorityQueue<>((a, b) -> Objects.equals(a.getValue(), b.getValue()) ? a.getKey().compareTo(b.getKey()) : b.getValue() - a.getValue());
        maxHeap.addAll(map.entrySet());
        map.forEach((key, value) -> System.out.println(key + " " + value));
        while (!maxHeap.isEmpty() && k-- > 0) {
            res.add(maxHeap.poll().getKey());
        }
        return res;
    }
}