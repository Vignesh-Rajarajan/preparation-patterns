package multithreading.classic;

import org.junit.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

import static multithreading.ConcurrencyTestKit.awaitTrue;
import static multithreading.ConcurrencyTestKit.joinOrFail;
import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.startThread;
import static multithreading.ConcurrencyTestKit.times;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class BarberShopTest {

    @Test(timeout = 5_000)
    public void customerWalksIn_allChairsTaken_leavesImmediately() throws Exception {
        BarberShop shop = new BarberShop(2);           // no barber running: customers just wait
        Thread c1 = startThread(shop::customerWalksIn);
        Thread c2 = startThread(shop::customerWalksIn);
        awaitTrue("two customers should be seated", () -> shop.waitingCustomers() == 2);

        assertFalse(shop.customerWalksIn());           // third finds no chair

        c1.interrupt();
        c2.interrupt();
        joinOrFail(c1);
        joinOrFail(c2);
    }

    @Test(timeout = 5_000)
    public void customerWalksIn_barberAvailable_getsHaircut() throws Exception {
        BarberShop shop = new BarberShop(3);
        AtomicInteger cuts = new AtomicInteger();
        Thread barber = startThread(() -> shop.runBarber(cuts::incrementAndGet));

        assertTrue(shop.customerWalksIn());
        assertEquals(1, cuts.get());

        barber.interrupt();
        joinOrFail(barber);
    }

    @Test(timeout = 10_000)
    public void manyCustomers_servedPlusTurnedAwayEqualsArrivals() throws Exception {
        BarberShop shop = new BarberShop(3);
        AtomicInteger cuts = new AtomicInteger();
        CountDownLatch barberMayStart = new CountDownLatch(1);
        Thread barber = startThread(() -> {
            barberMayStart.await();
            shop.runBarber(() -> {
                cuts.incrementAndGet();
                Thread.yield();
            });
        });
        AtomicInteger served = new AtomicInteger();
        AtomicInteger turnedAway = new AtomicInteger();

        barberMayStart.countDown();
        runConcurrently(times(30, () -> {
            if (shop.customerWalksIn()) served.incrementAndGet();
            else turnedAway.incrementAndGet();
        }));

        assertEquals(30, served.get() + turnedAway.get());
        assertEquals(served.get(), cuts.get());
        assertTrue(served.get() >= 1);
        assertEquals(0, shop.waitingCustomers());
        barber.interrupt();
        joinOrFail(barber);
    }
}
