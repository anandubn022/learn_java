package thispack;

class Demo {

	Demo(Test test) {
		System.out.println(test);
	}
}

class Test {
	Test() {
// System.out.println("hi");
		Demo d = new Demo(this);
	}
}

public class ThisParameterInConstructorCall {
	public static void main(String[] args) {
		Test obj = new Test();
	}
}