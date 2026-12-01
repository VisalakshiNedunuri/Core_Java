package com.lab_practice;


//write a java program to count the total number of digit present in all elements of an array.
public class CountDigitsArray {

	public static void main(String[] args) {
		int[] arr= {23,45,32,223,4};
		
		int count=0;
		int r=0;
		
		for(int a:arr) {
			while(a>0) {
				r=a%10;
				a=a/10;
				if(r==2) {
					count++;
				}
			}
		}
		System.out.println("count of 2 is "+count);
	}

}
