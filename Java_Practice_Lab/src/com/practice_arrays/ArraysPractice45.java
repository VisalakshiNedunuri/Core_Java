package com.practice_arrays;

import java.util.Scanner;

//1.Rotate an array to the left by K positions.
//Input:
//int[] arr = {10, 20, 30, 40, 50};
//int k = 2;
//Output:
//30 40 50 10 20
public class ArraysPractice45 {

	public static void main(String[] args) {
		int[] arr= {10,20,30,40,50};
		
		int n=arr.length;
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter k=");
		int k=sc.nextInt();
		k=k%n;
		if(k>arr.length || k<0) {
			System.out.println("Enter valid k ");
		}
		
		int[] temp=new int[k];
		
		for(int i=0;i<k;i++) {
			temp[i]=arr[i];
		}
		
		for(int i=0;i<n-k;i++) {
			arr[i]=arr[i+k];
		}
		int start=0;
		for(int i=n-k;i<n;i++) {
			arr[i]=temp[start];
			start++;
		}
		
		System.out.print("[");
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]);
			if(i<n-1) {
				System.out.print(",");
			}
		}
		System.out.print("]");

	}

}
