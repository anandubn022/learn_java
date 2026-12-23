package arraypack;

public class FrequencyOfEachElement {

	public static void main(String[] args) {
		int[] arr = {10,22,31,22,10,34,56,31};
		
		int[] elements = new int[arr.length];
		
		int k = 0;
		for (int n : arr) {
			boolean flag = false;	// if 0 it is not in elements or 1 if it is
			goThroughElements:
			for (int i = 0; i<k; i++) {
				if (n==elements[i]) {
					flag =true;
					break goThroughElements;
				}
			}
			if (!flag) {
				elements[k] = n;
				k++;
			}
		}
			
		for ( int i = 0; i<k; i++) {
			int count = 0;
			int j = 0;
			while(j<arr.length) {
				if (elements[i] == arr[j]) {
					count++;
				}
				j++;
			}
			System.out.println(elements[i] + " : " + count);
		}

	}

}
