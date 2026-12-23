package com.practice_arrays;

//Rotate the array to the right by 4 positions.
//Input: [10, 20, 30, 40, 50, 60]
//Expected output: [30, 40, 50, 60, 10, 20]
public class ArraysPractice42 {

	public static void main(String[] args) {
		int[] arr= {10,20,30,40,50,60};
		int n=arr.length;
		
		int[] temp=new int[4];
		int start=0;
		for(int i=n-4;i<n;i++) {
			temp[start]=arr[i];
			start++;
		}
		
		for(int i=0;i<n-4;i++) {
			arr[i+4]=arr[i];
		}
		
		for(int i=0;i<4;i++) {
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
