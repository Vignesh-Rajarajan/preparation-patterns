package patterns.graphs.unionfind;


import java.util.HashMap;
import java.util.Map;

/**
 * Given two sentences words1, words2 (each represented as an array of strings), and a list of similar word pairs pairs, determine if two sentences are similar.
 *
 * For example, words1 = ["great", "acting", "skills"] and words2 = ["fine", "drama", "talent"] are similar,
 * if the similar word pairs are pairs = [["great", "good"], ["fine", "good"], ["acting","drama"], ["skills","talent"]].
 * Note that the similarity relation is transitive. For example, if “great” and “good” are similar, and “fine” and “good” are similar, then “great” and “fine” are similar.
 */

/**
 * Problem: Determine whether two sentences are similar when word similarity is transitive via given pairs.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each pair of words (a, b), run a DFS/BFS over the similarity graph to see if b is reachable from a.
 *  - Return false if any pair is not connected (and the words differ).
 *  - Return false immediately if the sentences differ in length.
 * Time: O(W * (P + V)), Space: O(P)
 * Why not enough: a graph search per word pair; Union Find answers connectivity in near O(1) after building.
 *
 * Approach 2: Union Find on words
 * Algorithm:
 *  - Return false if words1.length != words2.length.
 *  - Map each word in pairs to an id in map and call uf.union for the two words of each pair.
 *  - For each position i skip equal words.
 *  - Return false if either word is unknown or uf.find of their ids differ; otherwise true.
 * Time: O((P + W) * alpha(P)), Space: O(P)
 *
 * Follow-ups / Watch out:
 *  - Similarity is transitive and symmetric here (unlike Sentence Similarity I).
 *  - Words not appearing in any pair are similar only to themselves.
 *  - Sentence lengths must match first.
 *  - Case sensitivity and duplicate pairs should be clarified.
 */
public class SentenceSimilarityII {

        public boolean areSentencesSimilarTwo(String[] words1, String[] words2, String[][] pairs) {
            if (words1.length != words2.length) {
                return false;
            }

            UnionFind uf = new UnionFind(2 * pairs.length);

            Map<String, Integer> map = new HashMap<>();
            int id = 0;

            for (String[] pair : pairs) {
                for (String word : pair) {
                        map.putIfAbsent(word, id++);
                }
                uf.union(map.get(pair[0]), map.get(pair[1]));
            }


            for (int i = 0; i < words1.length; i++) {
                String word1 = words1[i];
                String word2 = words2[i];

                if (word1.equals(word2)) {
                    continue;
                }

                if (!map.containsKey(word1) || !map.containsKey(word2) || uf.find(map.get(word1)) != uf.find(map.get(word2))) {
                    return false;
                }
            }
            return true;
        }

        class UnionFind {
            int[] sets;
            int[] size;
            int count;

            public UnionFind(int n) {
                sets = new int[n];
                size = new int[n];
                count = n;

                for (int i = 0; i < n; i++) {
                    sets[i] = i;
                    size[i] = 1;
                }
            }

            public int find(int node) {
                while (node != sets[node]) {
                    node = sets[node];
                }
                return node;
            }

            public void union(int i, int j) {
                int node1 = find(i);
                int node2 = find(j);

                if (node1 == node2) {
                    return;
                }

                if (size[node1] < size[node2]) {
                    sets[node1] = node2;
                    size[node2] += size[node1];
                } else {
                    sets[node2] = node1;
                    size[node1] += size[node2];
                }
                --count;
            }
        }

}
