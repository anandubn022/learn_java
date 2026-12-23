package looppack;
import java.util.Scanner;
public class PalindromeNumberProgram {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter a number");
		int num = s.nextInt();
		int palindrome = 0;
		int numDupe = num;
		while (num >0) {
			int temp  = num%10;
			palindrome = palindrome*10 + temp;
			num /= 10;
		}
		if (palindrome == numDupe) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not Palindrome");
		}
		s.close();

	}

}
