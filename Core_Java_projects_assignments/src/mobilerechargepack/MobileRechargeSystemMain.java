package mobilerechargepack;

import java.util.Scanner;

public class MobileRechargeSystemMain {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		while(true) {
			System.out.println("1 : Data plan or 2 : Prepaid Plan");
			int select = s.nextInt();
			System.out.println("Enter amount ");
			double amount = s.nextDouble();
			switch(select) {
			case 1:
				DataPlan pOne = new DataPlan("new plan", amount, 10, 20);
				pOne.displayDetails();
				pOne.recharge();
				pOne.calculateFinalAmount();
				break;
				
			case 2:
				PrepaidPlan pTwo = new PrepaidPlan("new plan", amount, 20, 30);
				pTwo.displayDetails();
				pTwo.recharge();
				pTwo.calculateFinalAmount();
				break;
				
			default:
				System.out.println("invalid");
			}
			System.out.println("1 to exit");
			select = s.nextInt();
			if (select == 1) {
				break;
			}
		}
		
		s.close();
	}

}
