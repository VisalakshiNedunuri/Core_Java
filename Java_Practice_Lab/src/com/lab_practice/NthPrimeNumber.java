package com.lab_practice;

import java.util.Scanner;

//Write a program to print nth prime number 
public class NthPrimeNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the nth position:");
		int n=sc.nextInt();
		
		int count=0;
		int i=2;
		
		while(count<n) {
			if(isPrime(i)) {
				count++;
			}
			if(count==n) {
				System.out.println("The prime number at "+n+"th position is "+i);
				break; 
		    }
			i++;
		}

	}
	static boolean isPrime(int temp) {
		boolean status=true;
		
		if(temp<=1) {
			status=false;
		}
		
		for(int i=2;i<temp;i++) {
			if(temp%i==0) {
				status=false;
				break;
			}
		}
		return status;
	}
}
