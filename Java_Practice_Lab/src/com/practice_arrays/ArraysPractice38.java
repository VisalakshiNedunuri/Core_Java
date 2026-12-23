package com.practice_arrays;

//Write a Java program to rotate an array 2 positions to the right.
//Input:[10,20,30,40,50]
//output:[40,50,10,20,30]
public class ArraysPractice38 {

	public static void main(String[] args) {
		int[] arr= {10,20,30,40,50};
		
		int n=arr.length;
	
		
		int[] temp=new int[2];
		int start=0;
		for(int i=n-2;i<n;i++) {
			temp[start]=arr[i];
			start++;
		}
		
		for(int i=n-2-1;i>=0;i--) {
			arr[i+2]=arr[i];
		}
		
		for(int i=0;i<2;i++) {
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
	
