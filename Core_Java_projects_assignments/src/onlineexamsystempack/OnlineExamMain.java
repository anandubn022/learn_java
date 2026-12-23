package onlineexamsystempack;

import java.util.Scanner;

interface Evaluatable {
	void calculateScore();
}

class User {
	int userID;
	String name;
	public User(int userID, String name) {
		super();
		this.userID = userID;
		this.name = name;
	}
	void displayRole() {
		System.out.println("role unassigned");
	}
}

class Student extends User implements Evaluatable{
	Scanner s = new Scanner(System.in);
	String[] studentAnswers = new String[10];
	String[] answers = {"a1", "a2", "a3", "a4", "a5", "a6", "a7", "a8" ,"a9", "a0"};
	public Student(int userID, String name) {
		super(userID, name);
	}
	@Override
	void displayRole() {
		System.out.println("role Student");
	}
	@Override
	public void calculateScore() {
		System.out.println("Answer the questions");
		for (int i = 0; i<10; i++) {
			System.out.println("question " + i);
			studentAnswers[i] = s.nextLine();
		}
		int score=0;
		for (int i=0; i<10; i++) {
			if(studentAnswers[i].equals(answers[i])) {
				score++;
			}else {
				continue;
			}
		}
		System.out.println("total score " + score);
	}
}

class Examiner extends User {
	public Examiner(int userID, String name) {
		super(userID, name);
	}
	@Override
	void displayRole() {
		System.out.println("role Examiner");
	}
}

public class OnlineExamMain {

	public static void main(String[] args) {
		Examiner e = new Examiner(2, "jack");
		Student s = new Student(1, "michel");
		e.displayRole();
		s.displayRole();
		s.calculateScore();
	}

}
