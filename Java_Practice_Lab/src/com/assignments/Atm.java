package com.assignments;


import java.util.List;
import java.util.Scanner;

public class Atm {

    private Account account;
    private Scanner scanner;

    private boolean cardBlocked = false;
    private int incorrectAttempts = 0;

    public Atm(Account account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("================================");
        System.out.println("   WELCOME TO ATM MANAGEMENT");
        System.out.println("================================");

        if (!authenticateCustomer()) {
            return;
        }

        showMenu();
    }

    private boolean authenticateCustomer() {
        while (incorrectAttempts < 3) {
            System.out.print("Enter your 4-digit PIN: ");
            String enteredPin = scanner.nextLine().trim();

            if (account.authenticate(enteredPin)) {
                incorrectAttempts = 0;

                System.out.println("\nLogin successful!");
                System.out.println("Welcome, "
                        + account.getAccountHolderName());
                System.out.println("Account Type: "
                        + account.getAccountType());

                return true;
            }

            incorrectAttempts++;

            int remainingAttempts = 3 - incorrectAttempts;

            if (remainingAttempts > 0) {
                System.out.println("Incorrect PIN. Attempts remaining: "
                        + remainingAttempts);
            } else {
                cardBlocked = true;
                System.out.println("Your ATM card is blocked.");
            }
        }

        return false;
    }

    private void showMenu() {
        int choice;

        do {
            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Deposit Money");
            System.out.println("4. Change PIN");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.println("==============================");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    checkBalance();
                    break;

                case 2:
                    withdrawMoney();
                    break;

                case 3:
                    depositMoney();
                    break;

                case 4:
                    changePin();
                    break;

                case 5:
                    showTransactionHistory();
                    break;

                case 6:
                    System.out.println("Thank you for using our ATM.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);
    }

    private void checkBalance() {
        System.out.printf("Current Balance: Rs. %.2f%n",
                account.getBalance());

        if (account instanceof CurrentAccount) {
            System.out.printf("Available Funds (including overdraft): Rs. %.2f%n",
                    account.getAvailableFunds());
        }
    }

    private void withdrawMoney() {
        double amount = readAmount("Enter withdrawal amount: ");

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        if (account.withdraw(amount)) {
            System.out.println("Withdrawal successful.");
            System.out.printf("Remaining Balance: Rs. %.2f%n",
                    account.getBalance());
        } else {
            System.out.println("Withdrawal failed.");
        }
    }

    private void depositMoney() {
        double amount = readAmount("Enter deposit amount: ");

        if (account.deposit(amount)) {
            System.out.println("Deposit successful.");
            System.out.printf("Updated Balance: Rs. %.2f%n",
                    account.getBalance());
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    private void changePin() {
        System.out.print("Enter current PIN: ");
        String oldPin = scanner.nextLine().trim();

        System.out.print("Enter new 4-digit PIN: ");
        String newPin = scanner.nextLine().trim();

        if (account.changePin(oldPin, newPin)) {
            System.out.println("PIN changed successfully.");
        } else {
            System.out.println(
                    "PIN change failed. Check your current PIN and new PIN.");
        }
    }

    private void showTransactionHistory() {
        List<Transaction> transactions = account.getTransactions();

        System.out.println("\n======= TRANSACTION HISTORY =======");

        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

    private int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private double readAmount(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                double amount = Double.parseDouble(input);

                if (!Double.isFinite(amount)) {
                    System.out.println("Please enter a finite amount.");
                    continue;
                }

                return amount;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }
}
