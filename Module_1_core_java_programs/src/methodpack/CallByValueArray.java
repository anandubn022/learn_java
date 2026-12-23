package methodpack;

import java.util.Arrays;

public class CallByValueArray {
	
	void changeElement(int[] arr) {
		arr[0] = 4;
		arr[1] = 5;
		System.out.println("in changeElements()" + Arrays.toString(arr));
	}

	public static void main(String[] args) {
		int[] arr = {1,2,3};
		System.out.println("in main before function call " + Arrays.toString(arr));
		CallByValueArray obj = new CallByValueArray();
		obj.changeElement(arr);
		System.out.println("in main after function call " + Arrays.toString(arr));

	}

}
