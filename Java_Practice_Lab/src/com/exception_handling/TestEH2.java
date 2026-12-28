package com.exception_handling;

//finally practice
public class TestEH2 {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		
		try {
			System.out.println("in try");
			System.out.println(10/0);
		}catch(Exception e) {
			System.out.println("in catch");
		}finally {
			System.out.println("in finally");
		}
		
		System.out.println("Main method ended");

	}

}
