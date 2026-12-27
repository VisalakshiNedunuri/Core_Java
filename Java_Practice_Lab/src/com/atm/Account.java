package com.atm;

import java.util.ArrayList;

public abstract class Account {
	
	private String accountNumber;
	private String accountName;
	private double balance;
	private String pin;
	
	private ArrayList<Transaction> transactions = new ArrayList<>();

	
	public Account(String accountNumber, String accountName, double balance, String pin) {
		super();
		this.accountNumber = accountNumber;
		this.accountName = accountName;
		this.balance = balance;
		this.pin = pin;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public String getAccountName() {
		return accountName;
	}

	public double getBalance() {
		return balance;
	}
	
	
	public boolean validatePin(String enteredPin) {
        return pin.equals(enteredPin);
    }
	
	public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            recordTransaction("Deposit", amount);
        }
    }
	

    public boolean changePin(String oldPin, String newPin) {

        if (validatePin(oldPin)) {
            pin = newPin;
            return true;
        }
        return false;
    }
    

    public abstract boolean withdraw(double amount);
    

    protected void deductBalance(double amount) {
        balance = balance - amount;
        recordTransaction("Withdrawal", amount);
    }
    

    public abstract String getAccountType();
    

    public abstract double getAvailableFunds();
    
    protected void recordTransaction(String type,double amount) {
    	Transaction transaction=new Transaction(type,amount,balance);
    	transactions.add(transaction);
    }
    
    public ArrayList<Transaction> getTransactions(){
    	return transactions;
    }
    


}
