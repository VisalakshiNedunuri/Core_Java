package com.exception_handling;
//ArithmeticException
public class TestEH10 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		try {
			System.out.println(10/0);
		}catch(Exception e) {
			System.out.println(e.toString());
		}
		System.out.println("Main method ended");

	}

}
