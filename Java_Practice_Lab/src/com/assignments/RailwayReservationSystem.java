package com.assignments;

import java.util.Scanner;

public class RailwayReservationSystem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
	//	int[] seat=new int[10];
		int[] seat= {0,0,1,1,0,0,1,1,1,0};
		
		
		int choice;
		
		do {
			System.out.println("********** Choose ur choice ***********");
			System.out.println("1.seats availability");
			System.out.println("2.seats booked");
			System.out.println("3.seat reservation");
			System.out.println("4.seat cancel");
			System.out.println("5.Exit");
			System.out.println("**************************************");
			System.out.print("Enter ur choice:");
			choice=sc.nextInt();
			
			
			switch(choice) {
			case 1:
				System.out.println("******** CHECHKING AVAILABILITY *************");
				int count1=0;
				for(int i=0;i<seat.length;i++) {
					if(seat[i]==1) {
						count1++;
						System.out.println("Seat No :"+(i+1)+" is avaliable" );
					}
				}
				System.out.println("Total no of seats availale are "+count1);
				break;
				
			case 2:
				System.out.println("**********CHECHKING BOOKED SEATS***********");
				int count2=0;
				for(int i=0;i<seat.length;i++) {
					if(seat[i]==0) {
						count2++;
						System.out.println("Seat No :"+(i+1)+" is booked" );
					}
				}
				System.out.println("Total no of seats booked are "+count2);
				break;
				
			case 3:
				System.out.println("********** SEAT RESERVATION *******************");
				System.out.print("Enter the seat number u want to book : ");
				int seatNo=sc.nextInt();
				
				if(seatNo<1 || seatNo>seat.length) {
					System.out.println("Invalid seat Number!!!");
				}else {
					
					if(seat[seatNo-1]==1) {
						seat[seatNo-1]=0;
						System.out.println("Your reservation for  seat no "+(seatNo)+" is successful");
					}else {
						System.out.println("The seat "+seatNo+"is already booked");
					}
				}
				break;
			case 4:
				System.out.println("************ SEATS CANCELLATION *****************");
				System.out.print("Enter the seat number want to cancel  : ");
				int seatNum=sc.nextInt();
				
				if(seatNum<1 || seatNum>seat.length) {
					System.out.println("Invalid seat Number!!!");
				}else {
					
					if(seat[seatNum-1]==0) {
						seat[seatNum-1]=1;
						System.out.println("Your Cancellation for  seat no "+(seatNum)+" is successful");
					}else {
						System.out.println("The seat "+seatNum+" is not booked,cancellation not possible");
					}
				}
				break;
			case 5:
				System.out.println("*************** THANK YOU FOR  VISITING **********************");
				break;
			default:
				System.out.println("Invalid choice!!!! Enter a valid choice");
			}
			System.out.println("************************************************************");
			if (choice != 5) {
                System.out.print("Do you want to continue? (Y/N): ");
                String yn = sc.next();

                if (yn.equalsIgnoreCase("n")) {
                    choice = 5;
                    System.out.println("Thank you for visiting!");
                } else if (!yn.equalsIgnoreCase("y")) {
                    choice = 5;
                    System.out.println("Invalid response. Exiting program.");
                }
            }
			
		}while(choice !=5);

	}

}
