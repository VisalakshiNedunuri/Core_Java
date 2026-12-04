package com.copyPractice;

class Employee{
	int id;
	String name;
	Address1 address;
	
	public Employee(int id, String name, Address1 address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}
	
	public Employee(Employee emp) {
		this.id =emp. id;
		this.name = emp.name;
		this.address = new Address1(emp.address);
	}
	
	
	
}
class Address1{
	String city;

	public Address1(String city) {
		super();
		this.city = city;
	}
	
	public Address1(Address1 add) {
		this.city=add.city;
		
	}
	
}


public class DeepCopy {

	public static void main(String[] args) {
		
		Address1 add=new Address1("Hyderabad");
		Employee emp1=new Employee(1,"sriram",add);
		
		System.out.println(emp1.id);
		System.out.println(emp1.name);
		System.out.println(emp1.address.city);
		System.out.println("-----------------------------");

		Employee emp2 = new Employee(emp1);
		System.out.println(emp2.id);
		System.out.println(emp2.name);
		System.out.println(emp2.address.city);
		System.out.println("-----------------------------");

		emp2.address.city = "Amalapuram";
		System.out.println(emp2.address.city);// Amalapuram
		System.out.println(emp1.address.city);//
		
	}

}
