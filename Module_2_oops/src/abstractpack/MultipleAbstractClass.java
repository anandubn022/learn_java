package abstractpack;

abstract class DemoVehicle {
	abstract void start();
	abstract void stop();
	
}

abstract class DemoCar extends DemoVehicle {
	@Override
	void stop() {
		System.out.println("car stops with brakes");
	}
}

class DemoMaruti extends DemoCar {
	@Override
	void start() {
		System.out.println("maruti starts with a key");
		
	}
}


public class MultipleAbstractClass {

	public static void main(String[] args) {
		DemoMaruti maruti = new DemoMaruti();
		maruti.start();
		maruti.stop();

	}

}
