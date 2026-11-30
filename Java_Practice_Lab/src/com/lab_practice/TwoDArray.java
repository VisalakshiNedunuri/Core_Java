package com.lab_practice;

public class TwoDArray {

	public static void main(String[] args) {
		int[][] arr=new int[3][3];
		
		arr[0][0]=100;
		arr[0][1]=200;
		arr[0][2]=300;
		
		arr[1][0]=400;
		arr[1][1]=500;
		arr[1][2]=600;
		
		arr[2][0]=700;
		arr[2][1]=800;
		arr[2][2]=900;
		
		for(int[] a1:arr) {
			for(int a:a1) {
				System.out.print(a+" ");
				}
			System.out.println();
			}
		}
	
		

}
