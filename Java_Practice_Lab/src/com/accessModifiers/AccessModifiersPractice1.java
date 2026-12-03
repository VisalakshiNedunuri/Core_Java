package com.accessModifiers;

 
public class AccessModifiersPractice1 {
	private int marks;

	public static void main(String[] args) {
		
		AccessModifiersPractice1 a=new AccessModifiersPractice1();
		
		a.marks=100;
		System.out.println(a.marks);
		
		Test t=new Test();
		t.name="abcd";
		t.age=22;
		System.out.println(t.name);
		System.out.println(t.age);
	}

}
class  Test{
	protected String name;
	protected int age;
}


