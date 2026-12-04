package com.copyPractice;

class Student implements Cloneable{
	int id;
	String name; //immutable
	Address address; //mutable
	
	public Student(int id, String name, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
	
}

class Address{
	String city;

	public Address(String city) {
		super();
		this.city = city;
	}
	
}

public class ShallowCopy extends Object{

	public static void main(String[] args) throws CloneNotSupportedException{
		
		Address add=new Address("Hyderabad");
		Student s=new Student(1,"sriram",add);
		
		System.out.println(s.id); //1
		System.out.println(s.name); //sriram
		System.out.println(s.address.city); //hyderabad
		
		System.out.println("************************************");
		
		Student s1=(Student) s.clone();
		
		System.out.println(s1.id); //1
		System.out.println(s1.name); //sriram
		System.out.println(s1.address.city); //hyderabad
		
		System.out.println("************************************");
		
		s1.address.city="Banglore";
		System.out.println(s1.address.city); //banglore
		System.out.println(s.address.city); //banglore
		
	    System.out.println("************************************");
		
		s1.name="raghav";
		System.out.println(s1.name); //raghav
		System.out.println(s.name); //sriram
				

	}

}
