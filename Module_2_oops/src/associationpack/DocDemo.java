package associationpack;
class Doctor{
	int doctorId;
	String doctorName;
	String specialisation;
	public Doctor(int doctorId, String doctorName, String specialisation) {
		super();
		this.doctorId = doctorId;
		this.doctorName = doctorName;
		this.specialisation = specialisation;
	}
	void treatPatient(Patient patient) {
		System.out.println("doctor id " + doctorId + " name " + doctorName + " specialisation " + specialisation);
		System.out.println("patient id " + patient.patientId + " name " + patient.patientName);
	}
	
}
class Patient{
	int patientId;
	String patientName;
	public Patient(int patientId, String patientName) {
		super();
		this.patientId = patientId;
		this.patientName = patientName;
	}
	
}

public class DocDemo {

	public static void main(String[] args) {

		Doctor doctor = new Doctor(1, "jane", "heart");
		Patient patient = new Patient(2, "john");
		doctor.treatPatient(patient);
		
		
	}

}
