package com.practice_arrays;

import java.util.Arrays;
import java.util.Scanner;

//.Write a Java program to find the Kth largest element in an array.
//INPUT:int[] arr = {10, 5, 20, 8, 15};
//k = 2;
//OUTPUT:2nd Largest Element: 156
public class ArraysPractice25 {

	public static void main(String[] args) {
		int[] arr= {10,5,20,8,15};
		
		int temp;
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]<arr[j]) {
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		System.out.println(Arrays.toString(arr));
		

		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the k : ");
		int k=sc.nextInt();
		
		if(k<0 || k>arr.length) {
			System.out.println("Index out of bound");
		}
		
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i+1]==arr[k]) {
				System.out.println("The "+k+"st largest element is "+arr[i]);
			}
		}

	}

}
