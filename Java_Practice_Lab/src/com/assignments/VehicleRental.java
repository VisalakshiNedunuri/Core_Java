package com.assignments;

class Vehicle{

	String brand;
	String model;
	double rentPerDay;

	public Vehicle(String brand, String model, double rentPerDay) {
		super();
		this.brand = brand;
		this.model = model;
		this.rentPerDay = rentPerDay;
	}

	double calculateRentalCost(int days) {
        return rentPerDay * days;
    }

}

class Car extends Vehicle{
	int numberOfSeats;

	Car(String brand, String model, double rentPerDay, int numberOfSeats) {
        super(brand, model, rentPerDay);
        this.numberOfSeats = numberOfSeats;
    }


}

class LuxuryCar extends Car{
	double chauffeurCharges;

	public LuxuryCar(String brand, String model, double rentPerDay, int numberOfSeats,double chauffeurCharges) {
		super(brand, model, rentPerDay, numberOfSeats);
		this.chauffeurCharges=chauffeurCharges;
	}

	@Override
	double calculateRentalCost(int days) {
        return (rentPerDay + chauffeurCharges) * days;
    }


}

public class VehicleRental {
    public static void main(String[] args) {
        LuxuryCar car = new LuxuryCar(
            "BMW", "7 Series", 5000, 5, 1000
        );

        int days = 5;

        double totalCost = car.calculateRentalCost(days);

        System.out.println("Brand: " + car.brand);
        System.out.println("Model: " + car.model);
        System.out.println("Number of seats: " + car.numberOfSeats);
        System.out.println("Rent per day: " + car.rentPerDay);
        System.out.println("Chauffeur charges per day: " + car.chauffeurCharges);
        System.out.println("Rental duration: " + days + " days");
        System.out.println("Total rental cost: Rs. " + totalCost);
    }
}