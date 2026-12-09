package internals.ids;

import java.util.function.LongSupplier;

/**
 * PROBLEM   : Unique, roughly time-sorted 64-bit IDs across many machines, with no coordination.
 * LAYOUT    : | 1 sign (0) | 41 bits ms since a custom epoch | 10 bits node | 12 bits sequence |
 *             41 bits of ms last about 69 years. 1024 nodes. 4096 IDs per ms per node.
 * IDEA      : same ms as the last ID: sequence++. A new ms: sequence = 0. Sequence wraps to 0
 *             within one ms: spin until the next ms.
 * CLOCK     : if the clock moves BACKWARDS (an NTP step), refuse: throw (or wait it out when the
 *             skew is small). Reusing an older timestamp could repeat an ID.
 * ORDER     : IDs are k-sorted. They are ordered by ms across nodes, but within one ms the order
 *             across nodes is arbitrary.
 * NODE ID   : must be unique per process. Assign it from config, ZooKeeper or etcd, or a k8s
 *             StatefulSet ordinal. Hashing the MAC address (the old version) can collide.
 * FOLLOW-UP : UUIDv7 (128-bit, the same idea, standardized). Instagram's Postgres variant.
 *             ID ranges leased from a DB (Flickr ticket servers).
 */
public class SnowflakeIdGenerator {

    static final int NODE_BITS = 10;
    static final int SEQUENCE_BITS = 12;
    static final long MAX_NODE = (1L << NODE_BITS) - 1;
    static final long MAX_SEQUENCE = (1L << SEQUENCE_BITS) - 1;
    /** 2015-01-01T00:00:00Z */
    static final long EPOCH_MS = 1_420_070_400_000L;

    private final long nodeId;
    private final LongSupplier clock;
    private long lastMs = -1;
    private long sequence;

    public SnowflakeIdGenerator(long nodeId) {
        this(nodeId, System::currentTimeMillis);
    }

    /** Inject the clock for deterministic tests. */
    public SnowflakeIdGenerator(long nodeId, LongSupplier clock) {
        if (nodeId < 0 || nodeId > MAX_NODE) {
            throw new IllegalArgumentException("nodeId must be in [0, " + MAX_NODE + "]");
        }
        this.nodeId = nodeId;
        this.clock = clock;
    }

    public synchronized long nextId() {
        long now = clock.getAsLong();
        if (now < lastMs) {
            throw new IllegalStateException("clock moved backwards by " + (lastMs - now) + " ms");
        }
        if (now == lastMs) {
            sequence = (sequence + 1) & MAX_SEQUENCE;
            if (sequence == 0) {
                while (now <= lastMs) now = clock.getAsLong(); // this ms is exhausted
            }
        } else {
            sequence = 0;
        }
        lastMs = now;
        return ((now - EPOCH_MS) << (NODE_BITS + SEQUENCE_BITS)) | (nodeId << SEQUENCE_BITS) | sequence;
    }

    public static long timestampOf(long id) {
        return (id >>> (NODE_BITS + SEQUENCE_BITS)) + EPOCH_MS;
    }

    public static long nodeOf(long id) {
        return (id >>> SEQUENCE_BITS) & MAX_NODE;
    }

    public static long sequenceOf(long id) {
        return id & MAX_SEQUENCE;
    }
}
