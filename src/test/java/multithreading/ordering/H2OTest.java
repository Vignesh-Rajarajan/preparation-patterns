package multithreading.ordering;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static multithreading.ConcurrencyTestKit.ThrowingRunnable;
import static multithreading.ConcurrencyTestKit.awaitBlocked;
import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.startThread;
import static org.junit.Assert.assertEquals;

public class H2OTest {

    @Test(timeout = 10_000)
    public void manyAtoms_concurrently_everyGroupOfThreeIsTwoHOneO() throws Exception {
        int molecules = 200;
        H2O h2o = new H2O();
        StringBuffer out = new StringBuffer();
        List<ThrowingRunnable> tasks = new ArrayList<>();
        for (int i = 0; i < molecules; i++) {
            tasks.add(() -> h2o.oxygen(() -> out.append('O')));
            tasks.add(() -> h2o.hydrogen(() -> out.append('H')));
            tasks.add(() -> h2o.hydrogen(() -> out.append('H')));
        }
        Collections.shuffle(tasks);
        runConcurrently(tasks);

        assertEquals(molecules * 3, out.length());
        for (int i = 0; i < out.length(); i += 3) {
            String group = out.substring(i, i + 3);
            assertEquals("group " + group, 2, group.chars().filter(c -> c == 'H').count());
        }
    }

    @Test(timeout = 5_000)
    public void thirdHydrogen_beforeOxygen_blocks() throws Exception {
        H2O h2o = new H2O();
        StringBuffer out = new StringBuffer();
        h2o.hydrogen(() -> out.append('H'));
        h2o.hydrogen(() -> out.append('H'));
        Thread third = startThread(() -> h2o.hydrogen(() -> out.append('H')));
        awaitBlocked(third);
        assertEquals("HH", out.toString());

        h2o.oxygen(() -> out.append('O'));
        third.join();
        assertEquals("HHOH", out.toString());
    }

    @Test(timeout = 5_000)
    public void oxygen_withOneHydrogen_blocks() throws Exception {
        H2O h2o = new H2O();
        StringBuffer out = new StringBuffer();
        h2o.hydrogen(() -> out.append('H'));
        Thread oxygen = startThread(() -> h2o.oxygen(() -> out.append('O')));
        awaitBlocked(oxygen);
        assertEquals("H", out.toString());
        h2o.hydrogen(() -> out.append('H'));
        oxygen.join();
        assertEquals("HHO", out.toString());
    }
}
