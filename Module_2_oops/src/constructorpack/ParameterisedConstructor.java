package constructorpack;

class Student {
	String name;
	int age;
	public Student(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	@Override
	public String toString() {
		
		return "Student name : " + name + " and age : " + age;
	}
	
}

public class ParameterisedConstructor {

	public static void main(String[] args) {
		
		Student stu = new Student(null, 0);
		Student stuOne = new Student("anjana", 12);
		System.out.println(stu);
		System.out.println(stuOne);
	}

}
