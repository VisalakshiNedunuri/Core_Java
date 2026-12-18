package com.practice_arrays;

import java.util.Scanner;

//1.Write a Java program to find the sum of all elements in a 2D array.
//Input:
//1  2  3
//4  5  6
//7  8  9
//Output:Sum = 45
public class ArraysPractice30 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter row size:");
		int x=sc.nextInt();
		System.out.print("Enter coulmn size:");
		int y=sc.nextInt();
		
		int[][] arr=new int[x][y];
		int n=arr.length;
		
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.print("Enter element arr["+i+","+j+"]=");
				arr[i][j]=sc.nextInt();
			}
		}
		
		int sum=0;
		
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				sum+=arr[i][j];
			}
		}
		System.out.println();
		System.out.print("Sum of elements in the given array is : "+sum);

	}

}
