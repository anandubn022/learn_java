package revisionpack;

import java.util.Scanner;

public class PassOrFail {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter mark ");
		int mark = s.nextInt();
		String result = (mark >= 40) ? ("Pass") : ("Fail");
		System.out.println(result);
		s.close();

	}

}
