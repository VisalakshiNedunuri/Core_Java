package com.assignments;

public class HomeLoan extends LoanImpl {
	
	void getHomeLoandocInfo() {
		System.out.println("Home loan document info submitted successfully");
	}

	public static void main(String[] args) {
		System.out.println("Welcome to Home Loan Banking");
		
		HomeLoan hl=new HomeLoan();

		double salary=hl.getCustomerSalary();
		int age=hl.getCustomerAge();
		int cibil=hl.getCibilScore();
		
		if(salary>=1000000.00 && age>=23&&(cibil>=300 && cibil<=900) && hl.validateAadhar() && hl.validatePan() && hl.validatePhone()) {
			System.out.println("You are eligible for personal loan");
			System.out.println("Your Loan Rate Of Interest is :"+hl.getROI());
		}else {
			System.out.println("You are not eligible for personal loan");
		}

	}

}
