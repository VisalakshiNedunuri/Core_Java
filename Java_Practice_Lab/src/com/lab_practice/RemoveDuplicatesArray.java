package com.lab_practice;

import java.util.Arrays;
import java.util.Scanner;

//3.Write a program to remove duplicate elements from an array.
//Input:  10 20 10 30 20
//Output: 10 20 30
public class RemoveDuplicatesArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size:");
		int size=sc.nextInt();
		
		int[] arr=new int[size];
		
		System.out.println("Enter the elements:");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		
		System.out.print("Array is "+Arrays.toString(arr));
		
		System.out.println();
		
		boolean[] visited=new boolean[size];
		int[] temp=new int[size];
		int k=0;
		
		for(int i=0;i<size;i++) {
			if(visited[i]) {
				continue;
				
			}
			for(int j=i+1;j<size;j++) {
				if(arr[i]==arr[j]) {
					visited[j]=true;
				}
			}
			temp[k]=arr[i];
			k++;
		}
		
		System.out.println();
		System.out.println("After removing duplicates:"+Arrays.toString(Arrays.copyOf(temp,k)));

	}

}
