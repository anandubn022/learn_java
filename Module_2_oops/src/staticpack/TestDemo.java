package staticpack;

public class TestDemo {
	int num = 10;
	static String name = "anu";
	
	public void show() {
		System.out.println("hello world");
	}
	
	static {
//		System.out.println("num = " + num);
//		System.out.println("name : " + name);
		/*show();	*/
	}

	public static void main(String[] args) {
		System.out.println("hello   ");
//		System.out.println("num =  " + num);	
//		System.out.println("name : " + (TestDemo.name));
		/*show();	*/

	}

}

//	error in commented : non static data members cant be accessed in static initialiser block
/*
	error : non static methods cant be accessed in static methods
*/