package polypack;

public class MainOverloadDemo {
	public static void main(int num) {
		System.out.println(num);
	}
	public void main(String message) {
		System.out.println("message");
	}
	public static double main() {
		return 3.14;
	}

	public static void main(String[] args) {
		System.out.println("main method with String[] args");
		main(10);
		MainOverloadDemo md = new MainOverloadDemo();
		md.main("hello");
		System.out.println("pi value " + main());
		

	}

}
