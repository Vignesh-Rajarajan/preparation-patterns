package distributedpatterns.wal;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.Assert.*;

public class KVStoreTest {

    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    private WalConfig cfg() {
        return WalConfig.of(tmp.getRoot().toPath()).withMaxSegmentBytes(128);
    }

    @Test
    public void restart_replaysLogInOrder() {
        try (KVStore kv = KVStore.open(cfg())) {
            kv.putAll(Map.of("k", "from-batch", "other", "1"));
            kv.put("k", "from-set-after-batch");
            kv.put("gone", "x");
            kv.delete("gone");
        }
        try (KVStore kv = KVStore.open(cfg())) {
            assertEquals("from-set-after-batch", kv.get("k"));
            assertEquals("1", kv.get("other"));
            assertNull(kv.get("gone"));
            assertEquals(2, kv.size());
        }
    }

    @Test
    public void snapshot_truncatesLogAndRestoresState() {
        long snapIndex;
        try (KVStore kv = KVStore.open(cfg())) {
            for (int i = 0; i < 50; i++) kv.put("key" + (i % 10), "v" + i);
            int segmentsBefore = kv.wal().segmentCount();
            snapIndex = kv.takeSnapshot();
            assertEquals(50, snapIndex);
            assertTrue(kv.wal().segmentCount() < segmentsBefore);
            kv.put("after", "snapshot");
        }
        try (KVStore kv = KVStore.open(cfg())) {
            assertEquals("v49", kv.get("key9"));
            assertEquals("snapshot", kv.get("after"));
            assertEquals(11, kv.size());
            kv.put("next", "x");
            assertEquals(52, kv.wal().lastIndex());
        }
    }

    @Test
    public void batch_isOneLogRecord() {
        try (KVStore kv = KVStore.open(cfg())) {
            Map<String, String> batch = new LinkedHashMap<>();
            for (int i = 0; i < 5; i++) batch.put("b" + i, "" + i);
            kv.putAll(batch);
            assertEquals(1, kv.wal().lastIndex());
            assertEquals(5, kv.size());
        }
    }
}
