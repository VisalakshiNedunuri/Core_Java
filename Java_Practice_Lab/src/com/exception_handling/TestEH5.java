package com.exception_handling;

//Multiple Catch Blocks 
public class TestEH5 {

	public static void main(String[] args) {
        System.out.println("Main method Started");
		
		try {
			System.out.println("in try");
			String str=null;
			System.out.println(str.length());
			System.out.println(10/0);
		}catch(ArithmeticException e) {
			System.out.println("in catch of AE");
		}catch(NullPointerException j) {
			System.out.println("in catch of NPE");
			
		}finally {
			System.out.println("in finally");
		}
		
		System.out.println("Main method ended");
	}

}
