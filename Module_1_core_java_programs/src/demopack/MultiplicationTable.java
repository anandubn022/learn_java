//Write a program to accept three numbers from keyboard input (e.g., start, end, and no).
//Print the multiplication table of the number within this range. 

package demopack;
import java.util.Scanner;
public class MultiplicationTable {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Start : ");
		int start = sc.nextInt();
		System.out.println("end : ");
		int end = sc.nextInt();
		System.out.println("no : ");
		int no = sc.nextInt();
		
		while (start <= end) {
			System.out.println(start + " * " + no + " = " + (start*no));
			start++;
		}
		
		sc.close();
	}

}
