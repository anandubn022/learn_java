package arraypack;

import java.util.Scanner;

public class GreatestNumber {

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
		int largest = arr[0]; 
		System.out.println("Array is : ");
		for (int i=1; i<size; i++) {
			if(largest<arr[i]) {
				largest = arr[i];
			}
		}
		System.out.println("largest is : " + largest);
		s.close();

	}

}
