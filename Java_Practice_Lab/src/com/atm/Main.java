
package com.atm;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Account savingsAccount = new SavingsAccount(
                "ACC101", "Ravi", 10000, "1234"
        );

        Account currentAccount = new CurrentAccount(
                "ACC102", "Priya", 20000, "5678"
        );

        System.out.println("===== SELECT ACCOUNT =====");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.print("Choose account: ");

        int choice = scanner.nextInt();

        Account selectedAccount;

        switch (choice) {
            case 1:
                selectedAccount = savingsAccount;
                break;

            case 2:
                selectedAccount = currentAccount;
                break;

            default:
                System.out.println("Invalid account selection!");
                scanner.close();
                return;
        }

        ATM atm = new ATM(selectedAccount);
        atm.start();

        scanner.close();
    }
}

