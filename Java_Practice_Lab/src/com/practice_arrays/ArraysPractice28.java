package com.practice_arrays;

import java.util.Scanner;

//1.Write a Java program to find all pairs of elements in an array whose sum is equal to a given target value.
//Input:arr = {7, 0, 1, 4, 3, 6, 5}
//target = 7
//Output:(7, 0)
//(1, 6)
//(4, 3)
public class ArraysPractice28 {

	public static void main(String[] args) {
//		int[] arr={7, 0, 1, 4, 3, 6, 5};
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter array size x=");
		int x=sc.nextInt();
		
		int[] arr=new int[x];
		int target=7;
		int n=arr.length;
		
		for(int i=0;i<n;i++) {
			System.out.print("Enter arr["+(i+1)+"]=");
			arr[i]=sc.nextInt();
		}
		System.out.println();
		System.out.println("Resulted Pairs:");
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				if(arr[i]+arr[j]==target) {
					System.out.println("("+arr[i]+","+arr[j]+")");
				}
			}
		}
	}

}
