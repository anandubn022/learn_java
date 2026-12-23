package variablespack;

public class LocalVariables {

	// Userdefined method
	public void addition() {
		int a = 10;
		int b = 20;
		System.out.println("sum " + (a + b));

	}

	// userdefined parameterised method
	void sum(int x, int y) {

		System.out.println("sum " + (x + y));
	}

	public static void main(String[] args) {
		LocalVariables variables = new LocalVariables();
		variables.addition();
		variables.sum(20, 40);
	}

}