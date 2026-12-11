package com.practice_arrays;

import java.util.Arrays;
import java.util.Scanner;

//.Write a Java program to find the Kth largest element in an array.
//INPUT:int[] arr = {10, 5, 20, 8, 15};
//k = 2;
//OUTPUT:2nd Largest Element: 15
public class ArraysPractice26 {

	public static void main(String[] args) {
		int[] arr= {10,5,20,8,15};
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter k:");
		int k=sc.nextInt();
		
		if (k < 1 || k > arr.length) {
            System.out.println("Invalid k value");
            return;
        }

        int largest = Integer.MAX_VALUE;

        for (int i = 0; i < k; i++) {

            int max = Integer.MIN_VALUE;

            for (int j = 0; j < arr.length; j++) {

                if (arr[j] > max && arr[j] < largest) {
                    max = arr[j];
                }
            }

            largest = max;
        }

        System.out.println(k + "th largest element: " + largest);



	}

}
