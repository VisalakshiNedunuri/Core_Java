package com.practice_arrays;

public class ArraysPractice19 {

	public static void main(String[] args) {
		int[][][] arr= new int[3][3][3];
		
		System.out.println(arr.length);//Position length-->3
		System.out.println(arr[0].length);//row length-->3
		System.out.println(arr[0][0].length);//column length-->3
		
		arr[0][0][0]=100;
		arr[0][0][1]=200;
		arr[0][0][2]=300;
		
		arr[0][1][0]=400;
		arr[0][1][1]=500;
		arr[0][1][2]=600;
		
		arr[0][2][0]=700;
		arr[0][2][1]=800;
		arr[0][2][2]=900;
		
		arr[1][0][0]=100;
		arr[1][0][1]=200;
		arr[1][0][2]=300;
		
		arr[1][1][0]=400;
		arr[1][1][1]=500;
		arr[1][1][2]=600;
		
		arr[1][2][0]=700;
		arr[1][2][1]=800;
		arr[1][2][2]=900;
		
		arr[2][0][0]=100;
		arr[2][0][1]=200;
		arr[2][0][2]=300;
		
		arr[2][1][0]=400;
		arr[2][1][1]=500;
		arr[2][1][2]=600;
		
		arr[2][2][0]=700;
		arr[2][2][1]=800;
		arr[2][2][2]=900;
		
		System.out.println();
		
		for(int[][] a2:arr) {
			for(int[] a1:a2) {
				for(int a:a1) {
					System.out.print(a+" ");
				}
				System.out.println();
			}
			System.out.println();
		}

	}

}
