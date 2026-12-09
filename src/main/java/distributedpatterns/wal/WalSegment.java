package distributedpatterns.wal;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.CRC32;

/**
 * One log file, named by the index of its FIRST entry: wal-00000000000000000042.log.
 * Zero-padding makes lexical order equal to numeric order, so a directory listing is the log in order.
 *
 * Only the last segment is open for appends. Every older segment is immutable, which is what
 * makes it safe to delete whole segments once a snapshot covers them.
 */
final class WalSegment implements AutoCloseable {

    private static final String PREFIX = "wal-", SUFFIX = ".log";
    private static final int HEADER = 4 + 4; // length + crc
    private static final int FIXED_BODY = 8 + 8; // index + timestamp

    private final Path path;
    private final long baseIndex;
    private final FileChannel channel;
    private long lastIndex;      // baseIndex - 1 while the segment is empty
    private long lastTimestamp;

    private WalSegment(Path path, long baseIndex) throws IOException {
        this.path = path;
        this.baseIndex = baseIndex;
        this.channel = FileChannel.open(path, StandardOpenOption.CREATE, StandardOpenOption.READ,
                StandardOpenOption.WRITE);
        this.lastIndex = baseIndex - 1;
    }

    static WalSegment create(Path dir, long baseIndex) {
        try {
            return new WalSegment(dir.resolve(fileName(baseIndex)), baseIndex);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /** Opens an existing file, reads its entries, and truncates any torn tail. */
    static WalSegment recover(Path file, List<WalEntry> sink) {
        try {
            WalSegment s = new WalSegment(file, parseBaseIndex(file.getFileName().toString()));
            long validBytes = s.scan(sink);
            if (validBytes < s.channel.size()) s.channel.truncate(validBytes);
            s.channel.position(validBytes);
            return s;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    static boolean isSegmentFile(Path p) {
        String n = p.getFileName().toString();
        return n.startsWith(PREFIX) && n.endsWith(SUFFIX);
    }

    void append(WalEntry e, boolean fsync) {
        byte[] p = e.payload();
        ByteBuffer body = ByteBuffer.allocate(FIXED_BODY + p.length)
                .putLong(e.index()).putLong(e.timestamp()).put(p).flip();
        CRC32 crc = new CRC32();
        crc.update(body.duplicate());
        ByteBuffer frame = ByteBuffer.allocate(HEADER + body.remaining())
                .putInt(body.remaining()).putInt((int) crc.getValue()).put(body).flip();
        try {
            while (frame.hasRemaining()) channel.write(frame);
            if (fsync) channel.force(false);
        } catch (IOException ex) {
            throw new UncheckedIOException(ex);
        }
        lastIndex = e.index();
        lastTimestamp = e.timestamp();
    }

    List<WalEntry> readAll() {
        List<WalEntry> out = new ArrayList<>();
        try {
            scan(out);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return out;
    }

    /** Reads valid entries from offset 0. Returns how many bytes were valid. */
    private long scan(List<WalEntry> sink) throws IOException {
        long pos = 0, size = channel.size();
        ByteBuffer header = ByteBuffer.allocate(HEADER);
        while (pos + HEADER <= size) {
            header.clear();
            channel.read(header, pos);
            header.flip();
            int len = header.getInt();
            int expectedCrc = header.getInt();
            if (len < FIXED_BODY || pos + HEADER + len > size) break; // torn length or torn body
            ByteBuffer body = ByteBuffer.allocate(len);
            channel.read(body, pos + HEADER);
            body.flip();
            CRC32 crc = new CRC32();
            crc.update(body.duplicate());
            if ((int) crc.getValue() != expectedCrc) break;          // corrupted record
            long index = body.getLong();
            long ts = body.getLong();
            byte[] payload = new byte[body.remaining()];
            body.get(payload);
            sink.add(new WalEntry(index, ts, payload));
            lastIndex = index;
            lastTimestamp = ts;
            pos += HEADER + len;
        }
        return pos;
    }

    long size() {
        try {
            return channel.size();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    void flush() {
        try {
            channel.force(false);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    long baseIndex() {
        return baseIndex;
    }

    long lastIndex() {
        return lastIndex;
    }

    long lastTimestamp() {
        return lastTimestamp;
    }

    Path path() {
        return path;
    }

    void delete() {
        close();
        try {
            Files.deleteIfExists(path);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public void close() {
        try {
            if (channel.isOpen()) channel.close();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    static String fileName(long baseIndex) {
        return PREFIX + String.format("%020d", baseIndex) + SUFFIX;
    }

    static long parseBaseIndex(String fileName) {
        return Long.parseLong(fileName.substring(PREFIX.length(), fileName.length() - SUFFIX.length()));
    }
}
