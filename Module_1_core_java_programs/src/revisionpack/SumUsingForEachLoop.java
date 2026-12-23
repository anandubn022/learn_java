package revisionpack;

public class SumUsingForEachLoop {

	public static void main(String[] args) {
		int[] arr = {5, 10, 15, 20, 25};
		int sum = 0;
		for(int n:arr) {
			sum+= n;
		}
		System.out.println(sum);

	}

}
