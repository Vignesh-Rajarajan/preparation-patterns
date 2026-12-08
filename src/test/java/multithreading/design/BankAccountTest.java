package multithreading.design;

import org.junit.Test;

import java.util.concurrent.TimeUnit;

import static multithreading.ConcurrencyTestKit.awaitBlocked;
import static multithreading.ConcurrencyTestKit.joinOrFail;
import static multithreading.ConcurrencyTestKit.runConcurrently;
import static multithreading.ConcurrencyTestKit.startThread;
import static multithreading.ConcurrencyTestKit.times;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

public class BankAccountTest {

    @Test
    public void deposit_increasesBalance() {
        BankAccount acct = new BankAccount(10);
        acct.deposit(5);
        assertEquals(15, acct.balance());
    }

    @Test(timeout = 5_000)
    public void withdraw_sufficientFunds_decreasesBalance() throws Exception {
        BankAccount acct = new BankAccount(10);
        acct.withdraw(4);
        assertEquals(6, acct.balance());
    }

    @Test(timeout = 5_000)
    public void withdraw_insufficientFunds_blocksUntilDeposit() throws Exception {
        BankAccount acct = new BankAccount(0);
        Thread w = startThread(() -> acct.withdraw(50));
        awaitBlocked(w);
        acct.deposit(30);
        awaitBlocked(w);                 // still not enough
        acct.deposit(30);
        joinOrFail(w);
        assertEquals(10, acct.balance());
    }

    @Test(timeout = 5_000)
    public void tryWithdraw_insufficientPastTimeout_returnsFalseAndLeavesBalance() throws Exception {
        BankAccount acct = new BankAccount(5);
        assertFalse(acct.tryWithdraw(10, 30, TimeUnit.MILLISECONDS));
        assertEquals(5, acct.balance());
    }

    @Test(timeout = 10_000)
    public void concurrentDepositsAndWithdrawals_balanceIsExact() throws Exception {
        BankAccount acct = new BankAccount(0);
        runConcurrently(
                () -> { for (int i = 0; i < 1_000; i++) acct.deposit(2); },
                () -> { for (int i = 0; i < 1_000; i++) acct.deposit(1); },
                () -> { for (int i = 0; i < 1_000; i++) acct.withdraw(1); },
                () -> { for (int i = 0; i < 1_000; i++) acct.withdraw(1); });
        assertEquals(1_000, acct.balance());
    }

    @Test(expected = IllegalArgumentException.class)
    public void deposit_nonPositive_throws() {
        new BankAccount(0).deposit(0);
    }
}
