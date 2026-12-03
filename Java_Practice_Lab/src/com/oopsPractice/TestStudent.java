package com.oopsPractice;

public class TestStudent {

	public static void main(String[] args) {
		Student s=new Student();
		
		s.setStudentid(10001);
		s.setStudentname("Rose");
		s.setGender("female");
		s.setAge(22);
		s.setMarks(100);
		
		System.out.println(s.getStudentid());
		System.out.println(s.getStudentname());
		System.out.println(s.getGender());
		System.out.println(s.getAge());
		System.out.println(s.getMarks());
		
		System.out.println("****************************");
		
		Student s1=new Student();
		
		s1.setStudentid(10002);
		s1.setStudentname("lotus");
		s1.setGender("female");
		s1.setAge(25);
		s1.setMarks(100);
		
		System.out.println(s1.getStudentid());
		System.out.println(s1.getStudentname());
		System.out.println(s1.getGender());
		System.out.println(s1.getAge());
		System.out.println(s1.getMarks());
		
		System.out.println("*******************************");
		
		s.setStudentid(10003);
		s.setStudentname("lilly");
		System.out.println(s.toString());
		
	}

}
