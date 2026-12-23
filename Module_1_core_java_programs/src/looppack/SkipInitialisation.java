package looppack;

public class SkipInitialisation {

	public static void main(String[] args) {
		//skip initialisation
		int i = 1;
		for (;i<=10; i++) {
			System.out.println(i);
		}
		int j;
		for (j=1; j<=10; j++) {
			System.out.println(j);
		}
		
		//skip condition
		for (i = 0;;i++) {
			if (i<=5) {
				System.out.println(i);
			}else {
				break;
			}
		}
		
		//skip iteration
		
		for (int k = 0; k<=10;) {
			System.out.println(k);
			k++;
		}
	}

}
