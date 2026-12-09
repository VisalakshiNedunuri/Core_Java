package com.practice_arrays;

import java.util.Arrays;

//Write a Java program to find the second max and second min  elements in an array.
//INPUT:[10,2,4,5,6]
//OUTPUT:max:6,min:4
public class ArraysPractice22 {

	public static void main(String[] args) {
		int[] arr= {10, 2, 2,3, 5};
		
		int temp;
		
		for(int i=0;i<arr.length-1;i++) {
			for(int j=0;j<arr.length-1-i;j++) {
				if(arr[j]>arr[j+1]) {
					temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		System.out.println(Arrays.toString(arr));
		
		int max1=arr[arr.length-1];
		int min1=arr[0];
		int max2=arr[arr.length-2];
		int min2=arr[1];
		if(min2==min1) {
			min2=arr[2];
		}
		System.out.println("Second Max="+max2);
		System.out.println("Second Min="+min2);
		
	}

}
