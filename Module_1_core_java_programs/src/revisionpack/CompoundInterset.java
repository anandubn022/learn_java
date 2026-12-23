package revisionpack;

import java.util.Scanner;

public class CompoundInterset {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter Principal ");
		double p = s.nextDouble();
		System.out.println("Enter frequency per year ");
		double n = s.nextDouble();
		System.out.println("Enter rate(in percentage) ");
		double r = (s.nextDouble())/100;
		System.out.println("Enter time(in years) ");
		double t = s.nextDouble();
		
		double a = p * Math.pow((1 + (r / n)), n*t);
		System.out.println("Compund Interest " + (a - p));
		s.close();

	}

}
