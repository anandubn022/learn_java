package polypack;

class Doctor {
	public void treatPatient() {
		System.out.println("doctor gives general treatment");
	}
}

class Surgeon extends Doctor {
	@Override
	public void treatPatient() {
		System.out.println("Surgeon does surgery");
		super.treatPatient();
	}
}

public class MethodOverrideDemo {

	public static void main(String[] args) {
		Surgeon heartSurgeon = new Surgeon();
		heartSurgeon.treatPatient();
		

	}

}
