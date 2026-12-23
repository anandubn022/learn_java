package operatorspack;

class Employee {
	
}

public class InstanceOfOperator {

	public static void main(String[] args) {
		String str = "Hello";
		Employee emp = new Employee();
		Employee empOne = new Employee();
		Employee empTwo = null;
		System.out.println(str instanceof String);
		System.out.println(emp instanceof Employee);
		System.out.println(empOne instanceof Employee);
		System.out.println(empTwo instanceof Employee);
	}

}
