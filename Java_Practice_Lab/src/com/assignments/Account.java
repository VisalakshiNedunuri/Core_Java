package com.assignments;


import java.util.ArrayList;
import java.util.List;

public abstract class Account {

    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private String pin;

    private List<Transaction> transactions = new ArrayList<>();

    public Account(String accountNumber, String accountHolderName,
                   double balance, String pin) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.pin = pin;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public boolean authenticate(String enteredPin) {
        return pin.equals(enteredPin);
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!authenticate(oldPin)) {
            return false;
        }

        if (newPin == null || !newPin.matches("\\d{4}")) {
            return false;
        }

        if (oldPin.equals(newPin)) {
            return false;
        }

        pin = newPin;
        return true;
    }

    public boolean deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        balance += amount;

        transactions.add(new Transaction("Deposit", amount, balance));
        return true;
    }

    protected void deductBalance(double amount) {
        balance -= amount;
    }

    protected void addTransaction(String type, double amount) {
        transactions.add(new Transaction(type, amount, balance));
    }

    public List<Transaction> getTransactions() {
        return new ArrayList<>(transactions);
    }

    public abstract boolean withdraw(double amount);

    public abstract String getAccountType();

    public abstract double getAvailableFunds();
}
