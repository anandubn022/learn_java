package constructorpack;

//	default constructor defined by user

class Employee {
	int empNo;
	String empName;
	Employee() {
		empNo = 23;
		empName = "bini";
	}
}
public class DemoTwo {

	public static void main(String[] args) {
		Employee obj = new Employee();
		System.out.println(obj.empNo + "\t" + obj.empName);
		Employee obj1 = new Employee();
		System.out.println(obj1.empNo + "\t" + obj1.empName);

	}

}
