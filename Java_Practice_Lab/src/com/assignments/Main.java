package com.assignments;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose Account Type:");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.print("Enter choice: ");

        String choice = scanner.nextLine().trim();

        Account account;

        switch (choice) {
            case "1":
                account = new SavingsAccount(
                        "SA1001",
                        "Customer",
                        10000.00,
                        "1234"
                );
                break;

            case "2":
                account = new CurrentAccount(
                        "CA1001",
                        "Customer",
                        10000.00,
                        "1234"
                );
                break;

            default:
                System.out.println("Invalid account type.");
                scanner.close();
                return;
        }

        Atm atm = new Atm(account);
        atm.start();

        scanner.close();
    }
}
