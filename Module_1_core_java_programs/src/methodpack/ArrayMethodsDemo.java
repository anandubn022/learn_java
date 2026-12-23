package methodpack;

public class ArrayMethodsDemo {
	
	public int findLargest(int[] arr) {
		int largest = arr[0];
		for (int n:arr) {
			if(largest < n) {
				largest = n;
			}
		}
		return largest;
		
	}
	
	public int findSmallest(int[] arr) {
		int smallest = arr[0];
		for (int n:arr) {
			if(smallest > n) {
				smallest = n;
			}
		}
		return smallest;
	}
	
	public int findAverage(int[] arr) {
		int sum = 0;
		for (int n:arr) {
			sum += n;
		}
		return sum/arr.length;
	}

	public static void main(String[] args) {
		// find largest, smallest, average of array elements using 3 different methods
		int[] myArray = {1,23,41,0,3,12};
		ArrayMethodsDemo demo = new ArrayMethodsDemo();
		System.out.println(demo.findLargest(myArray));
		System.out.println(demo.findSmallest(myArray));
		System.out.println(demo.findAverage(myArray));
		

	}

}
