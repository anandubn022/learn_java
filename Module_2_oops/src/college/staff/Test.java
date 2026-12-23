package college.staff;

//	import using classname
import college.civil.staff.Teacher;
//	import using * all classes from the package is accessible
//	import college.civil.staff.*;
import static college.cse.staff.Teacher.*;

public class Test {
	public static void main(String[] args) {
		Teacher civilTeacher = new Teacher(1, "priya");
		civilTeacher.teachCivil();
		
		/*
		//	fully qualify the second teacher from cse package
		college.cse.staff.Teacher cseTeacher = new college.cse.staff.Teacher(2, "arun");
		cseTeacher.teachCSE();
		*/
		
		System.out.println(course);

	}
}
