package demopack;

import java.util.Scanner;

public class StudentGrade {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter name ");
		String name = sc.nextLine();
		System.out.println("Enter mark ");
		int mark = sc.nextInt();
		
		String grade;
		
		if (mark >= 90) {
			grade = "A+";
		} else if (mark >= 80) {
			grade = "A";
		
		} else if (mark >= 70) {
			grade = "B+";
		} else if (mark >= 60) {
			grade = "B";
		} else if (mark >= 50) {
			grade = "C";
		} else if (mark >= 40) {
			grade = "D";
		} else {
			grade = "Fail";
		}
		System.out.println(name + " scored " + grade + " in annual exam");
		sc.close();
	}

}
