package com.oopsPractice;

//2.Create an abstract class Bank.
//Requirements:
//Create an abstract method getRateOfInterest().
//Create a normal method displayBankName().
//Create two child classes: SBI and HDFC.
//Override the abstract method in both classes.
public abstract class Bank {
	abstract void getRateOfInterest();
		
	void displayBankName() {
		System.out.println("This is normal method in abstract class");
	}
	
	public static void main(String[] args) {
//		Bank b=new Bank(); -->Cannot instantiate the type Bank
		
	    Bank b1 = new SBI();
	    b1.displayBankName();
	    b1.getRateOfInterest();

	    Bank b2 = new HDFC();
	    b2.displayBankName();
	    b2.getRateOfInterest();
	}

}
class SBI extends Bank{

	@Override
	void getRateOfInterest() {
		System.out.println("abstract method in abstract class override by normal class sbi ");
		
	}
	
}

class HDFC extends Bank{

	@Override
	void getRateOfInterest() {
		System.out.println("abstract method in abstract class override by normal class hdfc");
		
	}
	
}
