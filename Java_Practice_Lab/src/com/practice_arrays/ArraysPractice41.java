package com.practice_arrays;

//Write a Java program to rotate an array to the left by 3 positions.
//Input:[10,20,30,40,50]
//output:[40,50,10,20,30]
public class ArraysPractice41 {

	public static void main(String[] args) {
		int[] arr= {10,20,30,40,50};
		int n=arr.length;
		
		int[] temp=new int[3];
		
		for(int i=0;i<3;i++) {
			temp[i]=arr[i];
		}
		
		
		for(int i=0;i<n-3;i++) {
			arr[i]=arr[i+3];
		}
		
		int start=0;
		for(int i=3;i<n;i++) {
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
