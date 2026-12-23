package arraypack;
import java.util.Scanner;
public class StringArray {

	public static void main(String[] args) {
		String[] arr = new String[5];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 5 strings ");
		for (int i=0; i<arr.length; i++) {
			arr[i] = sc.nextLine();
		}
		System.out.println("Strings are ");
		for (String n:arr) {
			System.out.println(n);
		}
		sc.close();
	}

}
