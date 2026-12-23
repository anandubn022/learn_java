package looppack;

public class CountOddAndEven {

	public static void main(String[] args) {
		int odd = 0, even = 0;
		for (int i = 1; i<= 25; i++) {
			if (i%2 == 0) {
				even++;
			}else {
				odd++;
			}
		}
		
		System.out.println("Odd : " + odd + "\neven : " + even);
	}

}
