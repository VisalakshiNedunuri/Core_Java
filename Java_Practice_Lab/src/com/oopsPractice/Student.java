package com.oopsPractice;

//Encapsulation--> hiding the data  and providing controlled access using setters and  getters
public class Student {
	
	private int studentid;
	private String studentname;
	private String gender;
	private int age;
	private int marks;
	
		
	@Override
	public String toString() {
		return "Student [studentid=" + studentid + ", studentname=" + studentname + ", gender=" + gender + ", age="
				+ age + ", marks=" + marks + "]";
	
	}
	public int getStudentid() {
		return studentid;
	}
	
	public void setStudentid(int studentid) {
		this.studentid = studentid;
	}
	public String getStudentname() {
		return studentname;
	}
	public void setStudentname(String studentname) {
		this.studentname = studentname;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		if(age>5) {
			this.age = age;
		}else {
			System.out.println("Age must be greater than 5");
			
		}
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}

}
