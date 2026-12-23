package looppack;
import java.util.Scanner;
public class PrimeNumberProgram {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number : ");
		int num = sc.nextInt();
		boolean output = true;
		if (num <= 1) {
			output = false;
		} else {
			CheckPrimeLoop:
			for (int i = 2; i<num; i++) {
				if (num % i == 0) {
					output = false;
					break CheckPrimeLoop;
				}
			}
		}
		if (output) {
			System.out.println(num + " is a prime number");
		} else {
			System.out.println(num + " is not a prime number");
		}
		sc.close();
	}

}
