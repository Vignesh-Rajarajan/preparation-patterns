package multithreading.parallel;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * PROBLEM   : LeetCode 1242. Starting at startUrl, crawl every reachable URL on the SAME HOST.
 *             getUrls() is slow (network), so fetch pages concurrently.
 * PATTERN   : CONCURRENT BFS. A concurrent "visited" set, where add() returning true means
 *             "I claimed this URL". A bounded pool runs the fetches, and a PENDING counter
 *             detects when all work is done.
 * STATE     : visited (ConcurrentHashMap.newKeySet), pending (AtomicInteger), done latch
 * PITFALL   : 1. visited.contains() then visited.add() is a check-then-act race. Use add()'s return value.
 *             2. One Thread per URL (the old version) is unbounded. Use a pool.
 *             3. Ending when the queue is empty is wrong: a running task may still add more URLs.
 *                Count pending tasks instead.
 * FOLLOW-UP : Politeness (per-host rate limit), robots.txt, a distributed frontier (Kafka),
 *             URL dedup with a Bloom filter, retries/timeouts, depth limit.
 */
public final class WebCrawler {

    public interface HtmlParser {
        List<String> getUrls(String url);
    }

    private WebCrawler() {
    }

    /** Explicit version: bounded pool + pending-task counter. */
    public static List<String> crawl(String startUrl, HtmlParser parser, int threads) throws InterruptedException {
        String host = hostOf(startUrl);
        Set<String> visited = ConcurrentHashMap.newKeySet();
        AtomicInteger pending = new AtomicInteger(1);
        CountDownLatch done = new CountDownLatch(1);
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        try {
            visited.add(startUrl);
            pool.execute(new Runnable() {
                final String url = startUrl;

                @Override
                public void run() {
                    visit(url);
                }

                void visit(String url) {
                    try {
                        for (String next : parser.getUrls(url)) {
                            if (host.equals(hostOf(next)) && visited.add(next)) {
                                pending.incrementAndGet();      // count BEFORE submitting
                                pool.execute(() -> visit(next));
                            }
                        }
                    } finally {
                        if (pending.decrementAndGet() == 0) {
                            done.countDown();
                        }
                    }
                }
            });
            done.await();
        } finally {
            pool.shutdownNow();
        }
        return new ArrayList<>(visited);
    }

    /** Short version: recursive parallel streams on the common ForkJoinPool. */
    public static List<String> crawlWithParallelStream(String startUrl, HtmlParser parser) {
        String host = hostOf(startUrl);
        Set<String> visited = ConcurrentHashMap.newKeySet();
        visited.add(startUrl);
        return crawlStream(startUrl, parser, host, visited).collect(Collectors.toList());
    }

    private static Stream<String> crawlStream(String url, HtmlParser parser, String host, Set<String> visited) {
        Stream<String> children = parser.getUrls(url).parallelStream()
                .filter(u -> host.equals(hostOf(u)))
                .filter(visited::add)
                .flatMap(u -> crawlStream(u, parser, host, visited));
        return Stream.concat(Stream.of(url), children);
    }

    /** "http://news.yahoo.com/a/b" -> "news.yahoo.com". */
    static String hostOf(String url) {
        int start = url.indexOf("://") + 3;
        int end = url.indexOf('/', start);
        return end == -1 ? url.substring(start) : url.substring(start, end);
    }
}
