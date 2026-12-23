package branchpack;

public class SumWithBreak {

	public static void main(String[] args) {
		// sum of first 10 natural numbers. break the operation when sum > 25
		int sum = 0;
		for (int i = 1; i<=10; i++) {
			sum += i;
			if (sum > 25) {
				break;
			}
		}
		System.out.println("output " + sum);

	}

}
