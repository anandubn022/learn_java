package thispack;

class Current {
	public Current getDisplay () {
		return this;	//return current class instance
	}
	
	public void print() {
		System.out.println("hi");
	}
}

public class ReturnCurrentInstance {

	public static void main(String[] args) {
		Current obj = new Current();
		obj.getDisplay().print();

	}

}
