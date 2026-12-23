package variablespack;

public class Maths {

	public void addition(int x, int y) {
		System.out.println("sum is " + (x + y));
	}

	public void subtraction (int x, int y ) {
		System.out.println("difference is " + (x-y));
	}

	public void product(int x, int y) {
		System.out.println("product is " + (x * y));

	}

	public void Division(int x, int y) {
		System.out.println("quotient is " + (x / y));
	}

	public static void main(String[] args) {
		Maths mathsObject = new Maths();
		mathsObject.addition(20, 30);
		mathsObject.subtraction(50, 10);
		mathsObject.product(20, 10);
		mathsObject.Division(90, 30);
	}

}
