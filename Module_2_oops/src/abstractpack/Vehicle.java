package abstractpack;

abstract class Vehicle {
	static String manufacturer;
	String make;
	String brand;
	static {
		manufacturer = "Tata motors";
	}
	{
		make = "5 door hatchback city car";
	}
	Vehicle(String brand){
		this.brand = brand;
	}
	void showDetails() {
		System.out.println("manufacturer " + manufacturer);
		System.out.println("make " + make);
		System.out.println("brand " + brand);
	}
	abstract void run();
}

class Car extends Vehicle {
	int speed;

	public Car(String brand, int speed) {
		super(brand);
		this.speed = speed;
	}
	
	@Override
	void run() {
		System.out.println("Speed " + speed);
		
	}
}