package demopack;

import java.util.Scanner;

public class SimpleCalculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		do {
			System.out.println("Enter operation \n 1.additon\n2.subtraction\n3.multiplication\n4.divison\n5.remainder\n6.stop program");
			int operation = sc.nextInt();
			int numOne=0;
			int numTwo=0;
			if (operation != 6) {
				System.out.println("enter no 1 : ");
				numOne = sc.nextInt();
				System.out.println("Enter second number ");
				numTwo = sc.nextInt();
			}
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
			case 6 :
				System.out.println("Program Stopped");
				System.exit(0);
				break;
			default:
				System.out.println("invlaid");
			}
//			using continue statement
			System.out.println("do you want to continue");
			sc.nextLine();
			int choice = sc.nextLine().charAt(0);
			if(choice =='y') {
				continue;
			}else {
				System.out.println("Program Stopped");
				break;
			}

			
		}while (true);
		
	}

}
