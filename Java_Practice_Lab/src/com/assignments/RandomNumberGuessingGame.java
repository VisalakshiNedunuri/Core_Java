package com.assignments;

import java.util.Random;
import java.util.Scanner;

public class RandomNumberGuessingGame {

	public static void main(String[] args) {
		Random a=new Random();
		int num=a.nextInt(100)+1;
		System.out.println(num);
		
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<3;i++) {
			System.out.print("Guess the random number from 1 to 100 :");
			int guess=sc.nextInt();
			
			if(i==2 && guess!=num) {
				System.out.println("Game over!!!!!!!!!!!!!!!");
				System.out.println("The random number is "+num);
				break;
			}
			if(guess==num) {
				System.out.println("***** Congratulations you Won the  game ****");
				System.out.println("Game over!!!!");
				break;
			}else if(guess<num) {
				System.out.println("your number is low !!! Try againn!!!");
			}else {
				System.out.println("your number is  high !!! Try againn!!!");
				
				
			}
		
		}	
	}
}
