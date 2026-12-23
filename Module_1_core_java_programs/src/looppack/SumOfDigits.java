package looppack;

public class SumOfDigits {

	public static void main(String[] args) {
		int digits = 76543;
		int num = digits;
		int output = 0;
		while (num != 0) {
			int temp = num%10;
			output += temp;
			num /= 10;
		}
		System.out.println("output " + output);

	}

}
