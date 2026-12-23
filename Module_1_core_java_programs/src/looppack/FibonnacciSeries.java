package looppack;

public class FibonnacciSeries {

	public static void main(String[] args) {
		int n = 10;
		int a = 0;
		int b = 1;
		int c;
		System.out.println(a + "\n" + b);
		for (int i = 2; i<= 10; i++) {
			c = a+b;
			System.out.println(c);
			a = b;
			b = c;
		}

	}

}
