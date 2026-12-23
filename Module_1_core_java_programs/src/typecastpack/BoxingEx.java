package typecastpack;

public class BoxingEx {
	public static void main(String []args) {
		//autoboxing
		int num = 100;
		Integer number = num;
		System.out.println("object value " + number);
		System.out.println("primitive value " + num);
		//unboxing
		Integer n = 1000;
		int newN = n;
		System.out.println("object value " + n);
		System.out.println("primitive value " + newN);
	}
}
