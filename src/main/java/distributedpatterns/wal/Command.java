package distributedpatterns.wal;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * What the KV store writes into a WAL payload. A sealed interface plus records gives an
 * exhaustive switch when the log is replayed. The first byte of a payload is the type tag.
 */
public sealed interface Command {

    byte SET = 1, DELETE = 2, BATCH = 3;

    record Set(String key, String value) implements Command { }

    record Delete(String key) implements Command { }

    /** Applied all-or-nothing: it is a single log record, so a crash cannot split it. */
    record Batch(Map<String, String> puts) implements Command {
        public Batch {
            puts = Map.copyOf(puts);
        }
    }

    default byte[] serialize() {
        var bytes = new ByteArrayOutputStream();
        try (var out = new DataOutputStream(bytes)) {
            switch (this) {
                case Set s -> {
                    out.writeByte(SET);
                    out.writeUTF(s.key());
                    out.writeUTF(s.value());
                }
                case Delete d -> {
                    out.writeByte(DELETE);
                    out.writeUTF(d.key());
                }
                case Batch b -> {
                    out.writeByte(BATCH);
                    out.writeInt(b.puts().size());
                    for (var e : b.puts().entrySet()) {
                        out.writeUTF(e.getKey());
                        out.writeUTF(e.getValue());
                    }
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return bytes.toByteArray();
    }

    static Command deserialize(byte[] payload) {
        try (var in = new DataInputStream(new ByteArrayInputStream(payload))) {
            byte type = in.readByte();
            return switch (type) {
                case SET -> new Set(in.readUTF(), in.readUTF());
                case DELETE -> new Delete(in.readUTF());
                case BATCH -> {
                    int n = in.readInt();
                    Map<String, String> puts = new LinkedHashMap<>();
                    for (int i = 0; i < n; i++) puts.put(in.readUTF(), in.readUTF());
                    yield new Batch(puts);
                }
                default -> throw new IllegalArgumentException("unknown command type " + type);
            };
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
