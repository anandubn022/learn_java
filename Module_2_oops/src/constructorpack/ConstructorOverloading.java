package constructorpack;

class Emploee0{
	int empid;
	String empname;
	double salary;
	public Emploee0() {
		System.out.println( "employee details ");
	}
	public Emploee0(int empid, String empname, double salary) {
		super();
		this.empid = empid;
		this.empname = empname;
		this.salary = salary;
	}
	public Emploee0(int empid, double salary) {
		super();
		this.empid = empid;
		this.salary = salary;
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Name : " + empname + " id : " + empid + " salary : " + salary;
	}
	
	
}

public class ConstructorOverloading {

	public static void main(String[] args) {
		Emploee0 emp0 = new Emploee0();
		System.out.println(emp0);
		Emploee0 emp1 = new Emploee0(2, 3.3);
		System.out.println(emp1);
		Emploee0 emp2 = new Emploee0(4, "my name", 2.40);
		System.out.println(emp2);

	}

}
