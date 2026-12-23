package arraypack;

public class SearchElement {

	public static void main(String[] args) {
		int[] arrOne = {12,45, 32, 21, 10};
		boolean flag = false;
		for (int i=0; i<5; i++) {
			if(32 == arrOne[i]) {
				flag = true;
			}
		}
		if(flag) {
			System.out.println("32 is found");
		} else {
			System.out.println("32 is not found");
		}

	}

}
