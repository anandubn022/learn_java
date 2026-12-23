package interfacepack;

interface First {
	int show(int x);
}

interface Second {
	String show();
}

class Demo2 implements First, Second {
	@Override
	public String show() {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public int show(int x) {
		// TODO Auto-generated method stub
		return 0;
	}
}

public class ConflictDemo {

	public static void main(String[] args) {
		

	}

}
