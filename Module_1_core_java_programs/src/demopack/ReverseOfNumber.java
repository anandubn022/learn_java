package demopack;

import java.util.Scanner;

public class ReverseOfNumber {

	public static void main(String[] args) {
		// reverse of a number
		
		System.out.println("Enter no : ");
		Scanner sc = new Scanner(System.in);
		int no = sc.nextInt();
		int num = no;
		int result = 0;
		while (no > 0) {
			int temp = no%10;
			result = (result*10) + temp;
			no = no/10;
			
		}
		System.out.println(result);

	}

}
