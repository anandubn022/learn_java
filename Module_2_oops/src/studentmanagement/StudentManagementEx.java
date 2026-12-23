package studentmanagement;

interface FeePayable{
	void feepayment();
}

abstract class Student implements FeePayable{
	private int admnNo;
	String name;
	String className;
	int fee = 50000;
	public Student(int admnNo, String name, String className) {
		super();
		this.admnNo = admnNo;
		this.name = name;
		this.className = className;
	}
	public int getAdmnNo() {
		return admnNo;
	}
	public void setAdmnNo(int admnNo) {
		this.admnNo = admnNo;
	}
	void displayDetails() {
		System.out.println("name " + name + " admn no " + admnNo + " class " + className);
	}
}
class DayScholar extends Student implements FeePayable{
	int transportFee;

	public DayScholar(int admnNo, String name, String className, int transportFee) {
		super(admnNo, name, className);
		this.transportFee = transportFee;
	}
	@Override
	public void feepayment() {
		System.out.println("fee " + (transportFee+fee));
		
	}
}
class HostelStudent extends Student implements FeePayable{
	int hostelFee;

	public HostelStudent(int admnNo, String name, String className, int hostelFee) {
		super(admnNo, name, className);
		this.hostelFee = hostelFee;
	}
	@Override
	public void feepayment() {
		System.out.println("fee " + (fee+hostelFee));
		
	}
	
}

public class StudentManagementEx {

	public static void main(String[] args) {
		Student studentOne = new DayScholar(1, "john", "java", 1000);
		Student studentTwo = new HostelStudent(2, "jane", "java", 11110);
		Student[] students = {studentOne, studentTwo};
		for (Student n:students) {
			n.displayDetails();
			n.feepayment();
		}
	}

}
