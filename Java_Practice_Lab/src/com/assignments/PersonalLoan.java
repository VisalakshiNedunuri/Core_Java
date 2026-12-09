package com.assignments;

import java.util.Scanner;

public class PersonalLoan extends LoanImpl{

	public static void main(String[] args) {
		System.out.println("Welcome to Personal Loan Banking");
		
		//By using both child object and child reference
		//we can call both parent and child class functionalities
		PersonalLoan pl=new PersonalLoan();
		
		double salary=pl.getCustomerSalary();
		int age=pl.getCustomerAge();
		int cibil=pl.getCibilScore();
		
		if(salary>=1000000.00 && age>=23&&(cibil>=300 && cibil<=900) && pl.validateAadhar() && pl.validatePan() && pl.validatePhone()) {
			System.out.println("You are eligible for personal loan");
			System.out.println("Your Loan Rate Of Interest is :"+pl.getROI());
		}else {
			System.out.println("You are not eligible for personal loan");
		}

	}

}
