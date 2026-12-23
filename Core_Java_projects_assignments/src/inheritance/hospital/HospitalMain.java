package inheritance.hospital;

public class HospitalMain {

	public static void main(String[] args) {
		Doctor p1 = new Doctor("john", 20, 10, 500, 20, 30);
		p1.displayDetails();
		p1.totalEarnings();

	}

}
