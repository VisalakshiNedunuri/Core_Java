package com.practice_arrays;


//Write a Java program to find the max and min elements in an array.
//INPUT:[10,2,4,5,6]
//OUTPUT:max:10,min:2
public class ArraysPractice21 {

	public static void main(String[] args) {
		int[] arr= {10,2,4,5,6};
		
		int min=arr[0];
		int max=arr[0];
		for(int i=1;i<arr.length;i++) {
		   if(arr[i]>max) {
			   max=arr[i];
		   }else if(arr[i]<min) {
			   min=arr[i];
		   }
		}
		System.out.println("Max="+max);
		System.out.println("Min="+min);
		

	}

}
