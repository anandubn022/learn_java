package innerclasspack;

class OuterDemo {
	int count = 10;
	static int no = 24;  
	public void display() {
		for(int i=1; i<=5; i++) {
			class LocalInner{
				public void show() {
					System.out.println("inside inner class using count " + count);
					System.out.println("inside inner class using static variable " + no);
				}
			}
			LocalInner in = new LocalInner();
			in.show();
		}
	}
}

public class LocalInnerClassTest {

	public static void main(String[] args) {
		OuterDemo outerDemo = new OuterDemo();
		outerDemo.display();

	}

}
