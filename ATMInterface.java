import java.util.ArrayList;
import java.util.Scanner;

class BankAccount {
    private double balance;
    private String pin;
    private ArrayList<String> history;

    public BankAccount(double balance, String pin) {
        this.balance = balance;
        this.pin = pin;
        history = new ArrayList<>();
    }

    public boolean validatePin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    public void checkBalance() {
        System.out.println("\nCurrent Balance: ₹" + balance);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            history.add("Deposited ₹" + amount);
            System.out.println("\nDeposit Successful!");
            System.out.println("Current Balance: ₹" + balance);
        } else {
            System.out.println("\nInvalid Amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("\nInvalid Amount!");
        } else if (amount > balance) {
            System.out.println("\nInsufficient Balance!");
        } else {
            balance -= amount;
            history.add("Withdrawn ₹" + amount);
            System.out.println("\nWithdrawal Successful!");
            System.out.println("Current Balance: ₹" + balance);
        }
    }

    public void transfer(double amount) {
        if (amount <= 0) {
            System.out.println("\nInvalid Amount!");
        } else if (amount > balance) {
            System.out.println("\nInsufficient Balance!");
        } else {
            balance -= amount;
            history.add("Transferred ₹" + amount);
            System.out.println("\nTransfer Successful!");
            System.out.println("Current Balance: ₹" + balance);
        }
    }

    public void showHistory() {
        System.out.println("\n===== Transaction History =====");

        if (history.isEmpty()) {
            System.out.println("No Transactions Yet.");
        } else {
            for (String transaction : history) {
                System.out.println(transaction);
            }
        }
    }
}

public class ATMInterface {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount(10000, "1234");

        System.out.println("========== ATM INTERFACE ==========");

        System.out.print("\nEnter your PIN: ");
        String enteredPin = sc.nextLine();

        if (!account.validatePin(enteredPin)) {
            System.out.println("Invalid PIN!");
            return;
        }

        System.out.println("\nLogin Successful!");

        int choice;

        do {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Funds");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    account.checkBalance();
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ₹");
                    double deposit = sc.nextDouble();
                    account.deposit(deposit);
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ₹");
                    double withdraw = sc.nextDouble();
                    account.withdraw(withdraw);
                    break;

                case 4:
                    System.out.print("Enter transfer amount: ₹");
                    double transfer = sc.nextDouble();
                    account.transfer(transfer);
                    break;

                case 5:
                    account.showHistory();
                    break;

                case 6:
                    System.out.println("\nThank you for using the ATM Interface.");
                    break;

                default:
                    System.out.println("\nInvalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}