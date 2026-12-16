import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class bankAccountTest {

    private bankAccount account;

    @Before
    public void setUp() {

        account = new bankAccount("Samuel Adelabu", "0123456789", 5000.00, 1234);
    }

    @Test
    public void testThatInitialBalanceIsZero() {
        bankAccount newAccount = new bankAccount("Test User", "1112223334", 0, 1234);
        assertEquals(0.00, newAccount.getBalance(), 0.001);
    }

    @Test
    public void testThatBankDepositIsValid() {
        account.deposit(1500);
        assertEquals(6500.00, account.getBalance(), 0.001);
    }

    @Test
    public void testWithdrawFromAccountBalance() {
        bankAccount myAccount = new bankAccount("Samuel Adelabu", "0123456789", 0, 1234);

        myAccount.deposit(5000);
        assertEquals(5000, myAccount.getBalance(), 0.001);

        myAccount.withdraw(2000);
        assertEquals(3000, myAccount.getBalance(), 0.001);
    }

    @Test
    public void testThatWithdrawMultipleTimesAsLongAsThereIsEnoughMoney() {
        bankAccount myAccount = new bankAccount("Samuel Adelabu", "0123456789", 0, 1234);

        myAccount.deposit(10000);
        myAccount.withdraw(2000);
        myAccount.withdraw(3000);

        assertEquals(5000, myAccount.getBalance(), 0.001);
    }

    @Test
    public void cannotWithdrawNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-2000));
    }

    @Test
    public void cannotWithdrawMoreThanBalance() {
        assertThrows(IllegalStateException.class, () -> account.withdraw(7000));
    }

    @Test
    public void cannotDepositNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-2000));
    }

    @Test
    public void pinCanBeSetAndVerified() {
        bankAccount myAccount = new bankAccount("Samuel Adelabu", "0123456789", 0, 1234);

        myAccount.setPin(5678);

        assertTrue(myAccount.verifyPin(5678));
        assertFalse(myAccount.verifyPin(1234));
        assertFalse(myAccount.verifyPin(9999));
    }

    @Test
    public void cannotSetPinWithLessThanFourDigits() {
        assertThrows(IllegalArgumentException.class, () -> account.setPin(123));
    }

    @Test
    public void cannotSetPinWithMoreThanFourDigits() {

        assertThrows(IllegalArgumentException.class, () -> account.setPin(12345));
    }

    @Test
    public void ownerCanChangePin() {
        bankAccount myAccount = new bankAccount("Samuel Adelabu", "0123456789", 0, 1234);

        myAccount.changePin(1234, 5678);

        assertTrue(myAccount.verifyPin(5678));
        assertFalse(myAccount.verifyPin(1234));
    }

    @Test
    public void cannotChangePinWithWrongOldPin() {

        assertThrows(IllegalArgumentException.class, () -> {
        account.changePin(9999, 5678);
        });
    }

    @Test
    public void cannotChangePinToInvalidNewPin() {

        assertThrows(IllegalArgumentException.class, () -> {
            account.changePin(1234, 123);

        });
    }
}