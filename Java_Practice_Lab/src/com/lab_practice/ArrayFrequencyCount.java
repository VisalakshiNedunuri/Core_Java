package com.lab_practice;

import java.util.Arrays;
import java.util.Scanner;

//2.Write a program to count the frequency of every element in an array.
//Input:  1 2 2 3 1 2
//Output:1 -> 2  2 -> 3  3 -> 1
public class ArrayFrequencyCount {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the size of an array:");
		int size=sc.nextInt();
		
		int[] arr=new int[size];
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.print("Array is "+Arrays.toString(arr));
		
		System.out.println();
		
		boolean[] visited=new boolean[size];
		
		for(int i=0;i<size;i++) {
			if(visited[i]) {
				continue;
			}
			int count=1;
			for(int j=i+1;j<size;j++) {
				if(arr[i]==arr[j]) {
					visited[j]=true;
					count++;
				}
			}
			System.out.println(arr[i]+"->count="+count);
		}

	}
}
