package arraypack;
import java.util.Scanner;

public class LargestElementMultiDimensionArray {

	public static void main(String[] args) {
		//find largest element of a 3* 3 matrix
		Scanner s = new Scanner(System.in);
		int[][] arr = new int[3][3];
		System.out.println("enter elements ");
		for (int i=0; i<3; i++) {
			for (int j=0; j<3; j++) {
				arr[i][j] = s.nextInt();
			}
		}
		int largest = arr[0][0];
		for (int i = 0; i<3; i++) {
			for (int j=0; j<3; j++) {
				if (arr[i][j] > largest) {
					largest = arr[i][j];
				}
			}
		}
		System.out.println("largest : " +largest);
		s.close();

	}

}
