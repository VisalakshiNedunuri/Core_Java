package com.exception_handling;

//ArrayIndexOutOfBoundsException
public class TestEH6 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		
		int[] arr= new int[5];
		
		
		try {
			arr[0]=10;
			arr[1]=20;
			arr[2]=30;
			arr[3]=40;
			arr[4]=50;
			arr[5]=60;
			for(int i=0;i<arr.length;i++) {
				System.out.println(arr[i]);
			}
		}catch(Exception e) {
//			e.printStackTrace();
//			System.out.println(e.getMessage());
			System.out.println(e.toString());
		}
		
		System.out.println("Main method ended");

	}

}
