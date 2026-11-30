package com.lab_practice;

public class ArraySum {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5,6,7,8,9,10};
		int[][] arr1= {{1,2,3},{4,5,6},{7,8,9}};
		int[][][] arr2= { {{1,2,3},{4,5,6},{7,8,9}},{{1,2,3},{4,5,6},{7,8,9}}};
		int sum=0;
		int sum1=0;
		int sum2=0;
		
		for(int a:arr) {
			sum+=a;
		}
		
		System.out.print("The sum of array elements is "+sum);
		
		System.out.println();
		
		for(int[] a1:arr1) {
			for(int a:a1) {
				sum1+=a;
			}
		}
		System.out.print("The sum of 2 dimensional array is "+sum1);
		
		System.out.println();
		
		for(int[][] a2:arr2) {
			for(int[] a1:a2) {
				for(int a:a1) {
					sum2+=a;
				}
			}
		}
		System.out.println("The sum of 3 dimensional array is "+sum2);
	}

}
