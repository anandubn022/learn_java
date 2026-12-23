package methodpack;

public class RemoveDupes {
	public static int k = 0;
	
	int[] removeDupes(int[] arr) {
		int[] elements = new int[arr.length];
		
		for (int i = 0; i<arr.length; i++) {
			boolean flag = false;
			for (int j = 0; j<RemoveDupes.k; j++) {
				if (elements[j] == arr[i]) {
					flag = true;
				}
			}
			if (!flag) {
				elements[RemoveDupes.k] = arr[i];
				RemoveDupes.k++;
			}
		}
		
		return elements;
	}

	public static void main(String[] args) {
		// Remove Duplicate elements from the array using method
		int[] arr = {21,1,4,23,1,4,56,32};
		RemoveDupes obj = new RemoveDupes();
		int[] result = obj.removeDupes(arr);
		for (int i = 0; i<RemoveDupes.k; i++) {
			System.out.print(result[i] + " ");
		}

	}

}
