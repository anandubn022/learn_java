package branchpack;

public class LabeledForLoop {

	public static void main(String[] args) {
		outerLoop:
		for (int i=1; i<=3; i++) {
			System.out.println("i : " + i);
			innerLoop:
			for(int j = 1; j<=3; j++) {
				System.out.println("j : " + j);
				if (j==2) {
					System.out.println("break innerloop when j is 2");
					break innerLoop;
				}
			
			}
			
			if(i==2) {
				System.out.println("break outerloop when i is 2");
				break outerLoop;
			}
		}

	}

}
