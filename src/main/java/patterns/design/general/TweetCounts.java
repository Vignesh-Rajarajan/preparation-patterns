package patterns.design.general;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * https://leetcode.com/problems/tweet-counts-per-frequency/
 *
 * tricky tree map
 */
/**
 * https://leetcode.com/problems/tweet-counts-per-frequency/
 * Problem: Design a tweet counter that reports tweet counts per minute/hour/day within a time range.
 *
 * Approach 1: Brute Force - List of All Tweets per Name (not implemented here)
 * Algorithm:
 *  - Keep a HashMap tweetName -> list of timestamps.
 *  - recordTweet: append the time.
 *  - getTweetCountsPerFrequency: build an array of buckets for the range.
 *  - Scan the whole list of that tweet and increment the bucket for each time in [start, end].
 * Time: record O(1), query O(n + buckets), Space: O(n)
 * Why not enough: each query scans every tweet of that name, even ones out of range.
 *
 * Approach 2: HashMap of Name -> TreeMap(time -> count)
 * Algorithm:
 *  - tweetsCache maps tweetName to a TreeMap of time -> number of tweets at that time.
 *  - recordTweet(): increment the count for time in that tweet's TreeMap.
 *  - getTweetCountsPerFrequency(): map freq to interval (1, 60, 3600 or 86400) and allocate cur[(endTime - startTime) / interval + 1].
 *  - Iterate temp.subMap(startTime, endTime + 1) and add each count to cur[(time - startTime) / interval].
 *  - Convert cur to a list and return it.
 * Time: record O(log n), query O(log n + k + buckets), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - The last bucket may be shorter than the frequency - clip it to endTime.
 *  - Duplicate timestamps are possible - store counts, not just times.
 *  - Range queries via TreeMap.subMap avoid scanning out-of-range tweets.
 *  - Query ranges with huge spans produce many buckets - consider streaming/pagination.
 */
class TweetCounts {
    private Map<String, TreeMap<Integer, Integer>> tweetsCache;

    public TweetCounts() {
        tweetsCache = new HashMap<>();
    }

    public void recordTweet(String tweetName, int time) {

        tweetsCache.putIfAbsent(tweetName, new TreeMap<>());

        TreeMap<Integer, Integer> timeToFreq = tweetsCache.get(tweetName);
        timeToFreq.put(time, timeToFreq.getOrDefault(time, 0) + 1);

    }

    public List<Integer> getTweetCountsPerFrequency(String freq, String tweetName, int startTime, int endTime) {
        int interval = 1;
        if (!tweetsCache.containsKey(tweetName)) {
            return Collections.emptyList();
        }
        if (freq.equals("minute")) {
            interval = 60;
        }
        if (freq.equals("hour")) {
            interval = 3600;
        }
        if (freq.equals("day")) {
            interval = 86400;
        }

        int size = ((endTime - startTime) / interval) + 1;
        int[] cur = new int[size];
        TreeMap<Integer, Integer> temp = tweetsCache.get(tweetName);
        for (Map.Entry<Integer, Integer> entry : temp.subMap(startTime, endTime + 1).entrySet()) {
            int pos = (entry.getKey() - startTime) / interval;
            cur[pos] += entry.getValue();
        }
        List<Integer> res = new ArrayList<>();
        for (int num : cur) {
            res.add(num);
        }

        return res;
    }
}
