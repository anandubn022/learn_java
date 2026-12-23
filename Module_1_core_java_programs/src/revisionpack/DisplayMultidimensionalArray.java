package revisionpack;

import java.util.Scanner;

public class DisplayMultidimensionalArray {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter no of rows ");
		int row = s.nextInt();
		System.out.println("enter no of columns ");
		int col = s.nextInt();
		int[][] arr = new int[row][col];
		for(int i=0; i<row; i++) {
			System.out.println("enter elements of row " + (i+1));
			for(int j=0; j<col; j++) {
				arr[i][j] = s.nextInt();
			}
		}
		System.out.println("matrix is");
		for(int[] m:arr) {
			for(int n:m) {
				System.out.print(n + " ");
			}
			System.out.println();
		}

	}

}
