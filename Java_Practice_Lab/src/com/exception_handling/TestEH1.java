package com.exception_handling;


import java.util.InputMismatchException;
import java.util.Scanner;

public class TestEH1 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc=new Scanner(System.in);
		
		try {
		System.out.println("Enter a number:");
		int a=sc.nextInt();
		
		System.out.println("Enter another number:");
		int b=sc.nextInt();
		System.out.println(a/b);
		}
		catch(InputMismatchException e){	
			e.printStackTrace();
//			System.err.println(e.getMessage());
//			System.err.println(e.toString());
		}
		
		sc.close();
		System.out.println("main method ended");
	
	}

}
