package com.assignments;

public class CurrentAccount extends Account {

    private static final double OVERDRAFT_LIMIT = 10000.00;

    public CurrentAccount(String accountNumber, String accountHolderName,
                          double balance, String pin) {
        super(accountNumber, accountHolderName, balance, pin);
    }

    @Override
    public boolean withdraw(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        if (amount > getAvailableFunds()) {
            System.out.println("Amount exceeds available funds and overdraft limit.");
            return false;
        }

        deductBalance(amount);
        addTransaction("Withdrawal", amount);

        return true;
    }

    @Override
    public String getAccountType() {
        return "Current Account";
    }

    @Override
    public double getAvailableFunds() {
        return Math.max(0, getBalance() + OVERDRAFT_LIMIT);
    }
}
