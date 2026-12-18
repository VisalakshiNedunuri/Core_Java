package com.practice_arrays;

import java.util.Scanner;

//2.Write a Java program to find the equilibrium index of an array. An equilibrium index is an index
//where the sum of elements on the left side is equal to the sum of elements on the right side.
//Input:arr = {1, 3, 5, 2, 2}
//OutputEquilibrium Index: 2
//Explanation:
//Left side sum = 1 + 3 = 4
//Right side sum = 2 + 2 = 4
public class ArraysPractice29 {

	public static void main(String[] args) {
//		int[] arr= {1,3,5,2,2};
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter array size x=");
		int x=sc.nextInt();
		
		int[] arr=new int[x];
        int n=arr.length;
		
		for(int i=0;i<n;i++) {
			System.out.print("Enter arr["+(i+1)+"]=");
			arr[i]=sc.nextInt();
		}
	
		for(int i=1;i<n-1;i++) {
			int sumR=0;
			int sumL=0;
			for(int j=i+1;j<n;j++) {
				sumL+=arr[j];
			}
			for(int k=i-1;k>=0;k--) {
				sumR+=arr[k];
			}
			if(sumR==sumL) {
				System.out.println("The Equilibrium index of an array is : "+i);
			}
		}

	}

}
