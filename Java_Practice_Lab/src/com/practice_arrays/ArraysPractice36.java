package com.practice_arrays;

//Move the last element of an array to the first position. Shift all other elements one position to the right.
//input=[10,20,30,40,50]
//output=[50,10,20,30,40]
public class ArraysPractice36 {

	public static void main(String[] args) {
		int[] arr= {10,20,30,40,50};
		
		int n=arr.length;
		int k=arr[n-1];
		for(int i=n-2;i>=0;i--) {
			arr[i+1]=arr[i];
		}
		arr[0]=k;
		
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
