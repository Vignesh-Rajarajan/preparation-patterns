package distributedpatterns.wal;

/**
 * One record in the log. On disk it is framed as:
 * <pre>
 * | length:int | crc32:int | index:long | timestamp:long | payload:bytes |
 *               \__________ covered by crc32 _______________/
 * </pre>
 * The length prefix lets the reader skip records. The CRC detects a TORN WRITE (a crash in the
 * middle of an append). On recovery the log is truncated at the first bad record.
 */
public record WalEntry(long index, long timestamp, byte[] payload) {
}
