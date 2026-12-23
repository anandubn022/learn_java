package college.cse.staff;

public class Teacher {
	int id;
	String name;
	
	public static String course = "java ";
	public Teacher(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public void teachCSE() {
		System.out.println("teach cse subject");
	}
}
