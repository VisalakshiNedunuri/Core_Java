package com.practice_arrays;

//Write a Java program to rotate an array 2 positions to the left. 
//Each element should move two positions to the left, and the elements that move beyond the beginning should appear at the end.
//Input:[10,20,30,40,50]
//output:[30,40,50,10,20]
public class ArraysPractice39 {

	public static void main(String[] args) {
		int[] arr= {10,20,30,40,50};
		int n=arr.length;
		
		int[] temp=new int[2];
		int start=0;
		
		for(int i=0;i<2;i++) {
			temp[i]=arr[i];
		}
		
		for(int i=0;i<n-2;i++) {
			arr[i]=arr[i+2];
		}
		
		for(int i=0;i<2;i++) {
			arr[n-2+i]=temp[i];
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
