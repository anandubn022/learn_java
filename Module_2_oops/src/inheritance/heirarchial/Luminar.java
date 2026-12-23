package inheritance.heirarchial;

public class Luminar {
	String location;
	long contact;

	public Luminar(String location, long contact) {
		super();
		this.location = location;
		this.contact = contact;
	}
}

class Java extends Luminar {
	String courseName;
	double duration;
	String batchName;
	int fee;
	public Java(String location, long contact, String courseName, double duration, String batchName, int fee) {
		super(location, contact);
		this.courseName = courseName;
		this.duration = duration;
		this.batchName = batchName;
		this.fee = fee;
	}
	void javaDetails() {
		System.out.println("java course details");
		System.out.println("course name : " + courseName);
		System.out.println("duration : " + duration);
		System.out.println("batch name : " + batchName);
		System.out.println("fee : " + fee);
		System.out.println("location : " + super.location);
		System.out.println("contact : " + super.contact);
	}
}

class DataScience extends Luminar {
	String courseName;
	double duration;
	String batchName;
	int fee;
	public DataScience(String location, long contact, String courseName, double duration, String batchName, int fee) {
		super(location, contact);
		this.courseName = courseName;
		this.duration = duration;
		this.batchName = batchName;
		this.fee = fee;
	}
	void dataScienceDetails() {
		System.out.println("data science course details");
		System.out.println("course name : " + courseName);
		System.out.println("duration : " + duration);
		System.out.println("batch name : " + batchName);
		System.out.println("fee : " + fee);
		System.out.println("location : " + super.location);
		System.out.println("contact : " + super.contact);
	}
}
