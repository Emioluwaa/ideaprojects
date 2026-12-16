
public class bankAccount {

    private final String accountNumber;
    private double balance;
    private int pin;

    public bankAccount(String accountHolder, String accountNumber, double initialBalance, int pin) {
        this.accountNumber = accountNumber;

        if (initialBalance < 0) {
            this.balance = 0;
        } else {
            this.balance = initialBalance;
        }

        setPin(pin);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }

        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }

        if (amount > balance) {
            throw new IllegalStateException("Insufficient funds");
        }

        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }

    public void setPin(int pin) {
        if (pin < 1000 || pin > 9999) {
            throw new IllegalArgumentException("PIN must contain exactly four digits");
        }

        this.pin = pin;
    }

    public boolean verifyPin(int pin) {
        return this.pin == pin;
    }

    public void changePin(int oldPin, int newPin) {
        if (!verifyPin(oldPin)) {
            throw new IllegalArgumentException("Incorrect old PIN");
        }

        setPin(newPin);
    }
}
