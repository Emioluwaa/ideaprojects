import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankTest {
    @Test
    public void testThatICreateAccount_NumberOfAccountsIsOne() {
        Bank bank = new Bank();
        assertEquals(0, bank.numberOfAccounts());
        bank.createAccount("name");
        assertEquals(1, bank.numberOfAccounts());

    }

    @Test
    public void TestThatBankIsNewAndItHasAnAccount() {
        Bank bank = new Bank();

    }

}