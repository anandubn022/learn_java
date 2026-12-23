package revisionpack;

import java.util.Scanner;

public class WeekdayOrWeekend {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter number ");
		int num = s.nextInt();
		s.close();
		switch(num) {
		case 1:
			System.out.println("Weekend");
			break;
		case 2:
			System.out.println("Weekday");
			break;
		case 3:
			System.out.println("Weekday");
			break;
		case 4:
			System.out.println("Weekday");
			break;
		case 5:
			System.out.println("Weekday");
			break;
		case 6:
			System.out.println("Weekday");
			break;
		case 7:
			System.out.println("Weekend");
			break;
		default:
			System.out.println("Invalid input");
		}

	}

}
