package arraypack;

import java.util.Scanner;

public class AddTwoxTwoMatrices {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("no of rows ");
		int r = s.nextInt();
		System.out.println("no of columns ");
		int c = s.nextInt();
		int[][] TwoDArrayOne = new int[r][c];
		int[][] TwoDArrayTwo = new int[r][c];
		System.out.println("Enter elements for array 1 ");
		for (int i=0; i<r; i++) {
			for (int j = 0; j<c; j++) {
				System.out.println("element at " + i +","+ j);
				TwoDArrayOne[i][j] = s.nextInt();
				
			}
		}
		System.out.println("Enter elements for array 2 ");
		for (int i=0; i<r; i++) {
			for (int j = 0; j<c; j++) {
				System.out.println("element at " + i +","+ j);
				TwoDArrayTwo[i][j] = s.nextInt();
				
			}
		}
		System.out.println("sum is :");
		for (int i=0; i<r; i++) {
			for (int j=0; j<c; j++) {
				System.out.println(TwoDArrayOne[i][j] + TwoDArrayTwo[i][j]);
			}
		}
		s.close();

	}

}
