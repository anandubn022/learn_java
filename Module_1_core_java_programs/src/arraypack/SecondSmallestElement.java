package arraypack;

import java.util.Scanner;

public class SecondSmallestElement {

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
		int smallest = arr[0];
		for (int i = 0; i<size; i++) {
			if (smallest > arr[i]) {
				smallest = arr[i];
			}
		}
		int secondSmallest = arr[0];
		initialisationLoop:
		for (int i=1; i<size; i++) {
			if (secondSmallest == smallest) {
				secondSmallest = arr[i];
				break initialisationLoop;
			}
		}
		for (int i =0; i<size; i++) {
			if (secondSmallest > arr[i] && arr[i] != smallest) {
				secondSmallest = arr[i];
			}
		}
		System.out.println("second smallest : " + secondSmallest);
		s.close();


	}

}
