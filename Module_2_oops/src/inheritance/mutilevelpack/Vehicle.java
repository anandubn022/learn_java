package inheritance.mutilevelpack;

public class Vehicle {	//	level 1 base class
	String brand;
	public Vehicle(String brand) {
		this.brand = brand;
	}
	void start() {
		System.out.println("Vehicle is starting");
	}
}

class Car extends Vehicle {	//	level 2 intermediate class
	String fuelType;
	Car(String brand, String fuelType) {	//	call vehicle constructor
		super(brand);
		this.fuelType = fuelType;
	}
	void drive() {
		System.out.println(brand + " car runs on " + fuelType);
	}
}
class ElectricCar extends Car {
	int batteryCapacity;
	public ElectricCar(String brand, int batteryCapacity) {
		super(brand, "Electricity");
		this.batteryCapacity = batteryCapacity;
	}
//	public ElectricCar(String brand, String fuelType, int batteryCapacity) {
//		super(brand, fuelType);
//		this.batteryCapacity = batteryCapacity;
//	}
	void charge() {
		System.out.println(brand + " electric car charging with " + batteryCapacity);
	}
}