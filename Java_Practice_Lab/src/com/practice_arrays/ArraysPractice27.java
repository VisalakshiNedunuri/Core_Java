package com.practice_arrays;

import java.util.Scanner;

public class ArraysPractice27 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter row size:");
		int x=sc.nextInt();
		System.out.print("Enter column size:");
		int y=sc.nextInt();
		
		int[][] arr=new int[x][y];
		int n=arr.length;
		
		
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.print("Enter arr["+i+"]"+"["+j+"]=");
				arr[i][j]=sc.nextInt();
			}
		}
		
	
		
		int temp;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n/2;j++) {
				if(i%2==0) {
					temp=arr[i][j];
					arr[i][j]=arr[i][n-1-j];
					arr[i][n-1-j]=temp;
				}
			}
		}
		for(int i=0;i<n;i++) {
			for(int j=0;j<arr.length;j++) {
				if(i==j) {
					arr[i][j]=arr[i][j]*arr[i][j];
				}
				if(i%2!=0 && i!=j) {
                    arr[i][j]*=2;
				}
				System.out.print(arr[i][j]+"  ");
			}
			System.out.println();
		}
		

	}

}
