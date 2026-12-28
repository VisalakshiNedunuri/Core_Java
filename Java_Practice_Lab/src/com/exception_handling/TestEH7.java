package com.exception_handling;

//StringIndexOutOfBoundsException
public class TestEH7 {

	public static void main(String[] args) {
        System.out.println("Main method started");
        
        String str="sriram";
        
        try {
        	Character c=str.charAt(9);
        }catch(Exception e) {
        	System.out.println(e.toString());
        }

		
		
		System.out.println("Main method ended");

	}

}
