package arraypack;

import java.util.Scanner;

public class ReadTwoDArray {
	public static void main(String[] args) {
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
		System.out.println("array is ");
		for (int i=0; i<r; i++) {
			for(int j=0; j < c; j++) {
				System.out.println(TwoDArray[i][j]);
			}
		}
		s.close();
		
	}

}
