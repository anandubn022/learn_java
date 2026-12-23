package inheritance.singlemain;

public class Teacher {
	public String name;
	public int age;
	public Teacher(String name, int age) {
		this.name = name;
		this.age = age;
	}
	void teach() {
		System.out.println(name + " is teaching " + age + " years old");
	}
}

class MathTeacher extends Teacher {
	String subject;
	public MathTeacher(String name, int age, String subject) {
		super(name, age);	//	constructor chaining using super
		this.subject = subject;
	}
	void explainMarhConcept() {
		System.out.println(name + " is explaing " + subject);
	}
}
