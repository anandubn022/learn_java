package inheritance.heirarchialstudent;

public class HerirarchialStudentMain {

	public static void main(String[] args) {
		ScienceStudent sOne = new ScienceStudent(1, "john", 10, 60, 90);
		sOne.displayMark();
		sOne.passedOrFail();
		CommerceStudent sTwo = new CommerceStudent(2, "johnn", 50, 60, 70);
		sTwo.displayMark();
		sTwo.passedOrFail();
		ArtStudent sThree = new ArtStudent(3, "johnnn", 20, 30, 40);
		sThree.displayMark();
		sThree.passedOrFail();
	}
}
