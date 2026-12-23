package com.practice_arrays;

//Move the first element of an array to the last position, shifting every other element one position to the left.
//input:[10,20,30,40,50]
//output:[20,30,40,50,10]
public class ArraysPractice37 {

	public static void main(String[] args) {
		int[] arr= {10,20,30,40,50};
		
		int n=arr.length;
		
		int k=arr[0];
		
		for(int i=0;i<n-1;i++) {
			arr[i]=arr[i+1];
		}
		
		arr[n-1]=k;
		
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
