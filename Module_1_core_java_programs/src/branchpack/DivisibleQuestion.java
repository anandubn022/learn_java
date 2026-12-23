package branchpack;

public class DivisibleQuestion {

	public static void main(String[] args) {
		// find the first number divisible by 2 and 6 in the range 21 to 50
		int i = 21;
		for (; i<= 50; i++) {
			if (i%2 == 0 && i%6 == 0) {
				break;
			}
		}
		
		System.out.println("output " + i);

	}

}
