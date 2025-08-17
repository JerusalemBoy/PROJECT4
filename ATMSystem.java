import java.util.ArrayList;
import java.util.Scanner;

class BankAccount {
    private String name;
    private int pin;
    private double balance;
    private ArrayList<String> transactionHistory; // store transactions

    // Constructor
    public BankAccount(String name, int pin, double balance) {
        this.name = name;
        this.pin = pin;
        this.balance = balance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with balance: $" + balance);
    }

    public int getPin() {
        return pin;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    // Print mini-receipt
    private void printReceipt(String action, double amount) {
        System.out.println("\n🧾 --- Transaction Receipt ---");
        System.out.println("Account Holder: " + name);
        System.out.println("Transaction: " + action);
        if (amount >= 0) System.out.println("Amount: $" + amount);
        System.out.println("Current Balance: $" + balance);
        System.out.println("-----------------------------\n");
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            String record = "Deposited: $" + amount + " | Balance: $" + balance;
            transactionHistory.add(record);
            System.out.println("✅ " + record);
            printReceipt("Deposit", amount);
        } else {
            System.out.println("❌ Invalid amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            String record = "Withdrawn: $" + amount + " | Balance: $" + balance;
            transactionHistory.add(record);
            System.out.println("✅ " + record);
            printReceipt("Withdrawal", amount);
        } else if (amount > balance) {
            System.out.println("❌ Insufficient funds!");
        } else {
            System.out.println("❌ Invalid amount!");
        }
    }

    public void checkBalance() {
        String record = "Checked Balance: $" + balance;
        transactionHistory.add(record);
        System.out.println("💰 " + record);
        printReceipt("Balance Check", -1);
    }

    public void printTransactionHistory() {
        System.out.println("\n📜 Transaction History for " + name + ":");
        for (String record : transactionHistory) {
            System.out.println("- " + record);
        }
    }
}

public class ATMSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create multiple accounts
        BankAccount[] accounts = {
            new BankAccount("Richard Joel", 1234, 500.0),
            new BankAccount("Alice Smith", 5678, 1000.0),
            new BankAccount("Michael Brown", 4321, 750.0)
        };

        BankAccount loggedInAccount = null;
        int attempts = 0;

        // Authentication
        while (attempts < 3 && loggedInAccount == null) {
            System.out.print("Enter your 4-digit PIN: ");
            int enteredPin = sc.nextInt();

            for (BankAccount account : accounts) {
                if (account.getPin() == enteredPin) {
                    loggedInAccount = account;
                    break;
                }
            }

            if (loggedInAccount == null) {
                attempts++;
                System.out.println("❌ Incorrect PIN! Attempts left: " + (3 - attempts));
            }
        }

        if (loggedInAccount == null) {
            System.out.println("🚫 Too many failed attempts. Card blocked!");
            sc.close();
            return;
        }

        System.out.println("\n✅ Login successful! Welcome, " + loggedInAccount.getName() + " 🎉");

        int choice;
        do {
            System.out.println("\n====== ATM Menu ======");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    loggedInAccount.checkBalance();
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double deposit = sc.nextDouble();
                    loggedInAccount.deposit(deposit);
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withdraw = sc.nextDouble();
                    loggedInAccount.withdraw(withdraw);
                    break;

                case 4:
                    loggedInAccount.printTransactionHistory();
                    break;

                case 5:
                    System.out.println("👋 Goodbye " + loggedInAccount.getName() + "! Thank you for using our ATM.");
                    break;

                default:
                    System.out.println("❌ Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}
