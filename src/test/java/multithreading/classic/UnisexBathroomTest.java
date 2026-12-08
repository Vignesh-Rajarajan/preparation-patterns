package multithreading.classic;

import multithreading.classic.UnisexBathroom.Gender;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

import static multithreading.ConcurrencyTestKit.ThrowingRunnable;
import static multithreading.ConcurrencyTestKit.awaitBlocked;
import static multithreading.ConcurrencyTestKit.joinOrFail;
import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.startThread;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class UnisexBathroomTest {

    @Test(timeout = 10_000)
    public void useBathroom_mixedCrowd_neverMixesGendersNorExceedsCapacity() throws Exception {
        UnisexBathroom bathroom = new UnisexBathroom(3);
        AtomicInteger men = new AtomicInteger();
        AtomicInteger women = new AtomicInteger();
        AtomicBoolean violated = new AtomicBoolean();
        AtomicInteger visits = new AtomicInteger();

        List<ThrowingRunnable> people = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            Gender g = i % 2 == 0 ? Gender.MALE : Gender.FEMALE;
            AtomicInteger mine = g == Gender.MALE ? men : women;
            AtomicInteger other = g == Gender.MALE ? women : men;
            people.add(() -> {
                for (int v = 0; v < 20; v++) {
                    bathroom.useBathroom(g, () -> {
                        int inside = mine.incrementAndGet();
                        if (inside > 3 || other.get() > 0) violated.set(true);
                        Thread.yield();
                        mine.decrementAndGet();
                        visits.incrementAndGet();
                    });
                }
            });
        }
        Collections.shuffle(people);
        runConcurrently(people);

        assertFalse(violated.get());
        assertEquals(400, visits.get());
    }

    @Test(timeout = 5_000)
    public void useBathroom_otherGenderInside_blocksUntilEmpty() throws Exception {
        UnisexBathroom bathroom = new UnisexBathroom(3);
        CountDownLatch womanInside = new CountDownLatch(1);
        CountDownLatch womanMayLeave = new CountDownLatch(1);
        AtomicBoolean manEntered = new AtomicBoolean();

        Thread woman = startThread(() -> bathroom.useBathroom(Gender.FEMALE, () -> {
            womanInside.countDown();
            awaitQuietly(womanMayLeave);
        }));
        womanInside.await();
        Thread man = startThread(() -> bathroom.useBathroom(Gender.MALE, () -> manEntered.set(true)));
        awaitBlocked(man);
        assertFalse(manEntered.get());

        womanMayLeave.countDown();
        joinOrFail(woman);
        joinOrFail(man);
        assertTrue(manEntered.get());
    }

    @Test(timeout = 5_000)
    public void useBathroom_atCapacity_sameGenderWaits() throws Exception {
        UnisexBathroom bathroom = new UnisexBathroom(1);
        CountDownLatch firstInside = new CountDownLatch(1);
        CountDownLatch release = new CountDownLatch(1);
        Thread first = startThread(() -> bathroom.useBathroom(Gender.MALE, () -> {
            firstInside.countDown();
            awaitQuietly(release);
        }));
        firstInside.await();
        Thread second = startThread(() -> bathroom.useBathroom(Gender.MALE, () -> { }));
        awaitBlocked(second);
        release.countDown();
        joinOrFail(first);
        joinOrFail(second);
    }

    private static void awaitQuietly(CountDownLatch latch) {
        try {
            latch.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
