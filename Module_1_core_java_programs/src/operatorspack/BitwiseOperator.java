package operatorspack;

public class BitwiseOperator {

	public static void main(String[] args) {
		int numOne = 12;
		int numTwo = 25;
		
		System.out.println((numOne & numTwo) + " in binary " + (Integer.toBinaryString(numOne & numTwo))); // and
		
		System.out.println((numOne | numTwo) + " in binary " + (Integer.toBinaryString(numOne | numTwo)));	//or
		
		System.out.println((numOne ^ numTwo) + " in binary " + (Integer.toBinaryString(numOne ^ numTwo)));	//xor
	}

}
