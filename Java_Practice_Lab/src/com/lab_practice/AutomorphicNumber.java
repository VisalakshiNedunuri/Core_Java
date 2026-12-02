package com.lab_practice;

import java.util.Scanner;

//1.Write a Java program to check whether a given number is an Automorphic Number or not using a loop.
//An Automorphic Number is a number whose square ends with the same digits as the original number.
public class AutomorphicNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number:");
		int n=sc.nextInt();
		
		
		if(isAutomorphic(n)) {
			System.out.println("It is an automorphic number");
		}else {
			System.out.println("It is not automorphic number");
		}
		

	}
	static public boolean isAutomorphic(int n) {
		boolean status=false;
		
		int n_last_digit=0;
		int sq_last_digit=0;
		int sq=n*n;
		
		n_last_digit=n%10;
		sq_last_digit=sq%10;
		
		
		if(n_last_digit==sq_last_digit) {
			status=true;
		}
		
		return status;
		
	}

}
