package interfacepack;

interface SalaryCalc {
	void calculateSalary();
}

class FullTimeEmployee implements SalaryCalc {
	int basicSalary;
	int HRA;
	int DA;
	public FullTimeEmployee(int basicSalary, int hRA, int dA) {
		super();
		this.basicSalary = basicSalary;
		HRA = hRA;
		DA = dA;
	}
	@Override
	public void calculateSalary() {
		System.out.println("total salary " + (basicSalary + HRA + DA));
	}
}

class PartTimeEmployee implements SalaryCalc {
	int workingHours;
	int rate;
	public PartTimeEmployee(int workingHours, int rate) {
		super();
		this.workingHours = workingHours;
		this.rate = rate;
	}
	@Override
	public void calculateSalary() {
		System.out.println("total salary " + (workingHours * rate));
		
	}
}

public class EmployeeSalaryManagementDemo {

	public static void main(String[] args) {
		FullTimeEmployee e = new FullTimeEmployee(10000, 20, 30);
		e.calculateSalary();
		PartTimeEmployee eTwo = new PartTimeEmployee(6, 30);
		eTwo.calculateSalary();

	}

}
