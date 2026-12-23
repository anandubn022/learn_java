package inheritance.mutilevelpack;

public class MultiMain {
	public static void main(String[] args) {
		ElectricCar ev = new ElectricCar("exbrand", 10000);
		ev.charge();
		ev.drive();
		ev.start();
	}
}
