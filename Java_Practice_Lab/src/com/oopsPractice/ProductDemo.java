package com.oopsPractice;

class Product {
	int productId;
	String productName;
	double price;
	
	
	public Product(int productId, String productName, double price) {
		this.productId = productId;
		this.productName = productName;
		this.price = price;
	}
	
	void displayDetails() {
		System.out.println("Product ID:"+productId);
		System.out.println("Product Name:"+productName);
		System.out.println("Product Price:"+price);
		
	}
}

class Electronics extends Product{
	String brand;
	double warrenty;
	
	public Electronics(int productId, String productName, double price,String brand, double warrenty) {
		super(productId, productName, price);
		this.brand = brand;
		this.warrenty = warrenty;
	}
	
	@Override
	void displayDetails() {
		super.displayDetails();
		System.out.println("Brand:"+brand);
		System.out.println("Warrenty:"+warrenty+" years");
	}
	
}
class Mobile extends Electronics{
	int ram;
	int storage;
	
	public Mobile(int productId, String productName, double price, String brand, double warrenty, int ram,
			int storage) {
		super(productId, productName, price, brand, warrenty);
		this.ram = ram;
		this.storage = storage;
	}
	
	@Override
	void displayDetails() {
		super.displayDetails();
		System.out.println("Ram:"+ram+" GB");
		System.out.println("Storage:"+storage+" GB");
	}
}


class ProductDemo{
	public static void main(String[] args){
		Mobile mb=new Mobile(123,"vivoy20",30000.0,"Vivo",2.0,32,64);
		mb.displayDetails();
	}
}