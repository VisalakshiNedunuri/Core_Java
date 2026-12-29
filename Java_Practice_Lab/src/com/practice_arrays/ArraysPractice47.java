package com.practice_arrays;

//1.Write java program for product of array except self element of array 
//Eg: arr={1,2,3,4,5}
//Output : {120,60,40,30,24}
public class ArraysPractice47 {

	public static void main(String[] args) {
		int[] arr={1,2,3,4,5};
		int n=arr.length;
		int[] result=new int[n];
		
		for(int i=0;i<n;i++) {
			int product=1;
			for(int j=0;j<n;j++) {
				if(i!=j) {
					product*=arr[j];
				}
				
			}
			result[i]=product;
		}
		
		System.out.print("[");
		for(int i=0;i<n;i++) {
			System.out.print(result[i]);
			if(i<n-1) {
				System.out.print(",");
			}
		}
		System.out.print("]");
	}

}
