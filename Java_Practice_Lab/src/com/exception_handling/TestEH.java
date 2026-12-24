package com.exception_handling;

import java.util.Scanner;

public class TestEH {

	public static void main(String[] args) {
		
		System.out.println("Main method");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int a=sc.nextInt();
		
		System.out.println("Enter another number:");
		int b=sc.nextInt();
		
		
		try {
			System.out.println("in try");
			System.out.println(a/b);
			System.out.println("hello");
		}
		catch(ArithmeticException e){	
			System.out.println("in catch at ae");
		}catch(Exception e){
			System.out.println("in catch e");
		}
		
		System.out.println("main method ended");
		
		sc.close();
	}

}
