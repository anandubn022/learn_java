package revisionpack;

public class FizzBuzz {

	public static void main(String[] args) {
		for (int i = 1; i<101; i++) {
			if (i % 3 == 0) {
				if (i % 5 == 0) {
					System.out.print("FizzBuzz,");
				} else {
					System.out.print("Fizz,");
				}
			} else if (i % 5 == 0) {
				System.out.print("Buzz,");
			} else {
				System.out.print(i + ",");
			}
		}
	}
}
