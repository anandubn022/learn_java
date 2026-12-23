package decisionpack;

public class SimpleIf {

	public static void main(String[] args) {
		int age = 20;
		
		if (age > 18) {
			
			System.out.println("Welcome to vote");
			
		} else {
			
			System.out.println("Not eligible to vote");
		}
		
		int numOne = 110;
		int numTwo = 200;
		
		if (numOne > numTwo) {
			
			System.out.println(numOne + " is largest");
		} else {
			
			System.out.println(numTwo + " is largest");
		}

	}

}
