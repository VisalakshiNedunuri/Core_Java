package com.exception_handling;
//return statement in both try and and finally--->finally return override try return
public class TestEH4 {

	public static void main(String[] args) {
		    System.out.println("Main method Started");
			System.out.println(add());
			
			System.out.println("Main method ended");

	}
	static int add() {
		try {
			System.out.println("in try");
			return 222;
		}catch(Exception e) {
			System.out.println("in catch");
			return 333;
		}finally {
			System.out.println("in finally");
			return 444;
		}
	}

}
