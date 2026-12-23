package revisionpack;

import java.util.Scanner;

public class ExplicitCastCharAndInt {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter character ");
		char a = s.nextLine().charAt(0);
		System.out.println("Enter integer ");
		int b = s.nextInt();
		int rInt = a+b;
		char rChar = (char)rInt;
		System.out.println("Character result " + rChar);
		System.out.println("Integer result " + rInt);
		s.close();

	}

}
