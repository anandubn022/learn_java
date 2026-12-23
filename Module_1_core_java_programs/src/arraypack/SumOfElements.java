package arraypack;

import java.util.Scanner;

public class SumOfElements {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int[] arr;
		int size;
		System.out.println("Enter array size : ");
		size = s.nextInt();
		arr = new int[size];
		System.out.println("Enter array elements : ");
		for (int i = 0; i<size; i++) {
			arr[i] = s.nextInt();
		}
		int sum = 0;
		
		for (int i=0; i<size; i++) {
			sum += arr[i];
		}
		System.out.println("sum : " + sum);
		s.close();

	}

}
