package methodpack;

public class MethodDemo {
	
	public void methodOne() {
		System.out.println("user defined method return type n without parameters");
	}
	
	void methodTwo(String name) {	// name - formal parameters, local variables
		System.out.println("hi my name is " + name);
	}
	
	int methodThree() {
		System.out.println("lets do maths");
		return 1+2;
	}
	
	String methodFour (String name, int age) {
		return "My name is " + name + " I am " + age; 
	}

	public static void main(String[] args) {
		MethodDemo demo = new MethodDemo();
		demo.methodOne();
		demo.methodTwo("qwerty");
		System.out.println(demo.methodThree());
		System.out.println(demo.methodFour("qwerty", 110));
		int num = demo.methodThree();
		String data = demo.methodFour("qwerty", 110);
		System.out.println(num);
		System.out.println(data);
		
		
	}

}
