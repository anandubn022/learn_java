package constructorpack;

class Test {
	int no;
	Test test;	// default value null
	boolean flag;
	byte byteValue;
	float amount;
}

public class DefaultConstructorTest {

	public static void main(String[] args) {
		Test obj = new Test();
		System.out.println(obj.no);
		System.out.println(obj.test);
		System.out.println(obj.flag);
		System.out.println(obj.byteValue);
		System.out.println(obj.amount);
	}

}
