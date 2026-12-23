package arraypack;
import java.util.Scanner;

public class EvenValuesInArray {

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
		System.out.println("Array is : ");
		for (int i=0; i<size; i++) {
			if(arr[i] %2 ==0) {
				System.out.println(arr[i] + " ");
			}
		}
		s.close();

	}

}
