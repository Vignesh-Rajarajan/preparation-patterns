package multithreading.parallel;

import multithreading.parallel.WebCrawler.HtmlParser;
import org.junit.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class WebCrawlerTest {

    // A graph with a cycle, a duplicate link, an external host and a look-alike host.
    private static final Map<String, List<String>> WEB = Map.of(
            "http://news.yahoo.com/news/topics/", List.of("http://news.yahoo.com/news", "http://news.yahoo.com/us"),
            "http://news.yahoo.com/news", List.of("http://news.yahoo.com/news/topics/", "http://news.google.com"),
            "http://news.yahoo.com/us", List.of("http://news.yahoo.com/news", "http://news.yahoo.com.evil/x",
                    "http://news.yahoo.com/us/deep"),
            "http://news.yahoo.com/us/deep", List.of());

    private static final Set<String> EXPECTED = Set.of(
            "http://news.yahoo.com/news/topics/", "http://news.yahoo.com/news",
            "http://news.yahoo.com/us", "http://news.yahoo.com/us/deep");

    @Test(timeout = 5_000)
    public void crawl_withPool_returnsAllSameHostPagesOnce() throws Exception {
        List<String> result = WebCrawler.crawl("http://news.yahoo.com/news/topics/", slowParser(new AtomicInteger(), new AtomicInteger()), 4);
        assertEquals(EXPECTED, new HashSet<>(result));
        assertEquals(EXPECTED.size(), result.size());
    }

    @Test(timeout = 5_000)
    public void crawl_withPool_fetchesEachPageExactlyOnceAndInParallel() throws Exception {
        AtomicInteger fetches = new AtomicInteger();
        AtomicInteger maxInFlight = new AtomicInteger();
        WebCrawler.crawl("http://news.yahoo.com/news/topics/", slowParser(fetches, maxInFlight), 4);
        assertEquals(EXPECTED.size(), fetches.get());
        assertTrue("expected concurrent fetches, max in flight = " + maxInFlight.get(), maxInFlight.get() > 1);
    }

    @Test(timeout = 5_000)
    public void crawlWithParallelStream_returnsSameResult() {
        List<String> result = WebCrawler.crawlWithParallelStream("http://news.yahoo.com/news/topics/", WEB::get);
        assertEquals(EXPECTED, new HashSet<>(result));
        assertEquals(EXPECTED.size(), result.size());
    }

    @Test(timeout = 5_000)
    public void crawl_pageWithNoLinks_returnsOnlyStart() throws Exception {
        assertEquals(List.of("http://a.com"), WebCrawler.crawl("http://a.com", url -> List.of(), 2));
    }

    @Test
    public void hostOf_extractsHostWithOrWithoutPath() {
        assertEquals("news.yahoo.com", WebCrawler.hostOf("http://news.yahoo.com/a/b"));
        assertEquals("news.yahoo.com", WebCrawler.hostOf("http://news.yahoo.com"));
    }

    private static HtmlParser slowParser(AtomicInteger fetches, AtomicInteger maxInFlight) {
        AtomicInteger inFlight = new AtomicInteger();
        return url -> {
            fetches.incrementAndGet();
            maxInFlight.accumulateAndGet(inFlight.incrementAndGet(), Math::max);
            try {
                Thread.sleep(50);                    // simulate network latency
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            inFlight.decrementAndGet();
            return WEB.getOrDefault(url, List.of());
        };
    }
}
