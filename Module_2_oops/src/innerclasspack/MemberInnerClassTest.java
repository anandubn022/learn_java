package innerclasspack;

class Outer {
	int count = 10;
	public void display() {
		Inner in = new Inner();
		in.show();
	}
	class Inner {
		public void show() {
			System.out.println("inside inner class using count " + count);
		}
	}
}

public class MemberInnerClassTest {

	public static void main(String[] args) {
		Outer ot = new Outer();
		ot.display();

	}

}
