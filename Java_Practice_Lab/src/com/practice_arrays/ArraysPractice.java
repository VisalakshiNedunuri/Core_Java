package com.practice_arrays;

//Rotate right by 2 positions
//Input: [5, 10, 15, 20, 25, 30]
//Expected output: [25, 30, 5, 10, 15, 20]
public class ArraysPractice {

	public static void main(String[] args) {
		int[] arr= {5,10,15,20,25,30};
		int n=arr.length;
		
		int[] temp=new int[2];
		int start=0;
		for(int i=n-2;i<n;i++) {
			temp[start]=arr[i];
			start++;
		}
		
		for(int i=n-1;i>=2;i--) {
			arr[i]=arr[i-2];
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
		System.out.println("]");

	}

}
