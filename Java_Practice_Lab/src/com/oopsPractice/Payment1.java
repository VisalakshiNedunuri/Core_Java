package com.oopsPractice;

//2.Create a Java application to demonstrate Runtime Polymorphism using Method Overriding.
//
//Classes:
//1. Payment – amount
//2. CreditCardPayment – cardHolderName
//3. UPIPayment – upiId
//4. NetBankingPayment – bankName
//Requirements
//1. Create a parent class Payment with a method makePayment().
//2. Create three child classes that extend Payment.
//3. Override the makePayment() method in each child class.
//4. Initialize the variables using constructors.
//5. Create parent class references to store child class objects.
//6. Call the overridden method using parent class references.
//7. Display the payment details based on the payment type.

public class Payment1 {
	double amount;

	public Payment1(double amount) {
		super();
		this.amount = amount;
	}

	void makePayment() {
		System.out.println("Payment Making");

	}

	public static void main(String[] args) {
		Payment1 p=new CreditCardPayment("Lucky",1000000.0);
		p.makePayment();
		Payment1 p1=new UPIPayment("lucky@ybl",2500000.0);
		p1.makePayment();
		Payment1 p2=new NetBankingPayment("HDFC",1500000.0);
		p2.makePayment();
	}

}

class CreditCardPayment extends Payment1 {
	String cardHolderName;

	public CreditCardPayment(String cardHolderName,double amount) {
		super(amount);
		this.cardHolderName = cardHolderName;
	}

	@Override
	void makePayment() {
		System.out.println("Payment Type:Credit Card");
		System.out.println("Card Holder Name:"+cardHolderName);
		System.out.println("Amount:"+amount);
	}
}

class UPIPayment extends Payment1{
	String upiId;

	public UPIPayment(String upiId ,double amount) {
		super(amount);
		this.upiId = upiId;
	}

  @Override
	void makePayment() {
		System.out.println("Payment Type:UPI");
		System.out.println("UPI Id:"+upiId);
		System.out.println("Amount:"+amount);
	}
}

class NetBankingPayment extends Payment1{
	String bankName;

	public NetBankingPayment(String bankName,double amount) {
		super(amount);
		this.bankName = bankName;
	}

	@Override
	void makePayment() {
		System.out.println("Payment Type:Net Banking");
		System.out.println("Bank Name:"+bankName);
		System.out.println("Amount:"+amount);
	}
}
