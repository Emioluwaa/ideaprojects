import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class BankTest {
    @Test
    public void testThatICreateAccount_NumberOfAccountsIsOne() {
        Bank bank = new Bank();
        Assertions.assertEquals(0, bank.numberOfAccounts());
        bank.createAccount("name");
        Assertions.assertEquals(1, bank.numberOfAccounts());

    }
}