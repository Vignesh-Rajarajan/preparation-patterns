package patterns.greedy.intervals;

import patterns.graphs.Pair;

import java.util.*;

// similar to intervals problem but with a twist
/**
 * Problem: Maximize the number of movies that can be watched by a given number of persons (no overlap per person).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try assigning each movie to each person or skipping it (persons + 1 choices per movie).
 *  - Check that assigned movies for each person do not overlap.
 *  - Keep the assignment with the most movies.
 * Time: O((persons + 1)^n), Space: O(n)
 * Why not enough: exponential; sorting by end with best-fit person is greedy.
 *
 * Approach 2: Sort by End + TreeSet Greedy
 * Algorithm:
 *  - Sort movieTimings by end time.
 *  - Keep a TreeSet set of busy persons keyed by negated end time of their last movie.
 *  - For each movie, look up p = set.lower(-start); if a person is free, replace their entry with the new movie's end.
 *  - Else if set.size() < persons, add a new person; otherwise increment unWatchableCount.
 *  - Return movieTimings.length - unWatchableCount.
 * Time: O(n log n), Space: O(persons)
 *
 * Follow-ups / Watch out:
 *  - Why sort by end? Finishing early leaves the most room, same as single-room activity selection.
 *  - Why choose the person whose last end is the latest one that is still <= start (best fit)? It keeps other persons free for movies starting earlier.
 *  - Ties: movies where end == start of another are non-overlapping here; clarify.
 *  - Edge cases: persons = 1 (classic interval scheduling), persons >= n.
 */
public class MovieFestival {

    public static int moviesWatchedCount(int[][] movieTimings, int persons){
        int unWatchableCount = 0;
        Arrays.sort(movieTimings, Comparator.comparingInt(a -> a[1]));
        TreeSet<Pair<Integer,Integer>> set = new TreeSet<>(Comparator.comparingInt(a -> a.key()));

        for(int i=0;i<movieTimings.length;i++){
            if(set.isEmpty()){
                set.add(new Pair<>(movieTimings[i][1]*-1,i));
                continue;
            }
            Pair<Integer,Integer> p = set.lower(new Pair<>(movieTimings[i][0]*-1,-1));
            if (p!=null && !Objects.equals(p.value(), set.last().value())){
                set.remove(p);
                set.add(new Pair<>(movieTimings[i][1]*-1,i));
                continue;
            }
            if (set.size() < persons){
                set.add(new Pair<>(movieTimings[i][1]*-1,i));
            }else {
                unWatchableCount++;
            }

        }

        return movieTimings.length - unWatchableCount;
    }

    public static void main(String[] args) {
        System.out.println(moviesWatchedCount(new int[][]{{1,5},{8,10},{3,6},{2,5},{6,9}},2));
    }

}
