package demopack;
import java.util.Scanner;
public class Calculation {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter operation \n 1.additon\n2.subtraction\n3.multiplication\n4.divison\n5.remainder");
		int operation = sc.nextInt();
		System.out.println("Enter first number ");
		int numOne = sc.nextInt();
		System.out.println("Enter second number ");
		int numTwo = sc.nextInt();
		
		switch(operation) {
		case 1 : 
			System.out.println(numOne+numTwo);
			break;
		case 2 : 
			System.out.println(numOne-numTwo);
			break;
		case 3 : 
			System.out.println(numOne*numTwo);
			break;
		case 4 : 
			System.out.println(numOne/numTwo);
			break;
		case 5 : 
			System.out.println(numOne%numTwo);
			break;
		default:
			System.out.println("invlaid");
		}
		
		sc.close();

	}

}
