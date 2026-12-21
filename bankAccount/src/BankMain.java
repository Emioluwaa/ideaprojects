import java.util.Scanner;

public class BankMain {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Bank bank = new Bank("Catalyst Bank");

        int choice = 0;

        String prompt = """
                =================================
                    WELCOME TO CATALYST BANK
                =================================
                1. Create Account
                2. Deposit
                3. Withdraw
                4. Check Balance
                5. Find Account
                6. Total Accounts
                7. Exit
                =================================
                """;

        while (choice != 7) {

            System.out.println(prompt);

            choice = readInt(input, "Enter your choice: ");

            switch (choice) {

                case 1 -> {
                    String name = readText(input, "Enter Account Holder Name: ");
                    String accountNumber = readText(input, "Enter Account Number: ");
                    double balance = readDouble(input, "Enter Initial Deposit: ");
                    int pin = readInt(input, "Create a four-digit PIN: ");

                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty.");
                    } else if (accountNumber.isEmpty()) {
                        System.out.println("Account number cannot be empty.");
                    } else if (bank.findAccount(accountNumber) != null) {
                        System.out.println("Account already exists.");
                    } else if (balance < 0) {
                        System.out.println("Balance cannot be negative.");
                    } else if (pin < 1000 || pin > 9999) {
                        System.out.println("PIN must be four digits.");
                    } else {
                        bank.createAccount(name, accountNumber, balance, pin);
                        System.out.println("Account created successfully!");
                    }
                }

                case 2 -> {
                    String accountNumber = readText(input, "Enter Account Number: ");
                    double amount = readDouble(input, "Enter Deposit Amount: ");

                    BankAccount account = bank.findAccount(accountNumber);

                    if (account == null) {
                        System.out.println("Account not found.");
                    } else if (amount <= 0) {
                        System.out.println("Deposit amount must be positive.");
                    } else {
                        bank.deposit(accountNumber, amount);
                        System.out.println("Deposit successful!");
                        System.out.println("New Balance: " + account.getBalance());
                    }
                }

                case 3 -> {
                    String accountNumber = readText(input, "Enter Account Number: ");
                    double amount = readDouble(input, "Enter Withdrawal Amount: ");
                    int pin = readInt(input, "Enter your PIN: ");

                    BankAccount account = bank.findAccount(accountNumber);

                    if (account == null) {
                        System.out.println("Account not found.");
                    } else if (!account.verifyPin(pin)) {
                        System.out.println("Incorrect PIN.");
                    } else if (amount <= 0) {
                        System.out.println("Withdrawal amount must be positive.");
                    } else if (amount > account.getBalance()) {
                        System.out.println("Insufficient funds.");
                    } else {
                        bank.withdraw(accountNumber, amount, pin);
                        System.out.println("Withdrawal successful!");
                        System.out.println("Remaining Balance: " + account.getBalance());
                    }
                }

                case 4 -> {
                    String accountNumber = readText(input, "Enter Account Number: ");
                    int pin = readInt(input, "Enter your PIN: ");

                    BankAccount account = bank.findAccount(accountNumber);

                    if (account == null) {
                        System.out.println("Account not found.");
                    } else if (!account.verifyPin(pin)) {
                        System.out.println("Incorrect PIN.");
                    } else {
                        System.out.println("Your Balance is: " + bank.checkBalance(accountNumber, pin));
                    }
                }

                case 5 -> {
                    String accountNumber = readText(input, "Enter Account Number: ");

                    BankAccount account = bank.findAccount(accountNumber);

                    if (account != null) {
                        System.out.println("Account Holder: " + account.getAccountHolder());
                        System.out.println("Account Number: " + account.getAccountNumber());
                    } else {
                        System.out.println("Account not found.");
                    }
                }

                case 6 -> System.out.println("Total Accounts: " + bank.getTotalAccounts());

                case 7 -> System.out.println("Thank you for banking with Catalyst Bank!");

                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static int readInt(Scanner input, String message) {

        System.out.print(message);

        while (!input.hasNextInt()) {
            System.out.println("Please enter a valid whole number.");
            input.nextLine();
            System.out.print(message);
        }

        int value = input.nextInt();
        input.nextLine();

        return value;
    }

    public static double readDouble(Scanner input, String message) {

        System.out.print(message);

        while (!input.hasNextDouble()) {
            System.out.println("Please enter a valid amount.");
            input.nextLine();
            System.out.print(message);
        }

        double value = input.nextDouble();
        input.nextLine();

        return value;
    }

    public static String readText(Scanner input, String message) {

        System.out.print(message);

        return input.nextLine();
    }
}
