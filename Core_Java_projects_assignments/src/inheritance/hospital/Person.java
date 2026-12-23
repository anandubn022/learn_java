/*
Hospital Management System
Person → HospitalEmployee → Doctor
Requirements:
Person: name, age
HospitalEmployee: employee ID, basic salary
Doctor: consultation fee, number of patients
Calculate the doctor's total earnings using salary and consultation income.
 */
package inheritance.hospital;

public class Person {
	String name;
	int age;
	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}	
}
class HospitalEmployee extends Person{
	int employeeId;
	int salary;
	public HospitalEmployee(String name, int age, int employeeId, int salary) {
		super(name, age);
		this.employeeId = employeeId;
		this.salary = salary;
	}
	void displayDetails() { 
		System.out.println("name " + name + " age " + age + " employee id " + employeeId);
	}
}
class Doctor extends HospitalEmployee {
	int consultationFee;
	int noOfPatients;
	public Doctor(String name, int age, int employeeId, int salary, int consultationFee, int noOfPatients) {
		super(name, age, employeeId, salary);
		this.consultationFee = consultationFee;
		this.noOfPatients = noOfPatients;
	}
	void totalEarnings() {
		System.out.println("total earned " + (consultationFee*noOfPatients + salary));
	}
}
