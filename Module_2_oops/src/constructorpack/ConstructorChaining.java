package constructorpack;

class Employee1{
	int empid;
	String empname;
	double salary;
	public Employee1() {
		this(1, 23.4);
		empid = 2;
		empname = "qwe";
		salary = 2.2;
	}
	public Employee1(int empid, String empname, double salary) {
		super();
		this.empid = empid;
		this.empname = empname;
		this.salary = salary;
		System.out.println(empid + " " + empname + " " + salary);
	}
	public Employee1(int empid, double salary) {
		this(empid, "anothername", salary);
		this.empid = empid;
		this.salary = salary;
		System.out.println(empid + " " + salary);
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Name : " + empname + " id : " + empid + " salary : " + salary;
	}
	
	
}

public class ConstructorChaining {

	public static void main(String[] args) {
		
		System.out.println( "employee details ");
		Employee1 obj = new Employee1();
		System.out.println("obj " + obj);
		

	}

}
