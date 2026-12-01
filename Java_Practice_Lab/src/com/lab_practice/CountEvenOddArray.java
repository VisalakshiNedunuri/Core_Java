package com.lab_practice;

import java.util.Arrays;
import java.util.Scanner;

//Write a  program to count even and odd numbers in an  array.
public class CountEvenOddArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of an array :");
		int size=sc.nextInt();
		
		int[] arr=new int[size];
		
		System.out.println("Enter the elements of the array");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
			
		}
		System.out.print("Array is ");
		System.out.println(Arrays.toString(arr));
		
		System.out.println();
		
		countEvenOdd(arr);
		
		

	}
	static void countEvenOdd(int[] arr) {
		int countEven=0;
		int countOdd=0;
		for(int a:arr) {
			if(a%2==0) {
				countEven++;
			}else {
				countOdd++;
			}
		}
		System.out.println("Count of even numbers in the  given array is "+countEven);
		System.out.println("Count of odd numbers in the given array is "+countOdd);
		
	}

}
