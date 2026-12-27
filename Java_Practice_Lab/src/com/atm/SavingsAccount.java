package com.atm;

public class SavingsAccount extends Account {

	public SavingsAccount(String accountNumber, String accountName, double balance, String pin) {
		super(accountNumber, accountName, balance, pin);
	}

	@Override
	public boolean withdraw(double amount) {
		if (amount<=0 || amount>5000 || amount>getBalance()) {
			return false;
		}
		deductBalance(amount);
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
