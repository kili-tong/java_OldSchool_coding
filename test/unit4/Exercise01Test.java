package unit4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class Exercise01Test {

    private static final double DELTA = 0.001;

    @Test
    void constructor_stores_owner_and_initial_balance() {
        Exercise01 account = new Exercise01("张三", 100);
        assertEquals("张三", account.getOwner());
        assertEquals(100, account.getBalance(), DELTA);
    }

    @Test
    void deposit_increases_balance() {
        Exercise01 account = new Exercise01("张三", 100);
        account.deposit(50.5);
        assertEquals(150.5, account.getBalance(), DELTA);
    }

    @Test
    void withdraw_decreases_balance() {
        Exercise01 account = new Exercise01("张三", 100);
        account.withdraw(40);
        assertEquals(60, account.getBalance(), DELTA);
    }

    @Test
    void withdraw_more_than_balance_throws_illegal_state() {
        Exercise01 account = new Exercise01("张三", 100);
        assertThrows(IllegalStateException.class, () -> account.withdraw(101));
    }

    @Test
    void deposit_zero_or_negative_throws() {
        Exercise01 account = new Exercise01("张三", 100);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-1));
    }

    @Test
    void withdraw_zero_or_negative_throws() {
        Exercise01 account = new Exercise01("张三", 100);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(0));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-5));
    }

    @Test
    void negative_initial_balance_throws() {
        assertThrows(IllegalArgumentException.class, () -> new Exercise01("张三", -1));
    }

    @Test
    void blank_owner_throws() {
        assertThrows(IllegalArgumentException.class, () -> new Exercise01(null, 100));
        assertThrows(IllegalArgumentException.class, () -> new Exercise01("  ", 100));
    }

    @Test
    void failed_withdraw_does_not_change_balance() {
        Exercise01 account = new Exercise01("张三", 100);
        assertThrows(IllegalStateException.class, () -> account.withdraw(500));
        assertEquals(100, account.getBalance(), DELTA);
    }
}
