package patterns.graphs;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

interface HtmlParser {
    List<String> getUrls(String url);
}

/**
 * Problem: Return all URLs reachable from startUrl that share its hostname, using HtmlParser.getUrls().
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Download the start page and extract its links.
 *  - For each link whose hostname matches, add it to a list without any check for duplicates.
 *  - Keep crawling every link recursively.
 * Time: unbounded (cycles), Space: unbounded
 * Why not enough: without a visited set a page link cycle loops forever.
 *
 * Approach 2: DFS with visited set
 * Algorithm:
 *  - Create the set ans and call dfs(startUrl, htmlParser).
 *  - In dfs, return if ans already contains url; otherwise add it.
 *  - For each next in htmlParser.getUrls(url), compare host(next) with host(url).
 *  - Recurse dfs(next, htmlParser) only when the hostnames match.
 *  - Return ans as a list; host() strips "http://" and takes the part before the first "/".
 * Time: O(V + E), Space: O(V)
 *
 * Follow-ups / Watch out:
 *  - Only the hostname must match; port and path are ignored.
 *  - Follow-up: multi-threaded crawler - use a thread-safe visited set and a work queue.
 *  - Follow-up: very large web - distributed crawling with URL sharding and politeness limits.
 *  - Normalise URLs (fragments, trailing slash) before checking visited.
 */
public class WebCrawler {
    private Set<String> ans;

    public List<String> crawl(String startUrl, HtmlParser htmlParser) {
        ans = new HashSet<>();
        dfs(startUrl, htmlParser);
        return new ArrayList<>(ans);
    }

    private void dfs(String url, HtmlParser htmlParser) {
        if (ans.contains(url)) {
            return;
        }
        ans.add(url);
        for (String next : htmlParser.getUrls(url)) {
            if (host(next).equals(host(url))) {
                dfs(next, htmlParser);
            }
        }
    }

    private String host(String url) {
        url = url.substring(7);
        return url.split("/")[0];
    }
}
