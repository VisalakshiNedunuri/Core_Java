package com.oopsPractice;

public class BankInterest {

	public static void main(String[] args) {
		System.out.println("*******SBI BANK******");
		SBI1 sbi=new SBI1();
		sbi.getInterestRate();
		System.out.println("******HDFC BANK ******");
		HDFC1 hdfc=new HDFC1();
		hdfc.getInterestRate();
	}

}
