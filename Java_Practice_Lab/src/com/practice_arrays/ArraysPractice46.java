package com.practice_arrays;

//1.Write a Java program to convert the input array into the expected output without using another array.
//Input:int[] arr = {10, 20, 30, 40, 50, 60};
//Output:[30, 40, 60, 80, 100, 110]

public class ArraysPractice46 {

	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 40, 50, 60};
		int n=arr.length;
		
		for(int i=0;i<n;i++) {
			arr[i]=arr[i]*2;
			if(i==0) {
				arr[i]+=10;
			}else if(i==n-1){
			    arr[i]-=10;
			}
		}
		
		System.out.print("Expected array is [");
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]);
			if(i<n-1) {
				System.out.print(",");
			}
		}
		System.out.print("]");

	}

}
