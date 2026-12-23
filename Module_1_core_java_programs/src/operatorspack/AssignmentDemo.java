package operatorspack;

public class AssignmentDemo {

	public static void main(String[] args) {
		int no = 4;
		int num;
		num = no;	//assignment operator
		System.out.println(num);
		System.out.println("num+=no " + (num+=no));
		System.out.println("num+=2 " + (num+=2));
		System.out.println("num-=no " + (num-=no));
		System.out.println("num*=no " + (num*=no));
		System.out.println("num/=no " + (num/=no));
		System.out.println("num%=no " + (num%=no));

	}

}
