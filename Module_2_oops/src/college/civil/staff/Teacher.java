package college.civil.staff;

public class Teacher {
	int id;
	String name = "priya";
	
	public Teacher(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public void teachCivil() {
		System.out.println("teach civil subject");
	}

}
