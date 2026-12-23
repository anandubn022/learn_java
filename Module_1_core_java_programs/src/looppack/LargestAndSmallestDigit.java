package looppack;

public class LargestAndSmallestDigit {

	public static void main(String[] args) {
		int num = 1893;
		int smallest = 9;
		int largest = 0;
		while(num > 0) {
			int temp = num%10;
			if (temp < smallest) {	
				smallest = temp;
			}
			if (temp > largest) {
				largest = temp;
			}
			num/=10;
		}
		System.out.println("Smallest " + smallest + " Largest " + largest);
	}

}
