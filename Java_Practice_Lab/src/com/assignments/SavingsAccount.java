package com.assignments;


public class SavingsAccount extends Account {

    private static final double WITHDRAWAL_LIMIT = 5000.00;

    public SavingsAccount(String accountNumber, String accountHolderName,
                          double balance, String pin) {
        super(accountNumber, accountHolderName, balance, pin);
    }

    @Override
    public boolean withdraw(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        if (amount > WITHDRAWAL_LIMIT) {
            System.out.println("Maximum withdrawal per transaction is Rs. 5000.");
            return false;
        }

        if (amount > getBalance()) {
            System.out.println("Insufficient balance.");
            return false;
        }

        deductBalance(amount);
        addTransaction("Withdrawal", amount);

        return true;
    }

    @Override
    public String getAccountType() {
        return "Savings Account";
    }

    @Override
    public double getAvailableFunds() {
        return getBalance();
    }
}
