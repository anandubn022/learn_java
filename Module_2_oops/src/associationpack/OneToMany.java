package associationpack;
class Student{
	String name;

	public Student(String name) {
		super();
		this.name = name;
	}
	
}

class Teacher {
	String name;
	Student[] students;
	public Teacher(String name, Student[] students) {
		super();
		this.name = name;
		this.students = students;
	}
	void displayStudents() {
		System.out.println("Teacher " + name);
		for(Student n : students) {
			System.out.println(n.name);
		}
	}
}

public class OneToMany {

	public static void main(String[] args) {
		Student studentOne = new Student("rakhi");
		Student studentTwo = new Student("arjun");
		Student studentThree = new Student("john");
		Student[] students = {studentOne, studentTwo, studentThree};
		Teacher teacher = new Teacher("jane", students);
		teacher.displayStudents();

	}

}
