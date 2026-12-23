package methodpack;

import java.util.Scanner;

public class GetGrade {
	
	char getGrade(int mark) {
		if(mark > 90) {
			return 'A';
		} else if(mark >80){
			return 'B';
		} else if (mark > 70) {
			return 'C';
		} else if (mark > 60) {
			return 'D';
		} else if (mark > 50) {
			return 'E';
		} else {
			return 'F';
		}
	}

	public static void main(String[] args) {
		// Create a method getGrade(int Mark) that returns the grade based on mark
		GetGrade demo = new GetGrade();
		Scanner s = new Scanner(System.in);
		System.out.println("Enter marks ");
		int mark = s.nextInt();
		char grade = demo.getGrade(mark);
		System.out.println("Grade is " + grade);
		s.close();

	}

}
