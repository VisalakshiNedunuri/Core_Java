package com.exception_handling;

//NumberFormatException
public class TestEH9 {

	public static void main(String[] args) {
        System.out.println("Main method started");
		
		String str="123";
		String str1="ten";
		try {
			int i=Integer.parseInt(str);
			System.out.println(i);
			int j=Integer.parseInt(str1);
			System.out.println(j);
		}catch(Exception e) {
			System.out.println(e.toString());
		}
		
		
		System.out.println("Main method ended");

	}

}
