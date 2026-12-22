package com.practice_arrays;

import java.util.Scanner;

//2.Find the maximum sum of a contiguous subarray.
//Input: [-2, 1, -3, 4, -1, 2, 1, -5, 4]
//Output: 6
public class ArraysPractice32 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter array size x=");
		int x=sc.nextInt();

		int[] arr=new int[x];

		for(int i=0;i<arr.length;i++) {
			System.out.print("Enter  arr["+(i+1)+"]=");
			arr[i]=sc.nextInt();
		}

		int n=arr.length;

		System.out.print("Enter K=");
		int k=sc.nextInt();

		int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        int maxSum = sum;
        int start = 0;

        for (int i = k; i <n; i++) {
            sum = sum - arr[i - k] + arr[i];

            if (sum > maxSum) {
                maxSum = sum;
                start = i - k + 1;
            }
        }

        System.out.print("Maximum sum subarray: [");
        
     
        for (int i = start; i < start + k; i++) {
            System.out.print(arr[i]+" ");
        }
        
        System.out.println("]");

        System.out.println("\nMaximum sum: " + maxSum);

	
	}

}
