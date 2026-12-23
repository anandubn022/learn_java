package revisionpack;

//import java.util.Arrays;
import java.util.Scanner;

public class MoveZeros {

	public static void main(String[] args) {
		// Write a program to move all zeros in an integer array to the end while maintaining the relative order of the non-zero elements.
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the number");
		int inputInt = s.nextInt();
		int len = 0;
		int inputDupe = inputInt;
		while (inputDupe != 0) {
			inputDupe /= 10;
			len++;
		}
		int[] inputArr = new int[len];
		for(int i=len-1; i>=0; i--) {
			int temp = inputInt%10;
			inputArr[i] = temp;
			inputInt /= 10;
		}
		s.close();
		int k = len - 1;
		for (int i = 0; i <= k;) { 
			if (inputArr[i] == 0) {
				for (int j = i; j < len - 1; j++) {
					inputArr[j] = inputArr[j+1];
				}
				inputArr[len-1] = 0;
				k--; 
			} else {
				i++; 
			}
		}
		//System.out.println(Arrays.toString(inputArr));
		for (int n : inputArr) {
			System.out.print(n);
		}
	}

}
