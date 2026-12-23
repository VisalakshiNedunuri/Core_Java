package com.practice_arrays;

import java.util.Scanner;

//1.Given an integer array and an integer K, rotate the array to the right by K positions. 
//Each element shifted beyond the last index should move to the beginning of the array.
//Input:
//Array: [1, 2, 3, 4, 5]
//K = 2
//
//Output:[4, 5, 1, 2, 3]
public class ArraysPractice35 {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5};
		int n=arr.length;
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter K=");
		int k=sc.nextInt();
		
		if(k>n) {
			System.out.println("**********k is out of Array length*****************");
		}
		
		int[] temp=new int[k];
		int start=0;
		for(int i=n-k;i<n;i++) {
			temp[start]=arr[i];
			start++;
		}
		
		for(int i=n-k-1;i>=0;i--) {
			arr[i+k]=arr[i];
		}
		
		for(int i=0;i<k;i++) {
			arr[i]=temp[i];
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
