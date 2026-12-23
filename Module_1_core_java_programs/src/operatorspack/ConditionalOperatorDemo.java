package operatorspack;

public class ConditionalOperatorDemo {

	public static void main(String[] args) {
		int num;
		int resultOne;
		
		num = 10;
		resultOne = (num == 1) ? 20 : 30;
		System.out.println(resultOne);
		boolean resultTwo = (num == 10) ? true : false;
		System.out.println(resultTwo);
		
		String resultThree = (num == 1) ? "Num is one" : "Num is not one";
		System.out.println(resultThree);
	}

}
