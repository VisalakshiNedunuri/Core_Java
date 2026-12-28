package com.exception_handling;

//NullPointerException
public class TestEH8 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		
		String a=null;
		
		try {
			System.out.println(a.length());
			
		}catch(Exception e) {
			System.out.println(e.toString());
		}
		
		System.out.println("Main method ended ");

	}

}
