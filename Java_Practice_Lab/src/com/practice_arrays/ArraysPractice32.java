
package com.practice_arrays;

import java.util.Scanner;

// Find the maximum sum of a contiguous subarray.
// Input: [-2, 1, -3, 4, -1, 2, 1, -5, 4]
// Output: 6

public class ArraysPractice32 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size x = ");
        int x = sc.nextInt();

        int[] arr = new int[x];

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter arr[" + i + "] = ");
            arr[i] = sc.nextInt();
        }

        int currentSum = arr[0];
        int maxSum = arr[0];

        int start = 0;
        int end = 0;
        int tempStart = 0;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > currentSum + arr[i]) {
                currentSum = arr[i];
                tempStart = i;
            } else {
                currentSum = currentSum + arr[i];
            }

            if (currentSum > maxSum) {
                maxSum = currentSum;
                start = tempStart;
                end = i;
            }
        }

        System.out.print("Maximum sum subarray: [");

        for (int i = start; i <= end; i++) {
            System.out.print(arr[i]);

            if (i < end) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
        System.out.println("Maximum sum: " + maxSum);

    }
}


