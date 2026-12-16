
public class Bank {
    private int numberOfAccounts;

    public int numberOfAccounts() {
        return numberOfAccounts;
    }

    public void createAccount(String name) {
        numberOfAccounts++;
    }
}

