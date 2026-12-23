package staticpack;

public class StaticBlockTest {
	
	static {
		System.out.println("Static");
	}
	{
		System.out.println("Non static");
	}

	public static void main(String[] args) {
		StaticBlockTest t1 = new StaticBlockTest();
		StaticBlockTest t2 = new StaticBlockTest();

	}

}
