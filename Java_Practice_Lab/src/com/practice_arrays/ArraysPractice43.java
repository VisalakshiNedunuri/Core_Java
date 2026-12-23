package com.practice_arrays;
//Rotate the array to the left by 2 positions.
//Input: [10, 20, 30, 40, 50, 60]
//Expected output: [30, 40, 50, 60, 10, 20]
public class ArraysPractice43 {

	public static void main(String[] args) {
		int[] arr= {10,20,30,40,50,60};
		int n=arr.length;
		
		int[] temp=new int[2];
		
		for(int i=0;i<2;i++) {
			temp[i]=arr[i];	
		} 
		
		for(int i=0;i<n-2;i++) {
			arr[i]=arr[i+2];
		}
		
		int start=0;
		for(int i=n-2;i<n;i++) {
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
