package associationpack;

class Engine {
	void start() {
		System.out.println("engine start");
	}
}

class Car{
	Engine e = new Engine();
	void drive() {
		e.start();
		System.out.println("car moving");
	}
}
public class CompositionDemo {

	public static void main(String[] args) {
		Car car = new Car();
		car.drive();
		

	}

}
