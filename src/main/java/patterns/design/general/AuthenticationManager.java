package patterns.design.general;

import java.util.TreeMap;

/**
 * https://leetcode.com/problems/design-authentication-manager/
 */
/**
 * https://leetcode.com/problems/design-authentication-manager/
 * Problem: Design an authentication manager that generates, renews and counts unexpired tokens with a given timeToLive.
 *
 * Approach 1: Brute Force - Scan a Single Map (not implemented here)
 * Algorithm:
 *  - Keep a HashMap tokenId -> expiry time.
 *  - generate: put(tokenId, currentTime + timeToLive).
 *  - renew: if the token exists and expiry > currentTime, set a new expiry.
 *  - countUnexpiredTokens: iterate all entries and count those with expiry > currentTime.
 * Time: generate/renew O(1), count O(n), Space: O(n)
 * Why not enough: count scans every token, including long-expired ones that are never removed.
 *
 * Approach 2: Two TreeMaps (token -> time, time -> token)
 * Algorithm:
 *  - generate(tokenId, currentTime): store authCache[tokenId] = currentTime and timeCache[currentTime] = tokenId.
 *  - renew(tokenId, currentTime): ignore if the token is unknown or timeOfToken + timeToLive <= currentTime (expired).
 *  - Otherwise remove the old timeCache entry and put the token again with currentTime in both maps.
 *  - countUnexpiredTokens(currentTime): count the entries of timeCache.subMap(currentTime - timeToLive + 1, currentTime).
 * Time: O(log n) for generate/renew, O(k) for count, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Expiry boundary: a token expires exactly at time + timeToLive, so renew/count use strict comparisons - check off-by-one carefully.
 *  - Expired tokens are never evicted here; for long-running systems add lazy cleanup or a min-heap/queue by expiry.
 *  - Keying timeCache by time overwrites tokens created at the same timestamp - use a multimap or counts if times can collide.
 *  - Thread safety and clock source (use a monotonic clock) matter in a real token service.
 */
public class AuthenticationManager {

    int timeToLive;
    TreeMap<String, Integer> authCache;
    TreeMap<Integer, String> timeCache;

    /**
     * AuthenticationManager(int timeToLive) constructs the AuthenticationManager and sets the timeToLive.
     */
    public AuthenticationManager(int timeToLive) {
        this.timeToLive = timeToLive;
        authCache = new TreeMap<>();
        timeCache = new TreeMap<>();

    }

    /**
     * generate(string tokenId, int currentTime) generates a new token with the given tokenId at the given currentTime in seconds.
     */
    public void generate(String tokenId, int currentTime) {
        authCache.put(tokenId, currentTime);
        timeCache.put(currentTime, tokenId);
    }

    /**
     * renews the unexpired token with the given tokenId at the given currentTime in seconds.
     * If there are no unexpired tokens with the given tokenId, the request is ignored, and nothing happens.
     */
    public void renew(String tokenId, int currentTime) {
        if (!authCache.containsKey(tokenId)) return;

        int timeOfToken = authCache.get(tokenId);

        if (timeOfToken + timeToLive > currentTime) {
            timeCache.remove(timeOfToken);
            authCache.put(tokenId, currentTime);
            timeCache.put(currentTime, tokenId);
        }
    }

    /**
     * returns the number of unexpired tokens at the given currentTime.
     */
    public int countUnexpiredTokens(int currentTime) {
        return timeCache.subMap(currentTime - timeToLive + 1, currentTime).size();
    }
}
