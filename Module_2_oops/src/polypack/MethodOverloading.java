package polypack;

public class MethodOverloading {
	int sum() {
		return 10+20;
	}
	int sum(int a, int b) {
		return a+b;
	}
	void sum(double a, int b, int c) {
		System.out.println("sum " + (a+b+c)); 
	}

	public static void main(String[] args) {
		MethodOverloading obj = new MethodOverloading();
		System.out.println("sum " + obj.sum()); 
		System.out.println("sum " + obj.sum(20, 30)); 
		obj.sum(2.2, 30,10);

	}

}
