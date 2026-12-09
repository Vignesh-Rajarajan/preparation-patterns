package distributedpatterns.wal;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;

/**
 * A durable key-value store built on the WAL. It ties the three patterns together:
 *
 *   write : 1. append the Command to the WAL   2. apply it to the in-memory map.
 *           Doing it in that order means an acknowledged write is never lost.
 *   read  : served from memory.
 *   start : load the latest SNAPSHOT (state as of index S), then replay only the WAL entries
 *           with index > S, in LOG ORDER. (The old version replayed every single-key set first
 *           and every batch second, so a later set could be overwritten by an earlier batch.)
 *   snapshot : write the map plus S to a temp file, then atomically rename it over the old
 *           snapshot (a crash in the middle never leaves a half-written snapshot). Every segment
 *           fully <= S can then be deleted (snapshot-based log cleaning).
 */
public final class KVStore implements AutoCloseable {

    private static final String SNAPSHOT = "snapshot.bin";

    private final WalConfig config;
    private final WriteAheadLog wal;
    private final Map<String, String> data = new HashMap<>();
    private long appliedIndex;
    private long snapshotIndex;

    private KVStore(WalConfig config) {
        this.config = config;
        this.wal = WriteAheadLog.open(config);
    }

    public static KVStore open(WalConfig config) {
        KVStore store = new KVStore(config);
        store.loadSnapshot();
        for (WalEntry e : store.wal.readFrom(store.snapshotIndex + 1)) {
            store.apply(Command.deserialize(e.payload()));
            store.appliedIndex = e.index();
        }
        return store;
    }

    public synchronized String get(String key) {
        return data.get(key);
    }

    public synchronized void put(String key, String value) {
        execute(new Command.Set(key, value));
    }

    public synchronized void delete(String key) {
        execute(new Command.Delete(key));
    }

    /** Atomic multi-key write: one log record. */
    public synchronized void putAll(Map<String, String> batch) {
        execute(new Command.Batch(batch));
    }

    public synchronized int size() {
        return data.size();
    }

    /** Persists the current state and drops the log segments it covers. Returns the snapshot index. */
    public synchronized long takeSnapshot() {
        wal.flush();
        Path tmp = config.dir().resolve(SNAPSHOT + ".tmp");
        try {
            Files.write(tmp, encode(appliedIndex, data));
            Files.move(tmp, config.dir().resolve(SNAPSHOT), StandardCopyOption.ATOMIC_MOVE,
                    StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        snapshotIndex = appliedIndex;
        wal.deleteSegmentsWhere(LogCleaner.snapshotBased(() -> snapshotIndex));
        return snapshotIndex;
    }

    WriteAheadLog wal() {
        return wal;
    }

    private void execute(Command c) {
        appliedIndex = wal.append(c.serialize()); // 1. log first
        apply(c);                                 // 2. then apply
    }

    private void apply(Command c) {
        switch (c) {
            case Command.Set s -> data.put(s.key(), s.value());
            case Command.Delete d -> data.remove(d.key());
            case Command.Batch b -> data.putAll(b.puts());
        }
    }

    private void loadSnapshot() {
        Path f = config.dir().resolve(SNAPSHOT);
        if (!Files.exists(f)) return;
        try (var in = new DataInputStream(new ByteArrayInputStream(Files.readAllBytes(f)))) {
            snapshotIndex = appliedIndex = in.readLong();
            int n = in.readInt();
            for (int i = 0; i < n; i++) data.put(in.readUTF(), in.readUTF());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static byte[] encode(long index, Map<String, String> state) throws IOException {
        var bytes = new ByteArrayOutputStream();
        try (var out = new DataOutputStream(bytes)) {
            out.writeLong(index);
            out.writeInt(state.size());
            for (var e : state.entrySet()) {
                out.writeUTF(e.getKey());
                out.writeUTF(e.getValue());
            }
        }
        return bytes.toByteArray();
    }

    @Override
    public synchronized void close() {
        wal.close();
    }
}
