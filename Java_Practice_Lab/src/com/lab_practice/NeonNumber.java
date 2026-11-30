package com.lab_practice;

import java.util.Scanner;

public class NeonNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		
		if(isNeon(n)) {
			System.out.println("It is a Neon number");
		}else {
			System.out.println("It is not a neon number");
		}
		
	}
	static boolean  isNeon(int n) {
		boolean status=false;
		int sum=0;
		int r=0;
		int sq=n*n;
		if(sq<0) {
			status=false;
		}
		
		while(sq>0) {
			r=sq%10;
			sq=sq/10;
			sum+=r;
		}
		if(n==sum) {
			status=true;
		}
		return status;
		
	}

}
