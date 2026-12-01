package com.lab_practice;

import java.util.Arrays;

//Write a java program to merge two arrays of different sizes into a third array.
public class MergingArray {

	public static void main(String[] args) {
		int[] arr1= {10,20,30};
		int[] arr2= {40,50,60,70,80};
		
		int[] result=new int[arr1.length+arr2.length];
		
//		System.out.println(result.length);
		
		for(int i=0;i<arr1.length;i++) {
			result[i]=arr1[i];
		}
		
		for(int i=0;i<arr2.length;i++) {
			result[arr1.length+i]=arr2[i];
		}
		
		System.out.println(Arrays.toString(result));

	}

}
