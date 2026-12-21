
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class BankTest {

    private Bank bank;

    @Before
    public void setUp() {
        bank = new Bank("Friendly Neighborhood Bank");

        bank.createAccount("Samuel Adelabu", "0123456789", 5000.00, 1234);
        bank.createAccount("John Michael", "0987654321", 10000.00, 5678);
    }

    @Test
    public void testBankCreation() {
        assertEquals("Friendly Neighborhood Bank", bank.getBankName());
    }

    @Test
    public void testCreateAccount() {
        BankAccount account = bank.createAccount(
                "Peter James", "0112233445", 3000.00, 4321
        );

        assertNotNull(account);
        assertEquals("Peter James", account.getAccountHolder());
        assertEquals("0112233445", account.getAccountNumber());
    }

    @Test
    public void testFindAccount() {
        BankAccount account = bank.findAccount("0123456789");

        assertNotNull(account);
        assertEquals("Samuel Adelabu", account.getAccountHolder());
    }

    @Test
    public void testFindAccountWithInvalidNumber() {
        assertNull(bank.findAccount("1111111111"));
    }

    @Test
    public void testTotalAccounts() {
        assertEquals(2, bank.getTotalAccounts());
    }

    @Test
    public void testDeposit() {
        bank.deposit("0123456789", 2000.00);

        assertEquals(7000.00, bank.checkBalance("0123456789", 1234), 0.01);
    }

    @Test
    public void testWithdraw() {
        bank.withdraw("0123456789", 1000.00, 1234);

        assertEquals(4000.00, bank.checkBalance("0123456789", 1234), 0.01);
    }

    @Test
    public void testCheckBalance() {
        assertEquals(5000.00, bank.checkBalance("0123456789", 1234), 0.01);
    }

    @Test
    public void testWithdrawWithIncorrectPin() {
        try {
            bank.withdraw("0123456789", 1000.00, 9999);
            fail("Expected SecurityException");
        } catch (SecurityException e) {
            assertEquals("Incorrect PIN", e.getMessage());
        }
    }

    @Test
    public void testCheckBalanceWithIncorrectPin() {
        try {
            bank.checkBalance("0123456789", 1234 + 1);
            fail("Expected SecurityException");
        } catch (SecurityException e) {
            assertEquals("Incorrect PIN", e.getMessage());
        }
    }

    @Test
    public void testDepositIntoInvalidAccount() {
        try {
            bank.deposit("1111111111", 1000.00);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("Account not found", e.getMessage());
        }
    }

    @Test
    public void testWithdrawFromInvalidAccount() {
        try {
            bank.withdraw("1111111111", 1000.00, 1234);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("Account not found", e.getMessage());
        }
    }

    @Test
    public void testCreateDuplicateAccount() {
        try {
            bank.createAccount("Another Person", "0123456789", 2000.00, 1111);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("Account number already exists", e.getMessage());
        }
    }
}
