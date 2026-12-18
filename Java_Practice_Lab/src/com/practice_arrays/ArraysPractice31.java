package com.practice_arrays;

import java.util.Scanner;

//2.Write a Java program to calculate the sum of each row in a 2D array.
//Input:
//1  2  3
//4  5  6
//7  8  9
//Output:
//
//Row 1 Sum = 6
//Row 2 Sum = 15
//Row 3 Sum = 24
public class ArraysPractice31 {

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
		
		System.out.println("*****Each rows sums*****");
		int rows=arr.length;
		int columns=arr[0].length;
		
	
		for(int i=0;i<rows;i++) {
			int sum=0;
			for(int j=0;j<columns;j++) {
				sum+=arr[i][j];
			}
			System.out.println("Row "+(i+1)+" sum = "+sum);
		}
		
		System.out.println("*****Each Column sums*****");
		for(int j=0;j<columns;j++) {
			int sum=0;
			for(int i=0;i<rows;i++) {
				sum+=arr[i][j];
			}
			System.out.println("column "+(j+1)+" sum = "+sum);
		}
		
		System.out.println("*****diagnol sum*****");
		int sum=0;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				if(i==j) {
				   sum+=arr[i][j];
				}
			}
		}
		
		System.out.println("Left Diagnol sum="+sum);
		
		int sum1 = 0;
		for (int i = 0; i < rows; i++) {
		    sum1 += arr[i][columns - 1 - i];
		}
		System.out.println("Right Diagonal sum = " + sum1);

	}

}
