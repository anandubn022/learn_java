package arraypack;
import java.util.Arrays;

public class ArrayDemo {

	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5};
		System.out.println("array elements are : " + arr);
		System.out.println("array elements are : " + Arrays.toString(arr));
		System.out.println("array elements are : ");
		for (int i = 0; i<arr.length; i++) {
			System.out.println(arr[i]);
		}
		
		int[] arr1 = new int[10];
		arr1[1] = 10;
		arr1[3] = 20;
		arr1[6] = 40;
		arr1[9] = 50;
		System.out.println("array1 elements are : ");
//		for (int i = 0; i<arr1.length; i++) {
//			System.out.println(arr1[i]);
//		}
		//for each loop or enhanced for loop
		for(int n : arr1) {
			System.out.println(n);
		}
	}

}
