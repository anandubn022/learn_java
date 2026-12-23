package demopack;
//Write a Java program to calculate the electricity bill based on units consumed.
//0–100 units → ₹2/unit
//101–200 units → ₹3/unit
//201–300 units → ₹5/unit
//Above 300 → ₹7/unit

import java.util.Scanner;
public class ElectricityBill {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the units consumed ");
		int units = sc.nextInt();
		int rate=0;
		if (units <= 100) {
			rate = 2;
		} else if (units <= 200) {
			rate = 3;
		} else if (units <= 300) {
			rate = 5;
		} else if (units >300) {
			rate = 7;
		}
		System.out.println("bill " + (rate*units));
		sc.close();
	}

}
