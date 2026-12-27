package com.atm;

public class CurrentAccount extends Account {
	

    private static final double OVERDRAFT_LIMIT = 10000;


	public CurrentAccount(String accountNumber, String accountName, double balance, String pin) {
		super(accountNumber, accountName, balance, pin);
	}

	@Override
	public boolean withdraw(double amount) {
		
		if(amount<=0 || amount>getAvailableFunds()) {
		    return false;
		}
		
		deductBalance(amount);
		return true;
	}

	@Override
	public String getAccountType() {
		return "Current Account" ;
	}

	@Override
	public double getAvailableFunds() {
		return getBalance()+ OVERDRAFT_LIMIT;
	}
	

}
