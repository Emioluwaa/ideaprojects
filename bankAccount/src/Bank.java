
import java.util.ArrayList;

public class Bank {

    private final String bankName;
    private final ArrayList<BankAccount> accounts;

    public Bank(String bankName) {
        this.bankName = bankName;
        this.accounts = new ArrayList<>();
    }

    public String getBankName() {
        return bankName;
    }

    public BankAccount createAccount(String accountHolder, String accountNumber, double initialBalance, int pin) {

        if (findAccount(accountNumber) != null) {
            throw new IllegalArgumentException("Account number already exists");
        }

        BankAccount account = new BankAccount(accountHolder, accountNumber, initialBalance, pin);

        accounts.add(account);

        return account;
    }

    public BankAccount findAccount(String accountNumber) {

        for (BankAccount account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }

        return null;
    }

    public void deposit(String accountNumber, double amount) {

        BankAccount account = findAccount(accountNumber);

        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }

        account.deposit(amount);
    }

    public void withdraw(String accountNumber, double amount, int pin) {

        BankAccount account = findAccount(accountNumber);

        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }

        if (!account.verifyPin(pin)) {
            throw new SecurityException("Incorrect PIN");
        }

        account.withdraw(amount);
    }

    public double checkBalance(String accountNumber, int pin) {

        BankAccount account = findAccount(accountNumber);

        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }

        if (!account.verifyPin(pin)) {
            throw new SecurityException("Incorrect PIN");
        }

        return account.getBalance();
    }

    public int getTotalAccounts() {
        return accounts.size();
    }
}
