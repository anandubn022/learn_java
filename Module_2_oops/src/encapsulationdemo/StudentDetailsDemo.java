package encapsulationdemo;

class Student {
	
	private int id;
	private String name;
	private double mark;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getMark() {
		return mark;
	}
	public void setMark(double mark) {
		this.mark = mark;
	}
	
}

public class StudentDetailsDemo {

	public static void main(String[] args) {
		Student student = new Student();
//		System.out.println(student.id);	id is private
		student.setId(1);
		student.setName("teena");
		student.setMark(10);
		System.out.println(student.getId());
		System.out.println(student.getName());
		System.out.println(student.getMark());

	}

}
