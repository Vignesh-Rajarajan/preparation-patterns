package internals.ids;

import org.junit.Test;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

import static org.junit.Assert.*;

public class SnowflakeIdGeneratorTest {

    private static final long T0 = SnowflakeIdGenerator.EPOCH_MS + 1_000_000;

    @Test
    public void idEncodesTimestampNodeAndSequence() {
        SnowflakeIdGenerator gen = new SnowflakeIdGenerator(786, () -> T0);
        long a = gen.nextId(), b = gen.nextId();
        assertEquals(T0, SnowflakeIdGenerator.timestampOf(a));
        assertEquals(786, SnowflakeIdGenerator.nodeOf(a));
        assertEquals(0, SnowflakeIdGenerator.sequenceOf(a));
        assertEquals(1, SnowflakeIdGenerator.sequenceOf(b));
    }

    @Test
    public void newMillisecond_resetsSequence() {
        AtomicLong now = new AtomicLong(T0);
        SnowflakeIdGenerator gen = new SnowflakeIdGenerator(1, now::get);
        Set<Long> ids = new HashSet<>();
        for (int i = 0; i <= SnowflakeIdGenerator.MAX_SEQUENCE; i++) ids.add(gen.nextId());
        now.set(T0 + 1);
        long next = gen.nextId();
        assertTrue(ids.add(next));
        assertEquals(T0 + 1, SnowflakeIdGenerator.timestampOf(next));
        assertEquals(0, SnowflakeIdGenerator.sequenceOf(next));
    }

    @Test
    public void spinsWhenSequenceOverflowsWithinSameMs() {
        long[] calls = {0};
        SnowflakeIdGenerator gen = new SnowflakeIdGenerator(1, () -> T0 + (calls[0]++ > 4096 ? 1 : 0));
        long last = 0;
        for (int i = 0; i < 4097; i++) {
            long id = gen.nextId();
            assertTrue("ids must increase", id > last);
            last = id;
        }
        assertEquals(T0 + 1, SnowflakeIdGenerator.timestampOf(last));
    }

    @Test(expected = IllegalStateException.class)
    public void clockMovingBackwards_isRejected() {
        AtomicLong now = new AtomicLong(T0);
        SnowflakeIdGenerator gen = new SnowflakeIdGenerator(1, now::get);
        gen.nextId();
        now.set(T0 - 5);
        gen.nextId();
    }

    @Test(expected = IllegalArgumentException.class)
    public void nodeIdOutOfRange_isRejected() {
        new SnowflakeIdGenerator(1024);
    }
}
