package com.assignments;

import java.util.Scanner;

public class LoanImpl {
	

	Scanner sc=new Scanner(System.in);
	
	double getCustomerSalary(){
		System.out.println("Enter your salary:");
		double salary=sc.nextDouble();
		return salary;
	}
	
	int getCustomerAge(){
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		return age;
	}
	
	int getCibilScore() {
		System.out.println("Enter your cibil score:");
		int cibil=sc.nextInt();
		return cibil;
	}
	
	double getROI() {
		System.out.println("Validating cibil");
		double roi=14.0;
		int cibil=getCibilScore();
		
		if(cibil>=750 && cibil<=900) {
			System.out.println("Your cibil is excellent");
			roi=roi-5.0;
		}else if(cibil>=700 && cibil<750) {
			System.out.println("Your cibil is good");
			roi=roi-3.0;
		}else if(cibil>=300 && cibil<650) {
			System.out.println("your cibil is in risky");
			roi=roi-1.0;
		}else {
			System.out.println("Invalid cibil");
		}
		return roi;
	}
	
	boolean validateAadhar() {
		System.out.println("Enter your aadhar:");
		String aadhar=sc.next();
		boolean isValid=aadhar.matches("[2-9]{1}[0-9]{11}");
		return isValid;
	}
	
	boolean validatePan() {
		System.out.println("Enter your pan details:");
		String pan=sc.next();
		boolean isValid=pan.matches("[A-Z/a-z]{5}[0-9]{4}[A-Z/a-z]");
		return isValid;
	}
	
	boolean validatePhone() {
		System.out.println("Enter phone number:");
		String phone=sc.next();
		boolean isValid=phone.matches("[6-9]{1}[0-9]{9}");
		return isValid;
		
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
