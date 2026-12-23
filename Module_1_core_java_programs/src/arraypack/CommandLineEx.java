package arraypack;

public class CommandLineEx {

	public static void main(String[] args) {

		System.out.println("your first argument " + args[0]);
		for (String str:args)
			System.out.println(str);
	}

}

// run as > run configuration > select main class > arguments > program arguments > run