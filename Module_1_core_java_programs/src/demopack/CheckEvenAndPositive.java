package demopack;
import java.util.Scanner;
public class CheckEvenAndPositive {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a number");
		int number = sc.nextInt();
		if (number > 0) {
			System.out.println(number + " is positive");
			if (number % 2 == 0) {
				System.out.println(number + " is even");	
			} else {
				System.out.println(number + " is not even");
			}
		} else {
			System.out.println(number + " is not postive");
		}
		sc.close();
	}

}
