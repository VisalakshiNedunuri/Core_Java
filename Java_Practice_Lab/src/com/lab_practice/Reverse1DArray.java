package com.lab_practice;

import java.util.Arrays;

public class Reverse1DArray {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5};
		
		
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i]+" ");
		}
		
		System.out.println();
		int temp=0;
		int start=0;
		int end=arr.length-1;
		
		while(start<end) {
			temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}
		System.out.println("Reverse of an array is "+Arrays.toString(arr));
	}

}
