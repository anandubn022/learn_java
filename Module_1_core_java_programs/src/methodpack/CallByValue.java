package methodpack;

public class CallByValue {
	
	int change(int no) {
		return no+10;
	}

	public static void main(String[] args) {
		int no = 10;
		CallByValue obj = new CallByValue();
		System.out.println(obj.change(no));

	}

}
