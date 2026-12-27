package com.atm;

import java.util.Scanner;

public class ATM {
	private Scanner sc=new Scanner(System.in);
	private Account account;
	
	public ATM(Account account) {
		this.account=account;
	}
	
	private boolean authenticate() {
		System.out.println("Enter your PIN: ");
		String enteredPin=sc.nextLine();
		return account.validatePin(enteredPin);
	}
	
	public void start() {
		boolean authenticated=authenticate();
		
		if(authenticated) {
			System.out.println("Login Successful!!!");
			
			int choice;
			
			do {
				showMenu();
				choice =sc.nextInt();
				
				switch(choice) {
				  
				case 1:
					System.out.println("Current Balance: "+account.getBalance());
					break;
				
				case 2:
					System.out.println("Enter deposit amount: ");
					double depositAmount=sc.nextDouble();
					
					account.deposit(depositAmount);
					
					System.out.println("Deposit Completed.");
					System.out.println("Current Balance: "+account.getBalance());
					break;
					
				case 3:
					System.out.println("Enter Withdrawal amount: ");
					double withdrawAmount=sc.nextDouble();
					
					boolean success=account.withdraw(withdrawAmount);
					
					if(success) {
						System.out.println("Withdrawal Successful.");
						System.out.println("Current Balance: "+account.getBalance());
					}else {
						System.out.println("Withdrawal Failed!! Check the amount or available funds");
					}
					break;
				case 4:
					System.out.println("\n===== Transaction History ======");
					
					if(account.getTransactions().isEmpty()) {
						System.out.println("No Transactions Found");
					}else {
						for(Transaction transaction :account.getTransactions()) {
							System.out.println(transaction);
						}
					}
					break;
					
				case 5:
					System.out.println("Enter current PIN: ");
					String oldPin=sc.next();
					
					System.out.println("Enter new PIN:");
					String newPin=sc.next();
					
					boolean pinChanged=account.changePin(oldPin, newPin);
					
					if(pinChanged) {
						System.out.println("PIN changed successfully");
					}else {
						System.out.println("Incorrect current PIN. PIN not changed");
					}
					break;
				case 6:
					System.out.println("Thank your for using our ATM!!!!!!");
					break;
					
				default:
						System.out.println("Invalid option");
						break;
				}
				
			}while(choice != 6);
		}else {
			System.out.println("XXXXXXXXX Incorrect PIN XXXXXXXXXXX");
		}
	}
	
	private void showMenu() {
		System.out.println("\n==========ATM MENU=============");
		System.out.println("1.Check Balance");
		System.out.println("2.Deposit");
		System.out.println("3.Withdraw");
		System.out.println("4.View Transactions");
		System.out.println("5.Change PIN");
		System.out.println("6.Exit");
		System.out.println("Choose your option: ");
	}

}
