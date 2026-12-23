package arraypack;

import java.util.Arrays;

public class MultiDimensionalArray {

	public static void main(String[] args) {
		String[][] names = {
				{"mr.", "mrs.", "ms."},
				{"anju", "akhil"}
		};
		System.out.println(names[0][0] + names[1][1]);
		System.out.println(names[0][1] + names[1][0]);
		System.out.println(names[0][2] + names[1][0]);
		
		for(int r = 0; r < names.length; r++) {	// or give numerical value of length in condition
			for (int c=0; c<names[r].length; c++) {
				System.out.println(names[r][c] + "");
			}
		}
		
		for (String[] n : names) {
			System.out.println(Arrays.toString(n));
			for (String name : n) {
				System.out.println(name);
			}
		}
	}

}
