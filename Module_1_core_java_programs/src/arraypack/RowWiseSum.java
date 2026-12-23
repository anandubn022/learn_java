package arraypack;

import java.util.Scanner;

public class RowWiseSum {

	public static void main(String[] args) {
		//Find row wise sum of multidimentinal array
		
		Scanner s = new Scanner(System.in);
		System.out.println("no of rows ");
		int r = s.nextInt();
		System.out.println("no of columns ");
		int c = s.nextInt();
		int[][] TwoDArray = new int[r][c];
		System.out.println("Enter elements ");
		for (int i=0; i<r; i++) {
			for (int j = 0; j<c; j++) {
				System.out.println("element at " + i +","+ j);
				TwoDArray[i][j] = s.nextInt();
				
			}
		}
		for (int i=0; i<r; i++) {
			int sum = 0;
			for (int j = 0; j < c; j++) {
				sum += TwoDArray[i][j];
			}
			System.out.println( " sum of row " + i + " is " + sum );
		}
		s.close();

	}

}
