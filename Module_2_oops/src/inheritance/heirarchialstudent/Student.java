//University Examination System
//Create a parent class Student with rollNumber, name, and markl.
//preate three child classes: ScienceStudent, CommerceStudent, and ArtsStudent.
//Requirements :
//Each child class should have two additional subject marks.
//Calculate total marks and average marks.
//Display the student's stream, total, and average.
//Determine whether the student passed based on a minimum average of 40

package inheritance.heirarchialstudent;

public class Student {
	int roll;
	String name;
	int mark1;
	public Student(int roll, String name, int mark1) {
		this.roll = roll;
		this.name = name;
		this.mark1 = mark1;
	}
}
class ScienceStudent extends Student {
	int mark2;
	int mark3;
	String stream;
	public ScienceStudent(int roll, String name, int mark1, int mark2, int mark3) {
		super(roll, name, mark1);
		this.mark2 = mark2;
		this.mark3 = mark3;
		this.stream = "Science";
	}
	void displayMark() {
		System.out.println("stream : " + stream);
		System.out.println("total mark : " + (mark1 + mark2 + mark3));
		System.out.println("average mark : " + ((mark1 + mark2 + mark3)/3));
	}
	void passedOrFail() {
		if(((mark1 + mark2 + mark3)/3) >= 40) {
			System.out.println("passed");
		} else {
			System.out.println("failed");
		}
	}
}
class CommerceStudent extends Student {
	int mark2;
	int mark3;
	String stream;
	public CommerceStudent(int roll, String name, int mark1, int mark2, int mark3) {
		super(roll, name, mark1);
		this.mark2 = mark2;
		this.mark3 = mark3;
		this.stream = "Commerce";
	}
	void displayMark() {
		System.out.println("stream : " + stream);
		System.out.println("total mark : " + (mark1 + mark2 + mark3));
		System.out.println("average mark : " + ((mark1 + mark2 + mark3)/3));
	}
	void passedOrFail() {
		if(((mark1 + mark2 + mark3)/3) >= 40) {
			System.out.println("passed");
		} else {
			System.out.println("failed");
		}
	}
}
class ArtStudent extends Student {
	int mark2;
	int mark3;
	String stream;
	public ArtStudent(int roll, String name, int mark1, int mark2, int mark3) {
		super(roll, name, mark1);
		this.mark2 = mark2;
		this.mark3 = mark3;
		this.stream = "Art";
	}
	void displayMark() {
		System.out.println("stream : " + stream);
		System.out.println("total mark : " + (mark1 + mark2 + mark3));
		System.out.println("average mark : " + ((mark1 + mark2 + mark3)/3));
	}
	void passedOrFail() {
		if(((mark1 + mark2 + mark3)/3) >= 40) {
			System.out.println("passed");
		} else {
			System.out.println("failed");
		}
	}
}