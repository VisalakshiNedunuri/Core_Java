package com.practice_arrays;

//Rotate the array to the left by 3 positions.
//Input: [10, 20, 30, 40, 50, 60]
//Expected output: [40, 50, 60, 10, 20, 30]
public class ArraysPractice44 {

	public static void main(String[] args) {
		int[] arr= {10,20,30,40,50,60};
		int n=arr.length;
		
		int[] temp=new int[3];
		
		for(int i=0;i<3;i++) {
			temp[i]=arr[i];
		}
		
		
		for(int i=0;i<n-3;i++) {
			arr[i]=arr[i+3];
		}
		
		int start=0;
		
		for(int i=n-3;i<n;i++) {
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
