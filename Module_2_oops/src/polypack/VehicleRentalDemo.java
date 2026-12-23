//Vehicle Rental System
//Create a parent class Vehicle with a method calculateRent(int days). Override it in Car, Bike, and Bus.
//Requirements:
//Car rent: ₹2,000 per day.
//Bike rent: ₹500 per day.
//Bus rent: ₹5,000 per day.
//Accept the number of rental days and calculate the total rent
package polypack;
class Vehicle {
	public void calculateRent(int days) {
		System.out.println("calculating rent for " + days + " days");
	}
}
class Car extends Vehicle {
	@Override
	public void calculateRent(int days) {
		super.calculateRent(days);
		System.out.println("Rent " + (days*2000));
	}
}
class Bike extends Vehicle {
	@Override
	public void calculateRent(int days) {
		super.calculateRent(days);
		System.out.println("Rent " + (days*500));
	}
}
class Bus extends Vehicle {
	@Override
	public void calculateRent(int days) {
		super.calculateRent(days);
		System.out.println("Rent " + (days*5000));
	}
}
public class VehicleRentalDemo {
	public static void main(String[] args) {
		Vehicle v1 = new Car();
		Vehicle v2 = new Bike();
		Vehicle v3 = new Bus();
		v1.calculateRent(4);
		v2.calculateRent(6);
		v3.calculateRent(9);
	}
}
