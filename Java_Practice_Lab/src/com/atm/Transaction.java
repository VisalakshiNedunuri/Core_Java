package com.atm;

import java.time.LocalDateTime;

public class Transaction {
	private String type;
	private double amount;
	private double balanceAfter;
	private LocalDateTime dateTime;
	
	public Transaction(String type, double amount, double balanceAfter) {
		super();
		this.type = type;
		this.amount = amount;
		this.balanceAfter = balanceAfter;
		this.dateTime = LocalDateTime.now();
	}

	public String getType() {
		return type;
	}

	public double getAmount() {
		return amount;
	}

	public double getBalanceAfter() {
		return balanceAfter;
	}

	public LocalDateTime getDateTime() {
		return dateTime;
	}
	
	@Override
	public String toString() {
		return "Type: "+type+", Amount: "+amount+", Balance After: "+balanceAfter+", Date & Time: "+ dateTime.format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
	}
	
	
	
	
}
