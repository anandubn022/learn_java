package operatorspack;

public class ShiftOperator {

	public static void main(String[] args) {
		int result;
		int num = 5;
		
		System.out.println("Binary of " + num + " is "+ Integer.toBinaryString(num));
		result = num >> 3;	//right shift
		System.out.println("right shift by 3 : " + result + " binary is " + Integer.toBinaryString(result));
		result = num << 3;	//left shift
		System.out.println("left shift by 3 : " + result + " binary is " + Integer.toBinaryString(result));
	}

}
