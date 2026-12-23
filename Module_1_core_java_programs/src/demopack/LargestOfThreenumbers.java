package demopack;

public class LargestOfThreenumbers {

	public static void main(String[] args) {
		int numOne = 1000;
		int numTwo = 200;
		int numThree = 30;
		
		String result = (numOne > numTwo) ? (numOne > numThree)?numOne+" is largest":numThree+" is largest" : (numTwo > numThree)?numTwo+" is largest" : numThree+" is largest";
		System.out.println(result);
	}

}
