package com.practice_arrays;

public class ArraysPractice20 {

	public static void main(String[] args) {
		int[][][] arr= {
				{ {1,2,3},{4,5,6},{7,8,9} },
				{ {10,11,12},{13,14,15},{16,17,18} },
				{ {19,20,21},{22,23,24},{25,26,27} }
		};


		for (int[][] element : arr) {
			for (int[] element2 : element) {
				for(int k=0;k<element2.length;k++) {
					System.out.print(element2[k]+" ");
				}
				System.out.println();
			}
			System.out.println();
		}
	}

}
