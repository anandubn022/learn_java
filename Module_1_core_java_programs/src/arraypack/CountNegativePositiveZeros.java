package arraypack;


public class CountNegativePositiveZeros {

	public static void main(String[] args) {
		
		int[] arrOne = {10, 3 , -4, 0,2,8,-6,0,11,-12,34,0,-7};
		int countPositive=0, countNegative=0, countZero = 0;
		for (int n : arrOne) {
			if (n >0) {
				countPositive++;
			}else if (n < 0) {
				countNegative++;
			} else {
				countZero++;
			}
		}
		System.out.println("Count of zero : " + countZero + "\nCount of Positives : " + countPositive + "\nCountofNegatives : " + countNegative);
		

	}

}
