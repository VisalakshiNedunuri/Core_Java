package com.oopsPractice;

import java.util.Scanner;

public class SBI1 extends Bank1{

	@Override
	void getInterestRate() {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Principle amount:");
		double pa=sc.nextInt();
		
		System.out.print("Enter time in years:");
		double t=sc.nextDouble();
		
		System.out.print("Enter Rate of Interest:");
		double roi=sc.nextDouble();
		
		double totalInterest=(pa*t*roi)/100;
		System.out.println("******************************");
		System.out.print("Total Interest :"+totalInterest);
		
	}

}
