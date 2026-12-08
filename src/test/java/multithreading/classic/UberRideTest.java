package multithreading.classic;

import multithreading.classic.UberRide.Party;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static multithreading.ConcurrencyTestKit.ThrowingRunnable;
import static multithreading.ConcurrencyTestKit.awaitBlocked;
import static multithreading.ConcurrencyTestKit.repeat;
import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.startThread;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class UberRideTest {

    @Test(timeout = 20_000)
    public void seat_mixedRiders_everyCarIsValidAndEveryoneRides() throws Exception {
        repeat(30, () -> {
            List<List<Party>> cars = Collections.synchronizedList(new ArrayList<>());
            UberRide uber = new UberRide(cars::add);
            List<ThrowingRunnable> riders = new ArrayList<>();
            for (int i = 0; i < 10; i++) riders.add(uber::seatDemocrat);
            for (int i = 0; i < 14; i++) riders.add(uber::seatRepublican);
            Collections.shuffle(riders);

            runConcurrently(riders);

            assertEquals(6, cars.size());
            for (List<Party> car : cars) {
                long dems = car.stream().filter(p -> p == Party.DEMOCRAT).count();
                assertEquals(4, car.size());
                assertTrue("invalid car " + car, dems == 0 || dems == 2 || dems == 4);
            }
        });
    }

    @Test(timeout = 5_000)
    public void seat_fourDemocrats_departAsOneCar() throws Exception {
        List<List<Party>> cars = Collections.synchronizedList(new ArrayList<>());
        UberRide uber = new UberRide(cars::add);
        runConcurrently(uber::seatDemocrat, uber::seatDemocrat, uber::seatDemocrat, uber::seatDemocrat);
        assertEquals(List.of(List.of(Party.DEMOCRAT, Party.DEMOCRAT, Party.DEMOCRAT, Party.DEMOCRAT)), cars);
    }

    @Test(timeout = 5_000)
    public void seat_threeDemocratsOneRepublican_nobodyLeaves() throws Exception {
        List<List<Party>> cars = Collections.synchronizedList(new ArrayList<>());
        UberRide uber = new UberRide(cars::add);
        Thread[] riders = {
                startThread(uber::seatDemocrat), startThread(uber::seatDemocrat),
                startThread(uber::seatDemocrat), startThread(uber::seatRepublican)};
        for (Thread t : riders) awaitBlocked(t);
        assertTrue("3+1 must never depart", cars.isEmpty());
        for (Thread t : riders) t.interrupt();
    }
}
