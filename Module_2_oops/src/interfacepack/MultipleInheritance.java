package interfacepack;

interface Printable {
	void print();
}

interface Showable {
	void show();
}

class Demo implements Printable, Showable {
	@Override
	public void print() {
		System.out.println("hello from print()");
	}
	@Override
	public void show() {
		System.out.println("hello from show()");
	}
}

public class MultipleInheritance {
	public static void main(String[] args) {
		Demo d = new Demo();
		d.print();
		d.show();
	}
}
