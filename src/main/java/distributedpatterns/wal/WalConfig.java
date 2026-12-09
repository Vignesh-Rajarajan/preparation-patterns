package distributedpatterns.wal;

import java.nio.file.Path;

/**
 * @param dir            directory that holds the segment files and the snapshot
 * @param maxSegmentBytes roll over to a new segment once the open one reaches this size
 * @param fsyncEveryWrite true: force() after every append, so a write survives power loss
 *                        once it returns. false: rely on the OS page cache, which is faster
 *                        but loses the last few writes on a crash. (Group commit is the middle ground.)
 */
public record WalConfig(Path dir, long maxSegmentBytes, boolean fsyncEveryWrite) {

    public static WalConfig of(Path dir) {
        return new WalConfig(dir, 1 << 20, false);
    }

    public WalConfig withMaxSegmentBytes(long bytes) {
        return new WalConfig(dir, bytes, fsyncEveryWrite);
    }

    public WalConfig withFsync(boolean fsync) {
        return new WalConfig(dir, maxSegmentBytes, fsync);
    }
}
