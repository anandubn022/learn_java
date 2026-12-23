package arraypack;

public class EnchancedForLoop {

	public static void main(String[] args) {
		int[] arr = {1,2,3,4};
		System.out.println("elements are ");
		for (int num:arr) {
			num = 5;
			System.out.println(num);
		}
		System.out.println("elements are ");
		for(int i=0; i<4; i++) {
			System.out.println(arr[i]);
		}

	}

}
